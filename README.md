# Janus UI

A Compose Multiplatform design system for Kotlin Multiplatform apps. On Android it renders real
Jetpack Compose; on iOS the same composable calls render real SwiftUI, via renderers your app
registers at startup.

Targets: Android (minSdk 24), `iosArm64`, `iosSimulatorArm64`.

Requirements for apps using it (from 1.3.0): Kotlin 2.5+, Compose Multiplatform 1.13+, and an Android
`compileSdk` of 37.1 or later:

```kotlin
android {
    compileSdk {
        version = release(37) { minorApiLevel = 1 }
    }
}
```

Apps that can't upgrade yet can stay on `1.2.2` (Kotlin 2.4, Compose Multiplatform 1.10+, compileSdk 37).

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
            implementation("com.github.CharlesMuchogo.janus:janus-ui:1.3.1")
        }
    }
}
```

**Android-only project:**

```kotlin
dependencies {
    implementation("com.github.CharlesMuchogo.janus:janus-ui-android:1.3.1")
}
```

Replace `1.3.1` with the [latest release](https://github.com/CharlesMuchogo/janus/releases). Versions are plain numbers; releases before 1.2.2 were tagged with a `v` prefix (e.g. `v1.2.0`).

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

Every leaf component is native on both platforms: Jetpack Compose (Material 3) on Android and
SwiftUI on iOS.

**Inputs**

| Component | Description |
|---|---|
| `AppButton` | Button with `PRIMARY`/`SECONDARY`/`DESTRUCTIVE` styles and a built-in loading state (`loading`, `loadingText`). |
| `AppTextField` | Text field with label, placeholder, error text, optional leading/trailing icon (`AppTextFieldIcon`), password visibility toggle, and keyboard/IME configuration. |
| `AppLargeTextField` | Multi-line text field with an optional character counter (`minCharacters`, `maxCharacters`). Input past the maximum is cut off. |
| `AppCodeTextField` | OTP/PIN entry with one cell per character, in `BOX` or `CIRCLE` style, with optional `obscureText`. Input is limited to `length` and, for number keyboards, to digits only. Supports SMS code AutoFill on iOS. Set `readOnly` for display-only entry driven by `AppKeyboard`. |
| `AppKeyboard` | On-screen numeric keypad with a delete key. |
| `AppDropDown` | Single-choice dropdown over any `List<T>`, labeled with `optionLabel`. |
| `AppSearchBar` | Search input with a query string and `onSearch` callback. |
| `AppCheckBox` | Labeled checkbox. |
| `AppFilterChip` | Selectable filter chip. |

**Display**

| Component | Description |
|---|---|
| `AppTitle` | Heading in `LARGE`, `SECTION`, `GROUP` or `TOP_BAR` style, with an optional trailing action. |
| `AppLabeledValue` | A small muted title above a bold value. |
| `AppStatusBadge` | Pill-shaped status label, colored by `AppTone`, with an optional icon. |
| `AppIconTile` | Rounded or `circular` tile holding an `AppIcon`, colored by `AppTone`. |
| `AppPromptCard` | Tappable call-to-action card with icon, title, subtitle, action label and an optional close button. |
| `AppNumberedListItem` | Numbered list row with an optional delete action. |
| `AppProgressCircle` | Progress ring (`progress` from 0 to 1) with a centered label. |
| `AppCircularProgressIndicator` | Indeterminate spinner. |
| `AppDivider` | Hairline divider with a start indent. |
| `AppBackButton` | Back navigation button. Set `inverted` for a white icon over images or camera views. |

**Feedback and states**

| Component | Description |
|---|---|
| `AppBasicAlertDialog` | Simple alert dialog with a title, message, and confirm/dismiss actions. |
| `AppActionSheet` | List of actions (`AppSheetAction`). Shown as a Material bottom sheet on Android and a system action sheet on iOS. |
| `AppImagePickerDialog` | Ready-made `AppActionSheet` with gallery, camera and an optional file option. |
| `AppSnackbar` | Success or error toast. Shown while `message` is non-null and dismissed automatically after `durationMillis`. |
| `AppListLoading` | Pulsing skeleton rows for list loading states. |
| `AppEmptyScreen` | Empty or success state with icon, message and optional action. A non-neutral `tone` colors the icon. |
| `AppErrorScreen` | Error state with icon, message and retry button. |

**Shared types and Compose helpers**

- `AppIcon` is a cross-platform icon set (a Material icon on Android, an SF Symbol on iOS).
- `AppTone` is the semantic color: `ACCENT`, `SUCCESS`, `WARNING`, `CRITICAL` or `NEUTRAL`.
- `TextFieldState` holds a field's `text`, `isSelected` and `error` together.
- `AppCardGroup`, `AppCenteredColumn` and `AppShapes` are layout containers. They take composable
  content, so they render with Compose on both platforms.
- `Modifier.pressable` gives press-to-scale feedback, `Modifier.entrance` gives a staggered
  fade-and-rise entrance, and `Modifier.removeRipple` gives a click with no ripple.

### iOS setup

On iOS, each native component is backed by a renderer interface in `dev.janus.ui.components`
(e.g. `AppButtonRenderer`, `AppDropDownRenderer`) that your app implements in Swift. The SwiftUI
views live in the `JanusUI` Swift package. Add it in Xcode with **File > Add Package Dependencies…**
using `https://github.com/CharlesMuchogo/janus.git`, pick the same version as your Gradle dependency, and
link the `JanusUI` product to your app target. Keep the two versions in sync: the renderer interfaces
come from the Kotlin library and the SwiftUI views from the Swift package.

The fastest setup is to copy
[`ios/Templates/JanusRendererProviders.swift`](ios/Templates/JanusRendererProviders.swift) into your
app target, change `import ComposeApp` to the name of the Kotlin framework that exports janus-ui,
and register every renderer at startup, **before** any Janus composable is first used:

```swift
@main
struct iOSApp: App {
    init() {
        JanusRenderers.registerAll()
    }
    // ...
}
```

To export janus-ui to Swift, add it as an `api` dependency and `export` it from your framework:

```kotlin
iosTarget.binaries.framework {
    baseName = "ComposeApp"
    export("com.github.CharlesMuchogo.janus:janus-ui:1.3.1")
}
```

If a renderer isn't registered, the component falls back to its Compose implementation and logs a warning once.
This also lets headless Compose UI tests (`runComposeUiTest`) run on iOS.

#### Navigation transitions

Native views are drawn above Compose, so they don't fade with a Compose transition on their own. Without help, a
screen that fades out during navigation leaves its native search bar, buttons and fields fully visible on top
of the incoming screen. Wrap each navigation destination so its native views fade with it:

```kotlin
composable<ServicesPage> {
    FadeNativeComponentsWithTransition {
        ServicesRoot(animatedVisibilityScope = this@composable)
    }
}
```

`FadeNativeComponentsWithTransition` works in any `AnimatedVisibilityScope` (navigation destinations,
`AnimatedVisibility`, `AnimatedContent`). For custom cases, provide `LocalNativeComponentAlpha` yourself.
It has no effect on Android.

## Building locally

```bash
./gradlew build
./gradlew publishToMavenLocal   # publish to ~/.m2 for local testing
```

## License

No license file is currently included in this repository.
