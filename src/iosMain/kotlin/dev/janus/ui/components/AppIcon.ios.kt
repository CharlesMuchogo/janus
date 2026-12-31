package dev.janus.ui.components

internal val AppIcon.systemName: String
    get() =
        when (this) {
            AppIcon.ADD -> "plus"
            AppIcon.ARROW_BACK -> "chevron.backward"
            AppIcon.BANK -> "building.columns"
            AppIcon.CAMERA -> "camera"
            AppIcon.CHECK_CIRCLE -> "checkmark.circle.fill"
            AppIcon.CLOSE -> "xmark"
            AppIcon.CREDIT_CARD -> "creditcard"
            AppIcon.DELETE -> "trash"
            AppIcon.DOCUMENT -> "doc.text"
            AppIcon.EMAIL -> "envelope"
            AppIcon.ERROR -> "exclamationmark.circle"
            AppIcon.INFO -> "info.circle"
            AppIcon.LOCK -> "lock"
            AppIcon.NOTIFICATIONS -> "bell"
            AppIcon.PERSON -> "person"
            AppIcon.PHONE -> "phone"
            AppIcon.PHOTO -> "photo"
            AppIcon.SCHEDULE -> "clock"
            AppIcon.SEARCH -> "magnifyingglass"
            AppIcon.SEND -> "paperplane"
            AppIcon.SETTINGS -> "gearshape"
            AppIcon.VERIFIED -> "checkmark.shield"
            AppIcon.WALLET -> "wallet.pass"
            AppIcon.WARNING -> "exclamationmark.triangle"
        }

internal val AppTone.rendererKey: String
    get() = name.lowercase()

internal val AppTitleStyle.rendererKey: String
    get() =
        when (this) {
            AppTitleStyle.LARGE -> "large"
            AppTitleStyle.SECTION -> "section"
            AppTitleStyle.GROUP -> "group"
            AppTitleStyle.TOP_BAR -> "topBar"
        }
