# MoreApps — JSON Format & Migration Guide

## JSON Configuration Format

Host a JSON array at any HTTPS URL (GitHub raw, CDN, or your own server). Update fields are optional — omitted fields fall back to safe defaults.

```json
[
  {
    "image_link": "https://example.com/icon.png",
    "name": "More Apps",
    "rating": 4.5,
    "app_link": "https://play.google.com/store/apps/details?id=com.rocky.moreapps.example",
    "package_name": "com.rocky.moreapps.example",
    "description": "Showcase your other apps in a beautiful way.",
    "min_version": 14,
    "current_version": 15,
    "show_in_dialog": true,
    "redirect_details": {
      "enable": false,
      "hard_redirect": false,
      "dialog_title": "Redirect Notice",
      "dialog_message": "We have uploaded our app to a new location",
      "positive_button": "Redirect",
      "negative_button": "Cancel",
      "app_link": "https://play.google.com/store/apps/details?id=com.example.new"
    },
    "soft_update_details": {
      "enable": true,
      "dialog_show_count": 3,
      "notification_show_count": 3,
      "dialog_title": "Update available",
      "dialog_message": "A new version is out.",
      "positive_button": "Update",
      "negative_button": "Later"
    },
    "hard_update_details": {
      "enable": true,
      "dialog_title": "Update required",
      "dialog_message": "This version is no longer supported.",
      "positive_button": "Update"
    }
  }
]
```

| Field | Meaning |
| --- | --- |
| `show_in_dialog` | `false` hides the app from the More Apps dialog |
| `min_version` | Installed versions below this trigger a required (hard) update prompt |
| `current_version` | Installed versions below this trigger a dismissible (soft) update prompt |
| `redirect_details` | Direct users to a new store listing (e.g. after moving listings) |
| `redirect_details.hard_redirect` | Prevents continuing into the old app until updated/moved |
| `soft_update_details.dialog_show_count` | Max times the soft dialog shows per `current_version` (`0` = every launch) |
| `soft_update_details.notification_show_count` | Max times the background notification shows per `current_version` |

Full sample file: [Resources/more_apps.json](../Resources/more_apps.json)

---

## Custom Dialog & Prompt Options

```kotlin
MoreAppsDialog(
    onDismiss = { show = false },
    title = "Our other apps",
    hidePackages = setOf("com.example.hidden"),
    openInStore = true,
    onAppClick = { app -> analytics.log(app.packageName) },
)
```

Manual update prompt control (instead of `UpdatePromptHost`):

```kotlin
val prompt = MoreApps.pendingPrompt()        // null when nothing is due
if (prompt != null) {
    MoreApps.markPromptShown(prompt)         // counts towards dialog_show_count
    // UpdateDialog(prompt, onDismiss = { ... })
}
MoreApps.dialogToShow()                      // raw decision, ignoring show limits
```

---

## Migrating from 2.x

- `MoreAppsBuilder(...).buildAndShow(...)` → `MoreAppsDialog(onDismiss = ...)`
- `ForceUpdater.showDialogLive(...)` → `UpdatePromptHost()`
- `ForceUpdater.dialogToShow(context, app)` → `MoreApps.dialogToShow()`
- `setPeriodicSettings(...)` → `MoreApps.schedulePeriodicCheck(...)`
- Custom XML layouts, fonts, and colors are removed: styling now follows your app's `MaterialTheme`.
- Remove any `WorkManagerInitializer` manifest override and `Configuration.Provider` implementation; they are no longer needed.
- Existing soft-update dialog counts carry over; the notification count starts fresh once.
