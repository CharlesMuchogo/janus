package dev.janus.ui.components

internal val AppIcon.systemName: String
    get() =
        when (this) {
            AppIcon.ADD -> "plus"
            AppIcon.ARROW_BACK -> "chevron.backward"
            AppIcon.ARROW_INCOMING -> "arrow.down.left"
            AppIcon.ARROW_OUTGOING -> "arrow.up.right"
            AppIcon.BANK -> "building.columns"
            AppIcon.BUSINESS -> "briefcase"
            AppIcon.CAMERA -> "camera"
            AppIcon.CHECK -> "checkmark"
            AppIcon.CHECK_CIRCLE -> "checkmark.circle.fill"
            AppIcon.CLOSE -> "xmark"
            AppIcon.CREDIT_CARD -> "creditcard"
            AppIcon.DELETE -> "trash"
            AppIcon.DOCUMENT -> "doc.text"
            AppIcon.EMAIL -> "envelope"
            AppIcon.ERROR -> "exclamationmark.circle"
            AppIcon.HELP -> "questionmark.circle"
            AppIcon.INFO -> "info.circle"
            AppIcon.LOCK -> "lock"
            AppIcon.NOTIFICATIONS -> "bell"
            AppIcon.PERSON -> "person"
            AppIcon.PHONE -> "phone"
            AppIcon.PHOTO -> "photo"
            AppIcon.SCHEDULE -> "clock"
            AppIcon.SEARCH -> "magnifyingglass"
            AppIcon.SEND -> "paperplane"
            AppIcon.SERVICES -> "square.grid.2x2"
            AppIcon.SETTINGS -> "gearshape"
            AppIcon.SMARTPHONE -> "iphone"
            AppIcon.SWAP -> "arrow.left.arrow.right"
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
