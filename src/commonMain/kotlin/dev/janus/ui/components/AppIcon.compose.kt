package dev.janus.ui.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBackIos
import androidx.compose.material.icons.automirrored.filled.HelpOutline
import androidx.compose.material.icons.automirrored.outlined.Send
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.NorthEast
import androidx.compose.material.icons.filled.SouthWest
import androidx.compose.material.icons.filled.SwapHoriz
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.PhotoCamera
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.VerifiedUser
import androidx.compose.material.icons.outlined.AccountBalance
import androidx.compose.material.icons.outlined.BusinessCenter
import androidx.compose.material.icons.outlined.MiscellaneousServices
import androidx.compose.material.icons.outlined.PhoneAndroid
import androidx.compose.material.icons.outlined.CreditCard
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material.icons.outlined.Description
import androidx.compose.material.icons.outlined.ErrorOutline
import androidx.compose.material.icons.outlined.Image
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material.icons.outlined.Phone
import androidx.compose.material.icons.outlined.Schedule
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material.icons.outlined.Wallet
import androidx.compose.material.icons.outlined.WarningAmber
import androidx.compose.ui.graphics.vector.ImageVector

internal fun AppIcon.toImageVector(): ImageVector =
    when (this) {
        AppIcon.ADD -> Icons.Default.Add
        AppIcon.ARROW_BACK -> Icons.AutoMirrored.Filled.ArrowBackIos
        AppIcon.ARROW_INCOMING -> Icons.Filled.SouthWest
        AppIcon.ARROW_OUTGOING -> Icons.Filled.NorthEast
        AppIcon.BANK -> Icons.Outlined.AccountBalance
        AppIcon.BUSINESS -> Icons.Outlined.BusinessCenter
        AppIcon.CAMERA -> Icons.Default.PhotoCamera
        AppIcon.CHECK -> Icons.Filled.Check
        AppIcon.CHECK_CIRCLE -> Icons.Default.CheckCircle
        AppIcon.CLOSE -> Icons.Default.Close
        AppIcon.CREDIT_CARD -> Icons.Outlined.CreditCard
        AppIcon.DELETE -> Icons.Outlined.Delete
        AppIcon.DOCUMENT -> Icons.Outlined.Description
        AppIcon.EMAIL -> Icons.Default.Email
        AppIcon.ERROR -> Icons.Outlined.ErrorOutline
        AppIcon.HELP -> Icons.AutoMirrored.Filled.HelpOutline
        AppIcon.INFO -> Icons.Outlined.Info
        AppIcon.LOCK -> Icons.Default.Lock
        AppIcon.NOTIFICATIONS -> Icons.Outlined.Notifications
        AppIcon.PERSON -> Icons.Default.Person
        AppIcon.PHONE -> Icons.Outlined.Phone
        AppIcon.PHOTO -> Icons.Outlined.Image
        AppIcon.SCHEDULE -> Icons.Outlined.Schedule
        AppIcon.SEARCH -> Icons.Default.Search
        AppIcon.SEND -> Icons.AutoMirrored.Outlined.Send
        AppIcon.SERVICES -> Icons.Outlined.MiscellaneousServices
        AppIcon.SETTINGS -> Icons.Outlined.Settings
        AppIcon.SMARTPHONE -> Icons.Outlined.PhoneAndroid
        AppIcon.SWAP -> Icons.Filled.SwapHoriz
        AppIcon.VERIFIED -> Icons.Default.VerifiedUser
        AppIcon.WALLET -> Icons.Outlined.Wallet
        AppIcon.WARNING -> Icons.Outlined.WarningAmber
    }
