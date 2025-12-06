# 🎬 Studio Scroller - Quick Reference Card

## 📱 App Overview
**Studio Scroller** - A professional Android teleprompter app with text editor, customizable fonts/colors, and smooth auto-scrolling.

---

## 🚀 Getting Started (30 seconds)

```
1. Open Android Studio
2. Open: C:\Users\folio\AndroidStudioProjects\AutoScroll
3. Wait for Gradle sync
4. Connect device/emulator
5. Press Shift + F10
```

✅ App launches!

---

## 🎯 Main Screens

### 📝 EDITOR SCREEN
Where you:
- Type or paste your script
- Select font (Modern/Serif/Urdu)
- Choose background & text colors
- Click "Open Teleprompter"

### 📺 TELEPROMPTER SCREEN
Where you:
- View full-screen text
- Auto-scroll at custom speed
- Drag to manually scroll
- Adjust font size
- Play/Pause/Reset

---

## 🎨 Colors & Presets

| Preset | Background | Text | Use Case |
|--------|-----------|------|----------|
| ⚫ Black | #121212 | #fff | Default |
| ⚪ White | #fff | #111827 | Light theme |
| 🟢 Green | #00b140 | #fff | Green screen |
| 🔵 Blue | #1e3a8a | #fff | Blue screen |
| 🔴 Red | #7f1d1d | #fff | Red screen |

Custom colors available too!

---

## 🎛️ Controls & Sliders

### Speed (0-100%)
```
Low (🐢) ←────●────→ High (🐇)
```
- Default: 20%
- Slow for reading: 10-15%
- Normal: 15-25%
- Fast: 30-50%
- Very Fast: 75%+

### Font Size (20-120px)
```
Small (A) ←────●────→ Large (A)
```
- Tight: 20-24px
- Normal: 28-36px (default 32px)
- Large: 40-60px
- Extra Large: 80-120px

---

## 🎬 Teleprompter Controls

| Button | Icon | Function |
|--------|------|----------|
| Play/Pause | ⏸ | Toggle auto-scroll |
| Reset | ⟲ | Go to top |
| Back | ← | Return to editor |
| Drag | ↕ | Manual scroll |

---

## 💾 Data Saved

When you close the app, these are saved:
- ✅ Your script text
- ✅ Font choice
- ✅ Colors (bg & text)
- ✅ Speed setting
- ✅ Font size setting

On next launch → Everything restores!

---

## ⌨️ Keyboard Shortcuts

| Action | Method |
|--------|--------|
| Run app | Shift + F10 |
| Build | Ctrl + F9 |
| Rebuild | Ctrl + F11 |
| Logcat | Alt + 6 |
| Device select | Shift + Alt + D |
| Toggle play | Spacebar (in emulator) |

---

## 🔧 File Locations

```
AutoScroll/
├── app/src/main/java/com/local/autoscroll/
│   ├── MainActivity.java
│   ├── EditorFragment.java
│   └── StudioFragment.java
├── app/src/main/res/layout/
│   ├── activity_main.xml
│   ├── fragment_editor.xml
│   └── fragment_studio.xml
└── app/src/main/res/drawable/
    └── button_gradient.xml
```

---

## 🐛 Quick Fixes

**App won't run?**
→ File → Sync Project with Gradle Files

**Build error?**
→ Build → Clean Project → Rebuild Project

**App crashes?**
→ Check logcat (bottom panel) for error

**Settings lost?**
→ Settings → Apps → Studio Scroller → Clear Cache

**Blank screen?**
→ Wait 5 seconds, restart app

**Text won't scroll?**
→ Check speed slider isn't at 0%, click Play

---

## 📊 Performance Tips

- Keep text moderate (< 5000 words)
- Use consistent font
- Test speed before recording
- Adjust size for readability
- Keep brightness high

---

## 🎨 Customization

**Change colors:**
- Edit: `app/src/main/res/values/colors.xml`
- Rebuild app

**Add fonts:**
- Edit: `app/src/main/res/values/strings.xml`
- Update Java code
- Rebuild app

**Change default speed:**
- Edit: `EditorFragment.java` line ~28
- Change: `private int savedSpeed = 20;`
- Rebuild app

---

## 📱 Device Support

- ✅ Android 7.0+ (API 24)
- ✅ All modern phones
- ✅ All tablets
- ✅ All emulators
- ✅ Landscape or Portrait

---

## 🎓 Learn More

| Topic | File |
|-------|------|
| User Guide | QUICK_START.md |
| Tech Details | README.md |
| Problem Solving | TROUBLESHOOTING.md |
| Architecture | ARCHITECTURE.md |
| What's Built | IMPLEMENTATION_SUMMARY.md |

---

## 📞 Common Issues

### Issue: "Cannot find symbol"
**Solution:** File → Sync Project with Gradle Files

### Issue: App force closes
**Solution:** Rebuild project, check logcat

### Issue: Settings don't save
**Solution:** Close app, reopen it

### Issue: Scroll too fast/slow
**Solution:** Adjust speed slider, save, restart

### Issue: Text doesn't fit
**Solution:** Reduce font size or adjust screen

---

## ✨ Pro Tips

1. **Test before recording:** Always test speed and font size
2. **Use blank lines:** Press Enter 2x to create breaks
3. **Practice scrolling:** Get familiar with speed settings
4. **Prepare notes:** Write in sections for easy editing
5. **Backup text:** Copy to notes app before clearing
6. **Light environment:** Use in well-lit areas for visibility
7. **Portrait mode:** Better for video recording
8. **Test dragging:** Try manual scroll before going live

---

## 🎯 Workflow Example

```
1. Open app
2. Type: "My presentation text..."
3. Select font: "Modern"
4. Choose colors: Green preset
5. Click: "Open Teleprompter"
6. Set speed: 25%
7. Set size: 40px
8. Click: Play
9. Watch text scroll!
10. Click: Back to edit more
```

---

## 📋 Feature Checklist

- ✅ Text editor
- ✅ Auto-save
- ✅ Font selection
- ✅ Color themes
- ✅ Color pickers
- ✅ Speed control
- ✅ Size control
- ✅ Auto-scroll
- ✅ Manual scroll
- ✅ Play/Pause
- ✅ Reset
- ✅ Dark theme
- ✅ Touch controls

---

## 🎬 Ready to Use!

Your app is **production-ready**. Just:

1. ✅ Open in Android Studio
2. ✅ Press Run (Shift + F10)
3. ✅ Start using!

---

## 📱 Version Info

**App Name:** Studio Scroller  
**Package:** com.local.autoscroll  
**Version:** 1.0  
**Min SDK:** 24 (Android 7.0)  
**Target SDK:** 36 (Android 14)  
**Status:** ✅ Production Ready

---

## 🆘 Emergency Contact

If stuck, check in this order:
1. TROUBLESHOOTING.md
2. Android Studio logcat
3. Rebuild project
4. Clear cache
5. Restart Android Studio

---

**Happy Scrolling! 🎬✨**

Keep this card handy while developing!
