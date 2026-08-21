# Janus UI

A Compose Multiplatform design system for Kotlin Multiplatform apps. On Android it renders real
Jetpack Compose; on iOS the same composable calls render real SwiftUI, via renderers your app
registers at startup.

Targets: `androidLibrary` (minSdk 24, compileSdk 37), `iosArm64`, `iosSimulatorArm64`.

## Installation

Add the JitPack repository in your `settings.gradle.kts`:

```kotlin
dependencyResolutionManagement {
    repositories {
        maven("https://jitpack.io")
        // ...your existing repositories
    }
}
```

Then add the dependency.

**Kotlin Multiplatform project** — in the module's `commonMain` source set:

```kotlin
kotlin {
    sourceSets {
        commonMain.dependencies {
            implementation("com.github.CharlesMuchogo:janus:v1.0.0")
        }
    }
}
```

**Android-only project:**

```kotlin
dependencies {
    implementation("com.github.CharlesMuchogo.janus:janus-ui-android:v1.0.0")
}
```

Replace `v1.0.0` with the [latest tag](https://github.com/CharlesMuchogo/janus/tags).

## Usage

All components are `@Composable` functions in `dev.janus.ui.components`.

```kotlin
import dev.janus.ui.components.AppBasicAlertDialog
import dev.janus.ui.components.AppButton
import dev.janus.ui.components.AppCheckBox
import dev.janus.ui.components.AppSearchBar
import dev.janus.ui.components.AppTextField
import dev.janus.ui.components.AppTextFieldIcon

@Composable
fun ExampleForm() {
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
    AppButton(
        text = "Submit",
        onClick = { showDialog = true },
    )

    if (showDialog) {
        AppBasicAlertDialog(
            onDismiss = { showDialog = false },
            title = "Submit form?",
            message = "Email: $email",
            onConfirm = { /* ... */ },
        )
    }
}
```

See `example/` in this repo for a full runnable sample (Android app under `example/androidApp`,
shared UI under `example/src/commonMain`).

### Components

| Component | Description |
|---|---|
| `AppButton` | Button with `PRIMARY`/`SECONDARY`/`DESTRUCTIVE` styles and a built-in loading state (`loading`, `loadingText`). |
| `AppTextField` | Text field with label, placeholder, error text, optional leading/trailing icon (`AppTextFieldIcon`), password visibility toggle, and keyboard/IME configuration. |
| `AppCheckBox` | Labeled checkbox. |
| `AppSearchBar` | Search input with a query string and `onSearch` callback. |
| `AppBasicAlertDialog` | Simple alert dialog with a title, message, and confirm/dismiss actions. |

`TextFieldState` (`dev.janus.ui.components`) is a small `data class` you can use to hold a text
field's `text`, `isSelected`, and `error` together in one state object.

### iOS setup

On iOS, each component is backed by an interface in `dev.janus.ui.components`
(`AppButtonRenderer`, `AppTextFieldRenderer`, `AppCheckBoxRenderer`, `AppSearchBarRenderer`,
`AppBasicAlertDialogRenderer`) that your app implements in Swift with real SwiftUI views, then
registers on `NativeComponentRenderers` **before** any Janus composable is first used:

```kotlin
NativeComponentRenderers.appButton = MySwiftAppButtonRenderer()
NativeComponentRenderers.appTextField = MySwiftAppTextFieldRenderer()
NativeComponentRenderers.appCheckBox = MySwiftAppCheckBoxRenderer()
NativeComponentRenderers.appSearchBar = MySwiftAppSearchBarRenderer()
NativeComponentRenderers.appBasicAlertDialog = MySwiftAppBasicAlertDialogRenderer()
```

If a renderer isn't registered, the component falls back to a placeholder view on iOS.

## Building locally

```bash
./gradlew build
./gradlew publishToMavenLocal   # publish to ~/.m2 for local testing
```

## License

No license file is currently included in this repository.
