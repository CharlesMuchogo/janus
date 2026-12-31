package dev.janus.ui.example

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import dev.janus.ui.components.AppActionSheet
import dev.janus.ui.components.AppBackButton
import dev.janus.ui.components.AppBasicAlertDialog
import dev.janus.ui.components.AppButton
import dev.janus.ui.components.AppButtonStyle
import dev.janus.ui.components.AppCardGroup
import dev.janus.ui.components.AppCheckBox
import dev.janus.ui.components.AppCircularProgressIndicator
import dev.janus.ui.components.AppCodeTextField
import dev.janus.ui.components.AppCodeTextFieldStyle
import dev.janus.ui.components.AppDivider
import dev.janus.ui.components.AppDropDown
import dev.janus.ui.components.AppEmptyScreen
import dev.janus.ui.components.AppErrorScreen
import dev.janus.ui.components.AppFilterChip
import dev.janus.ui.components.AppIcon
import dev.janus.ui.components.AppIconTile
import dev.janus.ui.components.AppImagePickerDialog
import dev.janus.ui.components.AppKeyboard
import dev.janus.ui.components.AppLabeledValue
import dev.janus.ui.components.AppLargeTextField
import dev.janus.ui.components.AppListLoading
import dev.janus.ui.components.AppNumberedListItem
import dev.janus.ui.components.AppProgressCircle
import dev.janus.ui.components.AppPromptCard
import dev.janus.ui.components.AppSearchBar
import dev.janus.ui.components.AppSheetAction
import dev.janus.ui.components.AppSnackbar
import dev.janus.ui.components.AppStatusBadge
import dev.janus.ui.components.AppTextField
import dev.janus.ui.components.AppTextFieldIcon
import dev.janus.ui.components.AppTitle
import dev.janus.ui.components.AppTitleStyle
import dev.janus.ui.components.AppTone
import dev.janus.ui.components.TextFieldState
import dev.janus.ui.components.entrance

/**
 * Showcases every component in this library. On Android it renders real Jetpack Compose;
 * on iOS the same calls render real SwiftUI, once a host app registers native renderers
 * (see ios/Templates/JanusRendererProviders.swift for a drop-in implementation).
 */
@Composable
fun ExampleApp() {
    var snackbarMessage by remember { mutableStateOf<String?>(null) }

    Surface(color = MaterialTheme.colorScheme.surfaceVariant) {
        Box(modifier = Modifier.fillMaxSize()) {
            Column(
                modifier =
                    Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
                        .padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
            ) {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    AppBackButton(onClick = { snackbarMessage = "Back tapped" })
                    AppTitle(text = "Janus UI", style = AppTitleStyle.TOP_BAR)
                }
                AppTitle(text = "Components", style = AppTitleStyle.LARGE)

                AppPromptCard(
                    modifier = Modifier.entrance(),
                    title = "Verify your account",
                    subtitle = "Unlock higher limits in a few minutes",
                    actionLabel = "Start verification",
                    tone = AppTone.WARNING,
                    onClose = { snackbarMessage = "Prompt closed" },
                    onClick = { snackbarMessage = "Prompt tapped" },
                )

                FormSection(onMessage = { snackbarMessage = it })
                SelectionSection()
                DisplaySection()
                FeedbackSection(onMessage = { snackbarMessage = it })
            }

            AppSnackbar(message = snackbarMessage, onDismiss = { snackbarMessage = null })
        }
    }
}

@Composable
private fun FormSection(onMessage: (String) -> Unit) {
    AppTitle(text = "Forms", actionLabel = "Reset", onAction = { onMessage("Reset tapped") })

    var email by remember { mutableStateOf("") }
    AppTextField(
        label = "Email",
        value = email,
        placeholder = "you@example.com",
        error = null,
        leadingIcon = AppTextFieldIcon.EMAIL,
        onValueChanged = { email = it },
    )

    var query by remember { mutableStateOf("") }
    AppSearchBar(placeHolder = "Search", query = query, onSearch = { query = it })

    val countries = listOf("Kenya", "Uganda", "Tanzania")
    var country by remember { mutableStateOf(TextFieldState()) }
    AppDropDown(
        label = "Country",
        options = countries,
        selectedOption = country,
        placeholder = "Select a country",
        onOptionSelected = { country = TextFieldState(text = it, isSelected = true) },
    )

    var bio by remember { mutableStateOf("") }
    AppLargeTextField(
        label = "Bio",
        value = bio,
        placeholder = "Tell us about yourself",
        minLines = 3,
        minCharacters = 20,
        maxCharacters = 200,
        onValueChange = { bio = it },
    )

    var otp by remember { mutableStateOf("") }
    AppCodeTextField(value = otp, length = 6, onValueChange = { otp = it })

    var pin by remember { mutableStateOf("") }
    AppCodeTextField(
        value = pin,
        length = 4,
        obscureText = true,
        style = AppCodeTextFieldStyle.CIRCLE,
        onValueChange = { pin = it },
    )
    AppKeyboard(
        onClick = { if (pin.length < 4) pin += it },
        onDelete = { pin = pin.dropLast(1) },
    )

    var subscribed by remember { mutableStateOf(false) }
    AppCheckBox(text = "Subscribe to updates", isSelected = subscribed, onCheckChange = { subscribed = it })

    var showDialog by remember { mutableStateOf(false) }
    AppButton(text = "Submit", onClick = { showDialog = true })
    AppButton(text = "Cancel", style = AppButtonStyle.SECONDARY, onClick = {})
    if (showDialog) {
        AppBasicAlertDialog(
            onDismiss = { showDialog = false },
            title = "Submit form?",
            message = "Email: $email",
            onConfirm = { onMessage("Submitted") },
        )
    }
}

@Composable
private fun SelectionSection() {
    AppTitle(text = "Filters")
    var selected by remember { mutableStateOf("All") }
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        listOf("All", "Sent", "Received").forEach { filter ->
            AppFilterChip(text = filter, isSelected = selected == filter, onClick = { selected = filter })
        }
    }
}

@Composable
private fun DisplaySection() {
    AppTitle(text = "Details")
    AppTitle(text = "TRANSFER", style = AppTitleStyle.GROUP)
    AppCardGroup {
        Row(
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            AppIconTile(icon = AppIcon.SEND)
            AppLabeledValue(modifier = Modifier.weight(1f), title = "Recipient", text = "Jane Doe")
            AppStatusBadge(text = "Completed", tone = AppTone.SUCCESS, icon = AppIcon.CHECK_CIRCLE)
        }
        AppDivider()
        Row(
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            AppIconTile(icon = AppIcon.SCHEDULE, tone = AppTone.WARNING)
            AppLabeledValue(modifier = Modifier.weight(1f), title = "Status", text = "Awaiting approval")
            AppStatusBadge(text = "Pending", tone = AppTone.WARNING)
        }
    }

    AppNumberedListItem(index = "1", text = "Upload your ID", onDelete = {})
    AppNumberedListItem(index = "2", text = "Take a selfie")

    Row(horizontalArrangement = Arrangement.spacedBy(24.dp)) {
        AppProgressCircle(label = "60%", progress = 0.6f)
        AppCircularProgressIndicator()
    }
}

@Composable
private fun FeedbackSection(onMessage: (String) -> Unit) {
    AppTitle(text = "Feedback")

    var showSheet by remember { mutableStateOf(false) }
    var showImagePicker by remember { mutableStateOf(false) }
    AppButton(text = "Show action sheet", style = AppButtonStyle.SECONDARY, onClick = { showSheet = true })
    AppButton(text = "Pick an image", style = AppButtonStyle.SECONDARY, onClick = { showImagePicker = true })
    AppButton(text = "Show error snackbar", style = AppButtonStyle.DESTRUCTIVE, onClick = { onMessage("Something failed") })

    if (showSheet) {
        AppActionSheet(
            title = "Wallet",
            actions =
                listOf(
                    AppSheetAction(label = "Share", icon = AppIcon.SEND, onClick = { onMessage("Share") }),
                    AppSheetAction(label = "Delete", icon = AppIcon.DELETE, destructive = true, onClick = { onMessage("Delete") }),
                ),
            onDismiss = { showSheet = false },
        )
    }
    if (showImagePicker) {
        AppImagePickerDialog(
            onDismiss = { showImagePicker = false },
            onPickImage = { onMessage("Gallery") },
            onCaptureImage = { onMessage("Camera") },
        )
    }

    AppListLoading(rows = 2)
    AppEmptyScreen(modifier = Modifier.fillMaxWidth().height(240.dp), message = "No transactions yet")
    AppErrorScreen(modifier = Modifier.fillMaxWidth().height(240.dp), onRetry = { onMessage("Retrying") })
}
