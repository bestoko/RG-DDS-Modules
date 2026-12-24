package io.github.bestoko.dds.powerguard.xposed

import android.app.Activity
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.os.Build
import android.os.Bundle
import android.os.SystemClock
import de.robv.android.xposed.IXposedHookLoadPackage
import de.robv.android.xposed.XC_MethodHook
import de.robv.android.xposed.XposedBridge
import de.robv.android.xposed.XposedHelpers
import de.robv.android.xposed.callbacks.XC_LoadPackage
import io.github.bestoko.dds.powerguard.PowerGuardContract
import java.lang.reflect.Method
import java.util.concurrent.atomic.AtomicBoolean
import java.util.concurrent.atomic.AtomicInteger
import java.util.concurrent.atomic.AtomicLong

class PowerGuardHook : IXposedHookLoadPackage {

    companion object {
        private const val TAG = "DDS-PowerGuard"

        /**
         * android.os.PowerManager.GO_TO_SLEEP_REASON_POWER_BUTTON = 4
         * Distinct from:
         *  - GO_TO_SLEEP_REASON_APPLICATION = 0
         *  - GO_TO_SLEEP_REASON_DEVICE_ADMIN = 1
         *  - GO_TO_SLEEP_REASON_TIMEOUT = 2
         *  - GO_TO_SLEEP_REASON_LID_SWITCH = 3
         *  - GO_TO_SLEEP_REASON_DEVICE_FOLDED = 12
         */
        private const val GO_TO_SLEEP_REASON_POWER_BUTTON = 4
        private const val COUNT_DEBOUNCE_MS = 180L

        private val initialized = AtomicBoolean(false)
        private val receiverRegistered = AtomicBoolean(false)

        @Volatile
        private var blockShortPress = false

        @Volatile
        private var hookSummary = ""

        private val blockedCount = AtomicInteger(0)
        private val lastBlockUptimeMs = AtomicLong(0L)
    }

    override fun handleLoadPackage(lpparam: XC_LoadPackage.LoadPackageParam) {
        if (lpparam.packageName != PowerGuardContract.SYSTEM_PACKAGE) return
        if (!initialized.compareAndSet(false, true)) return

        val hookedPoints = mutableListOf<String>()

        try {
            val pwmClass = XposedHelpers.findClassIfExists(
                "com.android.server.policy.PhoneWindowManager",
                lpparam.classLoader
            )
            if (pwmClass != null) {
                hookSystemReady(pwmClass, "PWM")

                // Primary hook: short-press power sleep helper in PhoneWindowManager.
                // Long-press (powerLongPress / showGlobalActions / DDS-Power), wake-up,
                // and lid-close (notifyLidSwitchChanged) never invoke this method.
                val powerBtnHooks = XposedBridge.hookAllMethods(
                    pwmClass,
                    "sleepDefaultDisplayFromPowerButton",
                    object : XC_MethodHook() {
                        override fun beforeHookedMethod(param: MethodHookParam) {
                            if (!blockShortPress) return
                            recordBlockedPress("PWM.sleepDefaultDisplayFromPowerButton")
                            setBlockedReturnValue(param)
                        }
                    }
                )
                if (!powerBtnHooks.isNullOrEmpty()) {
                    hookedPoints += "PWM.sleepDefaultDisplayFromPowerButton(${powerBtnHooks.size})"
                }

                // Secondary hook: PhoneWindowManager.sleepDefaultDisplay(eventTime, reason, flags)
                val sleepDefaultHooks = hookReasonFilteredSleep(
                    pwmClass,
                    "sleepDefaultDisplay",
                    "PWM.sleepDefaultDisplay"
                )
                if (sleepDefaultHooks > 0) {
                    hookedPoints += "PWM.sleepDefaultDisplay($sleepDefaultHooks)"
                }

                // Multi-display group hook (Android 14/15/16 dual-screen devices)
                val sleepGroupHooks = hookReasonFilteredSleep(
                    pwmClass,
                    "sleepDisplayGroup",
                    "PWM.sleepDisplayGroup"
                )
                if (sleepGroupHooks > 0) {
                    hookedPoints += "PWM.sleepDisplayGroup($sleepGroupHooks)"
                }
            }

            // Safety-net hook: PowerManagerService.goToSleepInternal(..., reason, ...)
            // Only intercepts GO_TO_SLEEP_REASON_POWER_BUTTON (4).
            // Lid switch (3), device folded (12), timeout (2), and apps (0) pass through untouched.
            val pmsClass = XposedHelpers.findClassIfExists(
                "com.android.server.power.PowerManagerService",
                lpparam.classLoader
            )
            if (pmsClass != null) {
                hookSystemReady(pmsClass, "PMS")

                val pmsHooks = hookReasonFilteredSleep(
                    pmsClass,
                    "goToSleepInternal",
                    "PMS.goToSleepInternal"
                )
                if (pmsHooks > 0) {
                    hookedPoints += "PMS.goToSleepInternal($pmsHooks)"
                }
            }

            hookSummary = if (hookedPoints.isEmpty()) {
                "no-hooks-matched"
            } else {
                hookedPoints.joinToString(", ")
            }
            XposedBridge.log("$TAG: initialized hooks -> $hookSummary")
        } catch (t: Throwable) {
            hookSummary = "error:${t.javaClass.simpleName}"
            XposedBridge.log("$TAG: failed to initialize hooks")
            XposedBridge.log(t)
        }
    }

    private fun hookSystemReady(targetClass: Class<*>, label: String) {
        try {
            XposedBridge.hookAllMethods(
                targetClass,
                "systemReady",
                object : XC_MethodHook() {
                    override fun afterHookedMethod(param: MethodHookParam) {
                        val ctx = extractContext(param.thisObject)
                        if (ctx != null) {
                            registerControlReceiverOnce(ctx, label)
                        }
                    }
                }
            )
        } catch (t: Throwable) {
            XposedBridge.log("$TAG: failed to hook $label.systemReady")
            XposedBridge.log(t)
        }
    }

    private fun hookReasonFilteredSleep(
        targetClass: Class<*>,
        methodName: String,
        logName: String
    ): Int {
        return try {
            val hooks = XposedBridge.hookAllMethods(
                targetClass,
                methodName,
                object : XC_MethodHook() {
                    override fun beforeHookedMethod(param: MethodHookParam) {
                        if (!blockShortPress) return
                        val reason = extractSleepReason(param.args)
                        if (reason != GO_TO_SLEEP_REASON_POWER_BUTTON) return
                        recordBlockedPress("$logName(reason=$reason)")
                        setBlockedReturnValue(param)
                    }
                }
            )
            hooks?.size ?: 0
        } catch (t: Throwable) {
            XposedBridge.log("$TAG: failed to hook $logName")
            XposedBridge.log(t)
            0
        }
    }

    private fun extractSleepReason(args: Array<Any?>?): Int? {
        if (args == null || args.size < 2) return null
        for (i in 0 until args.size - 1) {
            if (args[i] is Long && args[i + 1] is Int) {
                return args[i + 1] as Int
            }
        }
        return null
    }

    private fun setBlockedReturnValue(param: XC_MethodHook.MethodHookParam) {
        val method = param.method as? Method
        val returnType = method?.returnType
        if (returnType == java.lang.Boolean.TYPE || returnType == java.lang.Boolean::class.java) {
            param.result = false
        } else {
            param.result = null
        }
    }

    private fun recordBlockedPress(source: String) {
        val now = SystemClock.uptimeMillis()
        val prev = lastBlockUptimeMs.get()
        if (now - prev >= COUNT_DEBOUNCE_MS && lastBlockUptimeMs.compareAndSet(prev, now)) {
            val count = blockedCount.incrementAndGet()
            XposedBridge.log("$TAG: blocked power short-press #$count via $source")
        }
    }

    private fun extractContext(instance: Any?): Context? {
        if (instance == null) return null
        return try {
            XposedHelpers.getObjectField(instance, "mContext") as? Context
        } catch (_: Throwable) {
            null
        }
    }

    private fun registerControlReceiverOnce(context: Context, source: String) {
        if (!receiverRegistered.compareAndSet(false, true)) return
        try {
            val filter = IntentFilter(PowerGuardContract.ACTION_CONTROL)
            val receiver = object : BroadcastReceiver() {
                override fun onReceive(ctx: Context?, intent: Intent?) {
                    if (intent == null) return
                    when (intent.getStringExtra(PowerGuardContract.EXTRA_CMD)) {
                        PowerGuardContract.CMD_SET -> {
                            blockShortPress = intent.getBooleanExtra(
                                PowerGuardContract.EXTRA_ENABLED,
                                false
                            )
                            XposedBridge.log("$TAG: set blockShortPress=$blockShortPress")
                        }
                        PowerGuardContract.CMD_TOGGLE -> {
                            blockShortPress = !blockShortPress
                            XposedBridge.log("$TAG: toggle blockShortPress=$blockShortPress")
                        }
                        else -> Unit
                    }

                    if (isOrderedBroadcast) {
                        val extras = Bundle().apply {
                            putBoolean(PowerGuardContract.EXTRA_HOOK_READY, true)
                            putBoolean(PowerGuardContract.EXTRA_ENABLED, blockShortPress)
                            putInt(PowerGuardContract.EXTRA_BLOCKED_COUNT, blockedCount.get())
                            putString(PowerGuardContract.EXTRA_HOOK_SUMMARY, hookSummary)
                        }
                        setResultCode(Activity.RESULT_OK)
                        setResultExtras(extras)
                    }
                }
            }

            if (Build.VERSION.SDK_INT >= 33) {
                context.registerReceiver(receiver, filter, Context.RECEIVER_EXPORTED)
            } else {
                @Suppress("UnspecifiedRegisterReceiverFlag")
                context.registerReceiver(receiver, filter)
            }
            XposedBridge.log("$TAG: control receiver registered from $source")
        } catch (t: Throwable) {
            receiverRegistered.set(false)
            XposedBridge.log("$TAG: failed to register control receiver from $source")
            XposedBridge.log(t)
        }
    }
}
