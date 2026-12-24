package io.github.bestoko.dds.powerguard

import android.app.Activity
import android.content.BroadcastReceiver
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.os.Handler
import android.os.Looper
import android.service.quicksettings.TileService

data class PowerGuardState(
    val hookReady: Boolean,
    val enabled: Boolean,
    val blockedCount: Int,
    val hookSummary: String
)

object PowerGuardBridge {
    private val mainHandler = Handler(Looper.getMainLooper())

    fun query(context: Context, callback: (PowerGuardState) -> Unit) {
        sendControl(context, PowerGuardContract.CMD_QUERY, null, callback)
    }

    fun setEnabled(context: Context, enabled: Boolean, callback: (PowerGuardState) -> Unit) {
        sendControl(context, PowerGuardContract.CMD_SET, enabled, callback)
    }

    fun toggle(context: Context, callback: (PowerGuardState) -> Unit) {
        sendControl(context, PowerGuardContract.CMD_TOGGLE, null, callback)
    }

    fun requestTileUpdate(context: Context) {
        try {
            TileService.requestListeningState(
                context.applicationContext,
                ComponentName(context.applicationContext, PowerGuardTileService::class.java)
            )
        } catch (_: Throwable) {
        }
    }

    private fun sendControl(
        context: Context,
        cmd: String,
        enabled: Boolean?,
        callback: (PowerGuardState) -> Unit
    ) {
        val intent = Intent(PowerGuardContract.ACTION_CONTROL).apply {
            setPackage(PowerGuardContract.SYSTEM_PACKAGE)
            putExtra(PowerGuardContract.EXTRA_CMD, cmd)
            if (enabled != null) {
                putExtra(PowerGuardContract.EXTRA_ENABLED, enabled)
            }
        }

        val resultReceiver = object : BroadcastReceiver() {
            override fun onReceive(ctx: Context?, intent: Intent?) {
                val ok = resultCode == Activity.RESULT_OK
                val extras = getResultExtras(false)
                val hookReady = ok && (extras?.getBoolean(PowerGuardContract.EXTRA_HOOK_READY, false) == true)
                val state = PowerGuardState(
                    hookReady = hookReady,
                    enabled = hookReady && (extras?.getBoolean(PowerGuardContract.EXTRA_ENABLED, false) == true),
                    blockedCount = if (hookReady) {
                        extras?.getInt(PowerGuardContract.EXTRA_BLOCKED_COUNT, 0) ?: 0
                    } else {
                        0
                    },
                    hookSummary = if (hookReady) {
                        extras?.getString(PowerGuardContract.EXTRA_HOOK_SUMMARY).orEmpty()
                    } else {
                        ""
                    }
                )
                callback(state)
            }
        }

        context.applicationContext.sendOrderedBroadcast(
            intent,
            null,
            resultReceiver,
            mainHandler,
            Activity.RESULT_CANCELED,
            null,
            null
        )
    }
}
