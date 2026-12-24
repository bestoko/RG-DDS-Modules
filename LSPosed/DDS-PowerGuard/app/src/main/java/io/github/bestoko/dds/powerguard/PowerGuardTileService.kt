package io.github.bestoko.dds.powerguard

import android.graphics.drawable.Icon
import android.os.Build
import android.service.quicksettings.Tile
import android.service.quicksettings.TileService
import android.widget.Toast

class PowerGuardTileService : TileService() {

    override fun onStartListening() {
        super.onStartListening()
        PowerGuardBridge.query(this) { state ->
            applyStateToTile(state)
        }
    }

    override fun onClick() {
        super.onClick()
        PowerGuardBridge.toggle(this) { state ->
            applyStateToTile(state)
            if (!state.hookReady) {
                Toast.makeText(
                    applicationContext,
                    getString(R.string.toast_hook_not_ready),
                    Toast.LENGTH_LONG
                ).show()
            }
        }
    }

    private fun applyStateToTile(state: PowerGuardState) {
        val tile = qsTile ?: return
        tile.label = getString(R.string.tile_label)

        if (!state.hookReady) {
            tile.state = Tile.STATE_INACTIVE
            tile.icon = Icon.createWithResource(this, R.drawable.ic_tile_power_guard_off)
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                tile.subtitle = getString(R.string.tile_subtitle_not_active)
            }
        } else if (state.enabled) {
            tile.state = Tile.STATE_ACTIVE
            tile.icon = Icon.createWithResource(this, R.drawable.ic_tile_power_guard)
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                tile.subtitle = getString(R.string.tile_subtitle_on)
            }
        } else {
            tile.state = Tile.STATE_INACTIVE
            tile.icon = Icon.createWithResource(this, R.drawable.ic_tile_power_guard_off)
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                tile.subtitle = getString(R.string.tile_subtitle_off)
            }
        }

        tile.updateTile()
    }
}
