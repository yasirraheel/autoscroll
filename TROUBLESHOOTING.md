# Troubleshooting & Setup Guide

## Pre-Build Checklist

- [ ] Android Studio is installed and up to date
- [ ] Android SDK is installed (API 36)
- [ ] Java JDK 11+ is installed
- [ ] Project is open in Android Studio
- [ ] Gradle has synced successfully

## Common Issues & Solutions

### Issue 1: "Gradle sync failed"
**Solution:**
```
1. Click "Sync Now" when prompted
2. If it fails, try:
   - File → Sync Project with Gradle Files
   - Build → Clean Project
   - Build → Rebuild Project
```

### Issue 2: "JAVA_HOME not set"
**Solution (Windows):**
```
1. Android Studio → File → Settings
2. Search for "JDK location"
3. Click "Download JDK" or set existing path
4. Restart Android Studio
```

### Issue 3: "Android SDK not found"
**Solution:**
```
1. Android Studio → Tools → SDK Manager
2. Click SDK Platforms tab
3. Check "Android 14" (API 36)
4. Click Apply → OK
5. Wait for download
```

### Issue 4: "Cannot find symbol" errors
**Solution:**
```
1. File → Sync Project with Gradle Files
2. Build → Clean Project
3. Build → Rebuild Project
4. If error persists, check:
   - Fragment imports in Java files
   - R.id references match layout file IDs
```

### Issue 5: App crashes on startup
**Solution:**
```
1. Check logcat for error message
2. Verify all 3 Java files exist:
   - MainActivity.java
   - EditorFragment.java
   - StudioFragment.java
3. Verify all layout files exist:
   - activity_main.xml
   - fragment_editor.xml
   - fragment_studio.xml
4. Check AndroidManifest.xml has all activities
```

## File Verification

Make sure these files are in correct locations:

```
AutoScroll/
├── app/
│   ├── src/
│   │   └── main/
│   │       ├── java/com/local/autoscroll/
│   │       │   ├── MainActivity.java          ✓
│   │       │   ├── EditorFragment.java        ✓
│   │       │   └── StudioFragment.java        ✓
│   │       ├── res/
│   │       │   ├── layout/
│   │       │   │   ├── activity_main.xml      ✓
│   │       │   │   ├── fragment_editor.xml    ✓
│   │       │   │   └── fragment_studio.xml    ✓
│   │       │   ├── drawable/
│   │       │   │   └── button_gradient.xml    ✓
│   │       │   ├── values/
│   │       │   │   ├── colors.xml             ✓
│   │       │   │   ├── strings.xml            ✓
│   │       │   │   └── themes.xml             ✓
│   │       │   └── AndroidManifest.xml        ✓
│   └── build.gradle                           ✓
└── README.md                                   ✓
```

## Build Steps

### Step 1: Clean Project
```
Build → Clean Project
(Wait for completion)
```

### Step 2: Sync Gradle
```
File → Sync Project with Gradle Files
(Wait for sync to complete)
```

### Step 3: Build APK
```
Build → Build Bundle(s) / APK(s) → Build APK
(Wait for build to finish)
```

### Step 4: Run on Device
```
Run → Run 'app'
Select your device or emulator
```

## Running on Physical Device

### Prerequisites:
1. USB cable
2. Developer mode enabled on phone
3. USB Debugging enabled

### Steps:
```
1. Connect phone with USB cable
2. Android Studio should detect it
3. Click Run (Shift + F10)
4. Select your device from list
5. Click OK
```

## Running on Emulator

### Create Emulator:
```
1. Tools → AVD Manager
2. Click "Create Virtual Device"
3. Select "Pixel 4" device
4. Choose "Android 14" (API 36)
5. Click Finish
6. Click Play button to start emulator
```

### Run App:
```
1. Emulator should be running
2. Click Run (Shift + F10)
3. Select emulator from device list
4. Wait for app to launch
```

## Gradle Sync Issues

If Gradle sync keeps failing:

```
1. File → Invalidate Caches / Restart
2. Choose "Invalidate and Restart"
3. Wait for Android Studio to restart
4. File → Sync Project with Gradle Files
5. Wait 5 minutes for sync to complete
```

## Import/Dependency Issues

If imports are red/underlined:

```
1. Right-click on red import
2. Select "Add dependency"
3. Or manually in build.gradle:
   - Add: implementation 'androidx.fragment:fragment:1.6.2'
   - Sync Gradle
```

## Runtime Issues

### Blank Screen After Launch:
```
1. Wait 10 seconds (app is initializing)
2. If still blank, check logcat for errors
3. Force stop and restart app
```

### Settings Not Saving:
```
1. Go to Settings → Apps → Studio Scroller
2. Clear Cache
3. Restart app
```

### Text Not Displaying:
```
1. Check text input has content
2. Click "Open Teleprompter" button
3. Wait for screen to load
```

### Scroll Not Working:
```
1. Check speed slider isn't at 0%
2. Click Play button to start auto-scroll
3. Try dragging text manually
```

## Logcat Debugging

View error messages:
```
1. Android Studio bottom panel
2. Click Logcat tab
3. Device from dropdown should be selected
4. Look for red ERROR messages
5. Copy error and search for solution
```

## Performance Optimization

If app is slow:

```
1. Reduce text length
2. Use simpler font (Modern instead of Urdu)
3. Lower target API by 1 version
4. Close other apps
5. Restart emulator
```

## Reset/Clean Install

If everything fails:

```
1. Build → Clean Project
2. File → Invalidate Caches / Restart
3. Restart Android Studio
4. Delete build folder manually:
   - app/build/
   - Delete it
5. Build → Rebuild Project
6. Run app
```

## Support Resources

- **Android Docs**: https://developer.android.com/docs
- **Gradle Guide**: https://gradle.org/
- **AndroidX**: https://developer.android.com/jetpack/androidx
- **Material Design**: https://material.io/

## Quick Commands

### Via Terminal in Android Studio:
```
# Clean build
./gradlew clean

# Build APK
./gradlew build

# Run tests
./gradlew test

# Build specific variant
./gradlew assembleDebug
```

## Final Checklist Before Running

- [ ] All 3 Java files exist
- [ ] All 3 layout XML files exist
- [ ] build.gradle has fragment dependency
- [ ] AndroidManifest.xml updated
- [ ] Gradle sync successful
- [ ] Device/Emulator connected
- [ ] No red errors in code

## Success Signs

When app is working correctly, you should see:
- ✓ Editor screen loads with text input
- ✓ Colors appear correct (dark background)
- ✓ Buttons are clickable
- ✓ Text saves automatically
- ✓ Font dropdown works
- ✓ Color presets appear
- ✓ "Open Teleprompter" switches screens
- ✓ Teleprompter shows your text
- ✓ Speed slider works
- ✓ Play/Pause button toggles

---

If you encounter any other issues, check the logcat output (bottom panel) for specific error messages. Share the error with your development team or search Stack Overflow for the specific error code.
