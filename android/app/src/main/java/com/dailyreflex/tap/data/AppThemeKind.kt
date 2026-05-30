package com.dailyreflex.tap.data

enum class AppThemeKind(val storageKey: String) {
    CLASSIC("classic"),
    NEON("neon"),
    MIDNIGHT("midnight");

    companion object {
        fun fromKey(key: String?): AppThemeKind =
            entries.find { it.storageKey == key } ?: CLASSIC
    }
}
