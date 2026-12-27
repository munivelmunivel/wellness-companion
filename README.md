# Wellness Companion (Android / Flutter)

An offline-first Android wellness & habit companion featuring:
- **Gradual Wind-Down Checklist** (dim lights, phone away, alarm set) + **Morning Energy Check-in**
- **Gamification**: Virtual Plant Avatar (`thriving`, `healthy`, `tired`, `wilted`), XP, Levels, Streaks, and Badges
- **Weekly Insights**: Hydration bar charts (`fl_chart`) + JSON/CSV export (`share_plus`)
- **Persistent Background Service & Exact Alarms**: `flutter_foreground_task` + `flutter_local_notifications` with `SCHEDULE_EXACT_ALARM`, `USE_EXACT_ALARM`, and `REQUEST_IGNORE_BATTERY_OPTIMIZATIONS`
- **Home Screen Widgets**: Native Kotlin 1x1 (`WaterQuickWidgetProvider`) and 4x2 (`WellnessDashboardWidgetProvider`) widgets for `+250ml` water and walk timer toggle without opening the app.

## Setup Instructions

1. **Prerequisites**:
   - Flutter SDK (`>=3.3.0`)
   - Android SDK (compileSdk 34+, minSdk 24+)

2. **Install Dependencies**:
   ```bash
   flutter pub get
   ```

3. **Run on Android**:
   ```bash
   flutter run
   ```

4. **Permissions**:
   - On first launch, grant **Notifications**, **Exact Alarms**, and **Ignore Battery Optimizations** when prompted so background reminders and wind-down alarms are never killed by Android Doze mode.

5. **Add Home Screen Widgets**:
   - Long-press your Android home screen -> **Widgets** -> **Wellness Companion** -> drag either **Quick Water (+250ml)** (1x1) or **Wellness Quick Actions** (4x2).
