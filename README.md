<div align="center">

# 🧩 MoreApps

**Showcase your other apps in a Material 3 Expressive dialog and show optional or required update prompts — all driven by a single hosted JSON file.**

Built with Compose Multiplatform for **Android** (API 24+) and **Desktop (JVM)**.

[![Maven Central](https://img.shields.io/maven-central/v/io.github.raghavsatyadev/moreapps?style=flat-square)](https://central.sonatype.com/artifact/io.github.raghavsatyadev/moreapps)
[![Platforms](https://img.shields.io/badge/Platforms-Android%20%7C%20Desktop-0f766e?style=flat-square)](#quick-start)
[![License: Apache 2.0](https://img.shields.io/badge/License-Apache_2.0-f59e0b?style=flat-square)](LICENSE)

[Quick Start](#quick-start) · [JSON Format &amp; Migration Guide](docs/configuration.md) · [Sample JSON](Resources/more_apps.json)

</div>

<p align="center">
  <img src="Resources/preview.png" width="30%" alt="More Apps dialog listing apps with icons, descriptions, and ratings" />
  <img src="Resources/update-soft.png" width="30%" alt="Optional soft update dialog" />
  <img src="Resources/update-hard.png" width="30%" alt="Required hard update dialog" />
</p>

---

## What It Does

- **Cross-promote your catalog:** Display your other apps with icons, ratings, descriptions, and direct store links styled automatically with your app's `MaterialTheme`.
- **Soft &amp; required update prompts:** Remind users gently when a new version is out, require an update below `min_version`, or redirect users if an app moves to a new listing.
- **Zero dependency conflicts:** Bundles its own isolated Koin graph, Ktor client, and Coil image loader so it never interferes with your app's setup.

## Quick Start

```kotlin
// build.gradle.kts (minSdk 24, Compose Multiplatform 1.13+)
dependencies {
    implementation("io.github.raghavsatyadev:moreapps:3.0.0")
}
```

1. **Initialize once** (Android `Application.onCreate` or Desktop `main`):

```kotlin
// Android
MoreApps.initialize(this, JSON_URL)
MoreApps.schedulePeriodicCheck(this, smallIcon = R.drawable.ic_small_icon) // optional, every 7 days

// Desktop
MoreApps.initialize(JSON_URL, packageName = "com.example.app", versionCode = 24)
```

2. **Show dialogs in Compose:**

```kotlin
// Show your other apps
if (showMoreApps) MoreAppsDialog(onDismiss = { showMoreApps = false })

// Place once near your root composable for automatic update/redirect prompts
UpdatePromptHost(onResult = { type -> /* optional splash hook */ })
```

See the **[JSON Format, Options &amp; 2.x Migration Guide](docs/configuration.md)** for full configuration details, or run the included sample (`./gradlew :sample:androidApp:installDebug` / `:sample:desktopApp:run`).

---

## Support

<div align="center">

<a href="https://raghavsatyadev.github.io/donate/">
  <picture>
    <source media="(prefers-color-scheme: dark)" srcset="https://raghavsatyadev.github.io/donate/card-dark.png">
    <img src="https://raghavsatyadev.github.io/donate/card-light.png" width="720" alt="Support my work: scan the QR or copy the UPI ID satyadev@goaxb">
  </picture>
</a>

</div>

```text
satyadev@goaxb
```

<div align="center">

Outside India:

[![Sponsor on GitHub](https://img.shields.io/badge/Sponsor_on-GitHub-ea4aaa?style=for-the-badge&logo=githubsponsors&logoColor=white)](https://github.com/sponsors/raghavsatyadev)

</div>

## License

Licensed under the [Apache License 2.0](LICENSE).
