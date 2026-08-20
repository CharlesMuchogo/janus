package dev.janus.ui.example

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import dev.janus.ui.components.AppBasicAlertDialog
import dev.janus.ui.components.AppButton
import dev.janus.ui.components.AppCheckBox
import dev.janus.ui.components.AppSearchBar
import dev.janus.ui.components.AppTextField
import dev.janus.ui.components.AppTextFieldIcon

/**
 * Showcases every component in this library. On Android it renders real Jetpack Compose;
 * on iOS the same calls render real SwiftUI, once a host app registers native renderers
 * (see iosApp/iOSApp.swift in the Lypa repo for a full example of that wiring).
 */
@Composable
fun ExampleApp() {
    Surface(color = MaterialTheme.colorScheme.background) {
        Column(
            modifier =
                Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            Text("Janus UI", style = MaterialTheme.typography.headlineMedium)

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
            AppSearchBar(
                placeHolder = "Search",
                query = query,
                onSearch = { query = it },
            )

            var subscribed by remember { mutableStateOf(false) }
            AppCheckBox(
                text = "Subscribe to updates",
                isSelected = subscribed,
                onCheckChange = { subscribed = it },
            )

            var showDialog by remember { mutableStateOf(false) }
            var loading by remember { mutableStateOf(false) }
            AppButton(
                text = "Submit",
                loading = loading,
                onClick = { showDialog = true },
            )

            if (showDialog) {
                AppBasicAlertDialog(
                    onDismiss = { showDialog = false },
                    title = "Submit form?",
                    message = "Email: $email",
                    onConfirm = { loading = true },
                )
            }
        }
    }
}
