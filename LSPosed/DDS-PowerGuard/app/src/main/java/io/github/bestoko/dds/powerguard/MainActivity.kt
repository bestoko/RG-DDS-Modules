package io.github.bestoko.dds.powerguard

import android.app.Activity
import android.app.StatusBarManager
import android.content.ComponentName
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.graphics.drawable.Icon
import android.os.Build
import android.os.Bundle
import android.util.TypedValue
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {

    private lateinit var statusBadgeView: TextView
    private lateinit var statusDetailView: TextView
    private lateinit var counterView: TextView
    private lateinit var hookInfoView: TextView
    private lateinit var toggleButton: Button
    private lateinit var addTileButton: Button

    private var lastState = PowerGuardState(
        hookReady = false,
        enabled = false,
        blockedCount = 0,
        hookSummary = ""
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(buildUi())
    }

    override fun onResume() {
        super.onResume()
        refreshState()
    }

    private fun refreshState() {
        PowerGuardBridge.query(this) { state ->
            renderState(state)
            PowerGuardBridge.requestTileUpdate(this)
        }
    }

    private fun renderState(state: PowerGuardState) {
        lastState = state

        if (!state.hookReady) {
            statusBadgeView.text = getString(R.string.status_not_active)
            statusBadgeView.background = pillDrawable(Color.parseColor("#3B2020"), Color.parseColor("#FF6B6B"))
            statusBadgeView.setTextColor(Color.parseColor("#FF8A8A"))

            statusDetailView.text = getString(R.string.status_not_active_desc)
            counterView.text = getString(R.string.blocked_count_format, 0)
            hookInfoView.text = getString(R.string.hook_info_none)

            toggleButton.text = getString(R.string.btn_toggle_unavailable)
            toggleButton.isEnabled = false
            toggleButton.background = roundedRect(Color.parseColor("#2A2F3A"), 14)
            toggleButton.setTextColor(Color.parseColor("#8A94A6"))
        } else if (state.enabled) {
            statusBadgeView.text = getString(R.string.status_guard_on)
            statusBadgeView.background = pillDrawable(Color.parseColor("#133829"), Color.parseColor("#34D399"))
            statusBadgeView.setTextColor(Color.parseColor("#6EE7B7"))

            statusDetailView.text = getString(R.string.status_guard_on_desc)
            counterView.text = getString(R.string.blocked_count_format, state.blockedCount)
            hookInfoView.text = getString(R.string.hook_info_format, state.hookSummary.ifBlank { "OK" })

            toggleButton.text = getString(R.string.btn_turn_off)
            toggleButton.isEnabled = true
            toggleButton.background = roundedRect(Color.parseColor("#059669"), 14)
            toggleButton.setTextColor(Color.WHITE)
        } else {
            statusBadgeView.text = getString(R.string.status_guard_off)
            statusBadgeView.background = pillDrawable(Color.parseColor("#1E293B"), Color.parseColor("#60A5FA"))
            statusBadgeView.setTextColor(Color.parseColor("#93C5FD"))

            statusDetailView.text = getString(R.string.status_guard_off_desc)
            counterView.text = getString(R.string.blocked_count_format, state.blockedCount)
            hookInfoView.text = getString(R.string.hook_info_format, state.hookSummary.ifBlank { "OK" })

            toggleButton.text = getString(R.string.btn_turn_on)
            toggleButton.isEnabled = true
            toggleButton.background = roundedRect(Color.parseColor("#2563EB"), 14)
            toggleButton.setTextColor(Color.WHITE)
        }
    }

    private fun requestAddQsTile() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            val sbm = getSystemService(StatusBarManager::class.java)
            if (sbm != null) {
                sbm.requestAddTileService(
                    ComponentName(this, PowerGuardTileService::class.java),
                    getString(R.string.tile_label),
                    Icon.createWithResource(this, R.drawable.ic_tile_power_guard),
                    mainExecutor
                ) { resultCode ->
                    val msgRes = when (resultCode) {
                        StatusBarManager.TILE_ADD_REQUEST_RESULT_TILE_ADDED -> R.string.tile_add_success
                        StatusBarManager.TILE_ADD_REQUEST_RESULT_TILE_ALREADY_ADDED -> R.string.tile_already_added
                        else -> R.string.tile_add_manual_hint
                    }
                    Toast.makeText(this, getString(msgRes), Toast.LENGTH_SHORT).show()
                }
                return
            }
        }
        Toast.makeText(this, getString(R.string.tile_add_manual_hint), Toast.LENGTH_LONG).show()
    }

    private fun buildUi(): View {
        val scroll = ScrollView(this).apply {
            setBackgroundColor(Color.parseColor("#0F141C"))
            isFillViewport = true
        }

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(20), dp(24), dp(20), dp(28))
        }
        scroll.addView(
            root,
            ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            )
        )

        val title = TextView(this).apply {
            text = getString(R.string.app_name)
            setTextSize(TypedValue.COMPLEX_UNIT_SP, 24f)
            setTypeface(null, Typeface.BOLD)
            setTextColor(Color.parseColor("#F1F5F9"))
        }
        val subtitle = TextView(this).apply {
            text = getString(R.string.app_subtitle)
            setTextSize(TypedValue.COMPLEX_UNIT_SP, 13f)
            setTextColor(Color.parseColor("#94A3B8"))
            setPadding(0, dp(4), 0, dp(16))
        }
        root.addView(title)
        root.addView(subtitle)

        val statusCard = cardContainer()
        val badgeRow = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
        }
        statusBadgeView = TextView(this).apply {
            setTextSize(TypedValue.COMPLEX_UNIT_SP, 13f)
            setTypeface(null, Typeface.BOLD)
            setPadding(dp(12), dp(5), dp(12), dp(5))
        }
        counterView = TextView(this).apply {
            setTextSize(TypedValue.COMPLEX_UNIT_SP, 13f)
            setTextColor(Color.parseColor("#CBD5E1"))
            setPadding(dp(12), 0, 0, 0)
        }
        badgeRow.addView(statusBadgeView)
        badgeRow.addView(counterView)
        statusCard.addView(badgeRow)

        statusDetailView = TextView(this).apply {
            setTextSize(TypedValue.COMPLEX_UNIT_SP, 14f)
            setTextColor(Color.parseColor("#E2E8F0"))
            setPadding(0, dp(12), 0, dp(8))
            setLineSpacing(dp(3).toFloat(), 1f)
        }
        statusCard.addView(statusDetailView)

        hookInfoView = TextView(this).apply {
            setTextSize(TypedValue.COMPLEX_UNIT_SP, 11f)
            setTextColor(Color.parseColor("#64748B"))
        }
        statusCard.addView(hookInfoView)
        root.addView(statusCard, cardLayoutParams())

        toggleButton = Button(this).apply {
            isAllCaps = false
            setTextSize(TypedValue.COMPLEX_UNIT_SP, 16f)
            setTypeface(null, Typeface.BOLD)
            setPadding(dp(16), dp(14), dp(16), dp(14))
            setOnClickListener {
                PowerGuardBridge.setEnabled(this@MainActivity, !lastState.enabled) { state ->
                    renderState(state)
                    PowerGuardBridge.requestTileUpdate(this@MainActivity)
                }
            }
        }
        root.addView(toggleButton, buttonLayoutParams())

        val secondaryRow = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
        }

        addTileButton = Button(this).apply {
            text = getString(R.string.btn_add_tile)
            isAllCaps = false
            setTextSize(TypedValue.COMPLEX_UNIT_SP, 14f)
            setTextColor(Color.parseColor("#E2E8F0"))
            background = roundedRect(Color.parseColor("#1E293B"), 12, Color.parseColor("#334155"))
            setPadding(dp(12), dp(12), dp(12), dp(12))
            setOnClickListener { requestAddQsTile() }
        }
        val refreshButton = Button(this).apply {
            text = getString(R.string.btn_refresh)
            isAllCaps = false
            setTextSize(TypedValue.COMPLEX_UNIT_SP, 14f)
            setTextColor(Color.parseColor("#E2E8F0"))
            background = roundedRect(Color.parseColor("#1E293B"), 12, Color.parseColor("#334155"))
            setPadding(dp(12), dp(12), dp(12), dp(12))
            setOnClickListener {
                refreshState()
                Toast.makeText(this@MainActivity, getString(R.string.toast_refreshed), Toast.LENGTH_SHORT).show()
            }
        }

        secondaryRow.addView(
            addTileButton,
            LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1.4f).apply {
                marginEnd = dp(10)
            }
        )
        secondaryRow.addView(
            refreshButton,
            LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f)
        )
        root.addView(secondaryRow, buttonLayoutParams())

        val rulesCard = cardContainer()
        val rulesTitle = TextView(this).apply {
            text = getString(R.string.rules_title)
            setTextSize(TypedValue.COMPLEX_UNIT_SP, 15f)
            setTypeface(null, Typeface.BOLD)
            setTextColor(Color.parseColor("#F1F5F9"))
            setPadding(0, 0, 0, dp(8))
        }
        val rulesBody = TextView(this).apply {
            text = getString(R.string.rules_body)
            setTextSize(TypedValue.COMPLEX_UNIT_SP, 13f)
            setTextColor(Color.parseColor("#CBD5E1"))
            setLineSpacing(dp(4).toFloat(), 1f)
        }
        rulesCard.addView(rulesTitle)
        rulesCard.addView(rulesBody)
        root.addView(rulesCard, cardLayoutParams())

        return scroll
    }

    private fun cardContainer(): LinearLayout {
        return LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            background = roundedRect(Color.parseColor("#171F2B"), 16, Color.parseColor("#263244"))
            setPadding(dp(16), dp(16), dp(16), dp(16))
        }
    }

    private fun cardLayoutParams(): LinearLayout.LayoutParams {
        return LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT,
            ViewGroup.LayoutParams.WRAP_CONTENT
        ).apply {
            bottomMargin = dp(14)
        }
    }

    private fun buttonLayoutParams(): LinearLayout.LayoutParams {
        return LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT,
            ViewGroup.LayoutParams.WRAP_CONTENT
        ).apply {
            bottomMargin = dp(14)
        }
    }

    private fun roundedRect(fillColor: Int, radiusDp: Int, strokeColor: Int? = null): GradientDrawable {
        return GradientDrawable().apply {
            shape = GradientDrawable.RECTANGLE
            cornerRadius = dp(radiusDp).toFloat()
            setColor(fillColor)
            if (strokeColor != null) {
                setStroke(dp(1), strokeColor)
            }
        }
    }

    private fun pillDrawable(fillColor: Int, strokeColor: Int): GradientDrawable {
        return GradientDrawable().apply {
            shape = GradientDrawable.RECTANGLE
            cornerRadius = dp(999).toFloat()
            setColor(fillColor)
            setStroke(dp(1), strokeColor)
        }
    }

    private fun dp(value: Int): Int {
        return TypedValue.applyDimension(
            TypedValue.COMPLEX_UNIT_DIP,
            value.toFloat(),
            resources.displayMetrics
        ).toInt()
    }
}
