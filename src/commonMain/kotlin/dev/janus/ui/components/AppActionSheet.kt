package dev.janus.ui.components

import androidx.compose.runtime.Composable

data class AppSheetAction(
    val label: String,
    val icon: AppIcon? = null,
    val destructive: Boolean = false,
    val onClick: () -> Unit,
)

@Composable
expect fun AppActionSheet(
    title: String,
    actions: List<AppSheetAction>,
    onDismiss: () -> Unit,
    message: String? = null,
    cancelLabel: String = "Cancel",
)

@Composable
fun AppImagePickerDialog(
    onDismiss: () -> Unit,
    onPickImage: () -> Unit,
    onCaptureImage: () -> Unit,
    onPickFile: (() -> Unit)? = null,
    title: String = "Add Photo",
) {
    AppActionSheet(
        title = title,
        actions =
            listOfNotNull(
                AppSheetAction(label = "Pick from gallery", icon = AppIcon.PHOTO, onClick = onPickImage),
                AppSheetAction(label = "Take a photo", icon = AppIcon.CAMERA, onClick = onCaptureImage),
                onPickFile?.let { AppSheetAction(label = "Pick a file", icon = AppIcon.DOCUMENT, onClick = it) },
            ),
        onDismiss = onDismiss,
    )
}
