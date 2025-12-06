# Studio Scroller - Android Teleprompter App

A modern, user-friendly teleprompter app for Android with customizable fonts, colors, and smooth scrolling.

## Features

✨ **Core Functionality**
- Text input with live save to local storage
- Multiple font styles (Modern, Serif, Urdu)
- Customizable background and text colors
- Preset color themes (Black, White, Green, Blue, Red)
- Adjustable scroll speed
- Adjustable font size
- Manual drag-to-scroll support
- Play/Pause control
- Reset scroll position

🎨 **Design Highlights**
- Dark modern UI inspired by web design trends
- Material Design components
- Touch-friendly controls
- Responsive layout
- Smooth animations

## Installation & Setup

### Prerequisites
- Android Studio (latest version)
- JDK 11 or higher
- Android SDK 24+ (minimum API level)

### Steps to Build

1. Open the project in Android Studio
2. Wait for Gradle sync to complete
3. Connect an Android device or start an emulator
4. Click **Run** or press `Shift + F10`

### Build Configuration
- Minimum API Level: 24
- Target API Level: 36
- Compile SDK: 36

## App Structure

```
src/main/
├── java/com/local/autoscroll/
│   ├── MainActivity.java          # Main activity, fragment management
│   ├── EditorFragment.java        # Text editor & settings
│   └── StudioFragment.java        # Teleprompter view
├── res/
│   ├── layout/
│   │   ├── activity_main.xml      # Main container
│   │   ├── fragment_editor.xml    # Editor UI
│   │   └── fragment_studio.xml    # Teleprompter UI
│   ├── drawable/
│   │   └── button_gradient.xml    # Gradient button style
│   └── values/
│       ├── colors.xml             # Color palette
│       ├── strings.xml            # String resources
│       └── themes.xml             # Theme configuration
```

## How to Use

### 1. Text Entry Screen
- Paste or type your script in the text area
- Changes are automatically saved
- Select font style from dropdown
- Choose background and text colors using presets or custom pickers
- Click "Open Teleprompter"

### 2. Teleprompter Screen
- **Speed Slider**: Control scroll speed (0-100%)
- **Size Slider**: Adjust font size (20-120px)
- **Play/Pause**: Start/stop auto-scrolling
- **Reset**: Return to top
- **Drag**: Manually scroll by dragging on text
- **Back**: Return to editor

## Data Storage

All settings are saved to SharedPreferences:
- `text_content`: User's script text
- `font`: Selected font style
- `bg_color`: Background color
- `text_color`: Text color
- `speed`: Scroll speed setting
- `font_size`: Font size setting

## Dependencies

```gradle
- androidx.appcompat:appcompat:1.x
- com.google.android.material:material:1.x
- androidx.activity:activity:1.x
- androidx.constraintlayout:constraintlayout:2.x
- androidx.fragment:fragment:1.6.2
```

## Customization

### Changing Colors
Edit `app/src/main/res/values/colors.xml` to modify:
- Primary brand color
- Theme colors
- Text and background colors

### Adding More Fonts
1. Add font to `res/values/strings.xml` array
2. Update `EditorFragment.java` to handle new font
3. Apply font styling in `StudioFragment.java`

### Adjusting Default Values
Edit the default config in `EditorFragment.java` and `StudioFragment.java`:
```java
private String selectedFont = "modern";
private int bgColor = Color.parseColor("#121212");
private int textColor = Color.parseColor("#ffffff");
```

## Troubleshooting

### Build Issues
- Ensure JAVA_HOME is set correctly
- Run `./gradlew clean` before rebuilding
- Check Android SDK is installed (API 36)

### Runtime Issues
- Clear app cache if settings don't save
- Restart the app if fragments don't load
- Check device rotation is locked for teleprompter mode

## Features to Add (Future)

- Export/import scripts
- Cloud sync
- Multiple preset scripts
- Recording countdown timer
- Mirror mode for camera
- Text alignment options
- Line highlighting
- Gesture controls

## License

This project is provided as-is for educational and personal use.

## Support

For issues or suggestions, please check the following:
1. Ensure all files are in correct locations
2. Verify Android SDK is properly installed
3. Check manifest permissions and configurations
4. Review logcat for detailed error messages

---

**Current Version**: 1.0
**Last Updated**: December 6, 2025
