package io.github.bestoko.dds.powerguard

object PowerGuardContract {
    const val SYSTEM_PACKAGE = "android"

    const val ACTION_CONTROL = "io.github.bestoko.dds.powerguard.ACTION_CONTROL"

    const val EXTRA_CMD = "cmd"
    const val CMD_QUERY = "query"
    const val CMD_SET = "set"
    const val CMD_TOGGLE = "toggle"

    const val EXTRA_ENABLED = "enabled"
    const val EXTRA_HOOK_READY = "hook_ready"
    const val EXTRA_BLOCKED_COUNT = "blocked_count"
    const val EXTRA_HOOK_SUMMARY = "hook_summary"
}
