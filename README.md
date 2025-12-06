# AutoScroll - Professional Teleprompter App

A modern, feature-rich teleprompter application for Android, designed specifically for content creators and TikTok recording. Built with Java and Material Design 3.

![Platform](https://img.shields.io/badge/Platform-Android-green.svg)
![Language](https://img.shields.io/badge/Language-Java-orange.svg)
![Min SDK](https://img.shields.io/badge/Min%20SDK-24-blue.svg)
![Target SDK](https://img.shields.io/badge/Target%20SDK-36-blue.svg)

## ✨ Features

### 📝 Text Editor
- **Rich Text Input**: Write and edit your teleprompter scripts
- **Auto-Save**: Your text is automatically saved as you type
- **Font Selection**: Choose from multiple font styles including Urdu support
- **10 Color Presets**: Quick access to popular color combinations
  - Black, White, Green, Blue, Red
  - Purple, Orange, Teal, Pink, Yellow
- **Custom Color Picker**: Fine-tune background and text colors
- **Persistent Settings**: All preferences saved locally

### 🎬 Teleprompter Studio
- **Smooth Scrolling**: Linear scroll speed for professional recording
- **TikTok-Optimized Layout**: 
  - 100dp top margin for clean recording space
  - Smart side margins (24dp left, 60dp right)
  - Auto-stops when text ends
- **Live Controls**:
  - Speed adjustment (+/- buttons)
  - Font size control (+/- buttons)
  - Play/Pause toggle
  - Reset to start
- **Customizable Display**: 
  - Background and text colors
  - Font family selection
  - Left-aligned text
  - Adjustable line spacing

### 💾 Saved Texts Management
- **Database Storage**: SQLite-based text library
- **Quick Access**: Save unlimited scripts
- **Mark as Done**: Track used/unused texts with checkbox
- **Visual Status**: Strikethrough for completed texts
- **One-Click Load**: Tap any saved text to edit
- **Easy Delete**: Remove texts with confirmation dialog
- **Timestamps**: See when each text was saved

### 🎨 Professional Design
- **Dark Theme**: Easy on the eyes (#0d0d0d, #1a1a1a backgrounds)
- **Pink Accent**: Modern #db2777 highlight color
- **Navigation Drawer**: 
  - Gradient header
  - Quick access to all sections
  - Consistent across all screens
- **Material Design 3**: Modern Android UI standards
- **Responsive Layouts**: Optimized for all screen sizes

## 📱 Screenshots

### Editor Screen
- Clean text input interface
- Color presets in 2 rows
- Font selection dropdown
- Menu button for navigation

### Teleprompter Screen
- Full-screen scrolling text
- Bottom controls panel
- Speed and font size adjustments
- Play/Pause/Reset buttons

### Saved Texts Screen
- RecyclerView list of all saved texts
- Checkbox for marking done/undone
- Quick add button in header
- Delete button per item

## 🚀 Getting Started

### Prerequisites
- Android Studio (latest version recommended)
- Android SDK 24 or higher
- Java 11 or higher

### Installation

1. **Clone the repository**
   ```bash
   git clone https://github.com/yasirraheel/autoscroll.git
   cd autoscroll
   ```

2. **Open in Android Studio**
   - Launch Android Studio
   - Select "Open an existing project"
   - Navigate to the cloned directory
   - Wait for Gradle sync to complete

3. **Build and Run**
   - Connect your Android device or start an emulator
   - Click the "Run" button or press Shift+F10
   - Select your target device

### APK Installation
1. Build the APK: `./gradlew assembleDebug`
2. Find APK in: `app/build/outputs/apk/debug/`
3. Transfer to your Android device
4. Install and grant necessary permissions

## 🛠️ Technical Details

### Architecture
- **Pattern**: Fragment-based architecture
- **Navigation**: DrawerLayout with NavigationView
- **Storage**: 
  - SharedPreferences for settings
  - SQLite database for saved texts
- **UI Framework**: AndroidX + Material Design Components

### Key Components

#### MainActivity
- Hosts EditorFragment and StudioFragment
- Manages navigation drawer
- Handles fragment transactions
- Intent processing for saved texts

#### EditorFragment
- Text input and editing
- Color preset management
- Font selection
- Settings persistence
- Opens teleprompter

#### StudioFragment
- Teleprompter display logic
- ValueAnimator for smooth scrolling
- LinearInterpolator for constant speed
- Auto-stop at end of text
- Real-time control adjustments

#### SavedTextsActivity
- RecyclerView with custom adapter
- TextDatabaseHelper for CRUD operations
- Add/Edit/Delete functionality
- Done/Undone status tracking
- Navigation drawer integration

#### Database Schema
```sql
CREATE TABLE texts (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    title TEXT NOT NULL,
    content TEXT NOT NULL,
    timestamp INTEGER NOT NULL,
    is_done INTEGER DEFAULT 0
);
```

### Dependencies
```gradle
implementation 'androidx.appcompat:appcompat:1.7.0'
implementation 'com.google.android.material:material:1.12.0'
implementation 'androidx.activity:activity:1.9.3'
implementation 'androidx.constraintlayout:constraintlayout:2.2.0'
implementation 'androidx.fragment:fragment:1.8.5'
implementation 'androidx.recyclerview:recyclerview:1.3.2'
implementation 'androidx.drawerlayout:drawerlayout:1.2.0'
```

## 📖 Usage Guide

### Creating a Script
1. Open the app (lands on Editor screen)
2. Type or paste your text
3. Select a font from the dropdown
4. Choose a color preset or use custom colors
5. Text auto-saves as you type

### Using the Teleprompter
1. Click "Open Teleprompter" button
2. Adjust speed with +/- buttons (default: 20)
3. Adjust font size with +/- buttons (default: 32sp)
4. Press Play button to start scrolling
5. Press Pause to stop, Reset to restart
6. Back button returns to editor

### Saving Texts
1. Open navigation drawer (☰ button)
2. Select "Saved Texts"
3. Click + button in top right
4. Enter title and content
5. Click Save

### Loading Saved Texts
1. Go to Saved Texts screen
2. Tap any text item
3. Automatically loads into editor
4. Make changes if needed
5. Open teleprompter when ready

### Marking Texts as Done
1. In Saved Texts screen
2. Check the checkbox next to any text
3. Text shows strikethrough when marked done
4. Uncheck to mark as undone

## 🎯 Use Cases

### Content Creators
- Record professional videos with scrolling text
- Perfect for YouTube, TikTok, Instagram Reels
- Hands-free script reading
- Customizable for your brand colors

### Presenters
- Save multiple presentations
- Quick access to different speeches
- Professional appearance during recordings
- Easy script management

### Language Support
- Built-in Urdu font support
- Works with all Unicode languages
- RTL and LTR text support
- Left-aligned text for readability

## 🔧 Configuration

### Customizing Colors
Edit `EditorFragment.java` to add more presets:
```java
presetCustom.setOnClickListener(v -> 
    applyPreset(Color.parseColor("#YOURCOLOR"), 
                Color.parseColor("#TEXTCOLOR")));
```

### Adjusting Scroll Speed
Modify `StudioFragment.java`:
```java
private int currentSpeed = 20; // Change default speed
```

### Custom Fonts
1. Add `.ttf` file to `app/src/main/assets/font/`
2. Update `res/values/strings.xml` arrays
3. Load in `StudioFragment.java`

## 🐛 Troubleshooting

### Text Not Loading from Saved Texts
- Ensure MainActivity is handling `load_text` intent extra
- Check EditorFragment arguments processing
- Verify TextDatabaseHelper is initialized

### Scroll Not Stopping
- Confirm AnimatorListenerAdapter is attached
- Check maxScroll calculation in startScrolling()
- Verify scrollArea height is correct

### Colors Not Applying
- Check SharedPreferences are being saved
- Verify prefs.getInt() default values
- Ensure updateColorButtons() is called

### Font Not Displaying
- Confirm font file is in `assets/font/` directory
- Check Typeface.createFromAsset() path
- Verify font name in strings array

## 📄 License

This project is licensed under the MIT License - see the LICENSE file for details.

## 👨‍💻 Author

**Yasir Raheel**
- GitHub: [@yasirraheel](https://github.com/yasirraheel)

## 🤝 Contributing

Contributions, issues, and feature requests are welcome!

1. Fork the project
2. Create your feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

## 📝 Changelog

### Version 1.0.0 (Current)
- ✅ Complete editor with text input and auto-save
- ✅ 10 color presets + custom color picker
- ✅ Teleprompter with smooth linear scrolling
- ✅ Auto-stop when text reaches end
- ✅ Speed and font size controls
- ✅ Saved texts with SQLite database
- ✅ Mark texts as done/undone
- ✅ Navigation drawer across all screens
- ✅ Dark theme with pink accents
- ✅ Urdu font support
- ✅ TikTok-optimized margins
- ✅ Left-aligned text display

## 🔮 Roadmap

### Planned Features
- [ ] Voice control for hands-free operation
- [ ] Mirror mode for reflection reading
- [ ] Export scripts to text files
- [ ] Import scripts from external sources
- [ ] Multiple language UI translations
- [ ] Widget for quick access
- [ ] Cloud sync for scripts
- [ ] Gesture controls for speed adjustment
- [ ] Recording integration
- [ ] Script templates library

## 📞 Support

Having issues? Please [open an issue](https://github.com/yasirraheel/autoscroll/issues) on GitHub.

## ⭐ Show Your Support

Give a ⭐️ if this project helped you!

---

**Made with ❤️ for content creators worldwide**
