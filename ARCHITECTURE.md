# App Architecture & Design Overview

## 🏗️ Application Architecture

```
┌─────────────────────────────────────────────────────────────┐
│                    MainActivity                              │
│  (Hosts Fragments, Manages Navigation, SharedPreferences)   │
└──────────────────────┬──────────────────────────────────────┘
                       │
           ┌───────────┴───────────┐
           │                       │
    ┌──────▼──────┐        ┌──────▼──────┐
    │   Editor    │        │   Studio    │
    │  Fragment   │        │  Fragment   │
    │             │        │             │
    │ • Text Edit │        │ • Display   │
    │ • Settings  │        │ • Controls  │
    │ • Colors    │        │ • Scroll    │
    └─────────────┘        └─────────────┘
```

## 📱 Screen Flow

```
┌──────────────────────┐
│   App Launch         │
│  MainActivity        │
└──────────┬───────────┘
           │
    ┌──────▼──────────────────────────────┐
    │   EDITOR FRAGMENT (Setup Screen)    │
    │                                     │
    │  • Text Input Area                  │
    │  • Font Selection                   │
    │  • Color Presets                    │
    │  • Custom Color Pickers             │
    │  • "Open Teleprompter" Button       │
    │                                     │
    │  [Saves all data automatically]     │
    └──────────┬──────────────────────────┘
               │
        [User clicks Button]
               │
    ┌──────────▼──────────────────────────────────┐
    │  STUDIO FRAGMENT (Teleprompter Screen)      │
    │                                             │
    │  ┌─────────────────────────────────────┐   │
    │  │    RECORDING STAGE                  │   │
    │  │  [Your text scrolls here]           │   │
    │  │  [Customize colors applied]         │   │
    │  │  [Font size applied]                │   │
    │  └─────────────────────────────────────┘   │
    │                                             │
    │  ┌─────────────────────────────────────┐   │
    │  │        CONTROLS PANEL               │   │
    │  │  Speed: [==|=====]  20%             │   │
    │  │  Size:  [==|=====]  32px            │   │
    │  │  [Back] [Reset] [Play] [Pause]     │   │
    │  └─────────────────────────────────────┘   │
    └──────────┬──────────────────────────────────┘
               │
        [User clicks Back]
               │
               └──────▶ EDITOR FRAGMENT
```

## 🎨 UI Layout Details

### Editor Fragment Layout
```
┌────────────────────────────────────┐
│  Studio Scroller         Ready     │
├────────────────────────────────────┤
│                                    │
│  ┌──────────────────────────────┐ │
│  │                              │ │
│  │   Text Input Area            │ │
│  │   (Paste your script here)   │ │
│  │                              │ │
│  │                        [Clear]│
│  └──────────────────────────────┘ │
│                                    │
│  ┌──────────────────────────────┐ │
│  │ Font Style                   │ │
│  │ [Dropdown ▼]                 │ │
│  └──────────────────────────────┘ │
│                                    │
│  ┌──────────────────────────────┐ │
│  │ Theme Colors                 │ │
│  │ [●][●][●][●][●]    Presets  │ │
│  │                              │ │
│  │ [●] Background  [●] Text    │ │
│  └──────────────────────────────┘ │
│                                    │
│  [Clear]    [Open Teleprompter]   │
└────────────────────────────────────┘
```

### Studio Fragment Layout
```
┌────────────────────────────────────┐
│                                    │
│      RECORDING STAGE               │
│                                    │
│   Your Text Here                   │
│   Auto-scrolling                   │
│   or                               │
│   Drag to Scroll                   │
│                                    │
│                                    │
├────────────────────────────────────┤
│  Speed:  [🐢════●═════🐇]  20%   │
│                                    │
│  Size:   [A════●═════A]   32px   │
│                                    │
│  [Back] [⟲] [⏸ Pause]          │
└────────────────────────────────────┘
```

## 💾 Data Flow & Storage

```
┌──────────────────┐
│  User Input      │
│  • Text          │
│  • Font          │
│  • Colors        │
│  • Speed/Size    │
└────────┬─────────┘
         │
         ▼
┌──────────────────────────────┐
│  EditorFragment / Studio     │
│  Process & Validate Data     │
└────────┬─────────────────────┘
         │
         ▼
┌──────────────────────────────┐
│  SharedPreferences           │
│  (Persistent Storage)        │
│                              │
│  Keys:                       │
│  • text_content              │
│  • font                      │
│  • bg_color                  │
│  • text_color                │
│  • speed                     │
│  • font_size                 │
└────────┬─────────────────────┘
         │
         ▼ (on app restart)
┌──────────────────────────────┐
│  Load Saved Data             │
│  Restore Settings            │
│  Resume Work                 │
└──────────────────────────────┘
```

## 🔄 Fragment Transaction Flow

```
MainActivity
    │
    ├─► beginTransaction()
    │       │
    │       ├─► add() → EditorFragment (initial)
    │       │
    │       └─► replace() → StudioFragment (on "Open Teleprompter")
    │               │
    │               ├─► addToBackStack() (enables back navigation)
    │               │
    │               └─► commit()
    │
    └─► popBackStack() (when back button pressed)
```

## 🎛️ Control Settings

### Speed Slider
```
Min: 0%      Default: 20%      Max: 100%
     │            │               │
     ├────────────┼───────────────┤
     Slow         Normal           Fast
     (Pause)                       (Very Fast)
```

### Font Size Slider
```
Min: 20px    Default: 32px     Max: 120px
     │            │               │
     ├────────────┼───────────────┤
    Small         Normal           Very Large
```

## 🎨 Color System

### Preset Colors
```
Black (Default)        White              Green Screen
bg: #121212           bg: #ffffff        bg: #00b140
fg: #ffffff           fg: #111827        fg: #ffffff

Blue                  Red
bg: #1e3a8a          bg: #7f1d1d
fg: #ffffff          fg: #ffffff
```

### Theme Colors
```
Primary (Pink):       #db2777 (buttons, accents)
Secondary:            #9c1763 (dark variant)
Background (Black):   #000000
Surface (Dark Gray):  #1a1a1a
Text (Light):         #ffffff, #cccccc
```

## 📊 State Management

```
┌──────────────────────────────────────┐
│        Application State             │
├──────────────────────────────────────┤
│                                      │
│  Fragment State:                     │
│  • currentFragment (Editor/Studio)   │
│  • textContent (currently editing)   │
│  • isPlaying (scroll status)         │
│  • currentScrollY (position)         │
│                                      │
│  Configuration State:                │
│  • selectedFont                      │
│  • bgColor / textColor               │
│  • speed / fontSize                  │
│                                      │
│  Persistence:                        │
│  • All saved to SharedPreferences    │
│  • Survives app restart              │
│  • Cleared on user action            │
└──────────────────────────────────────┘
```

## 🔌 Touch & Gesture Handling

```
User Input
    │
    ├─► Touch Down (MotionEvent)
    │   └─► Pause auto-scroll if playing
    │   └─► Record initial position
    │
    ├─► Touch Move (Drag)
    │   └─► Calculate distance
    │   └─► Update scroll position
    │
    └─► Touch Up
        └─► Release scroll lock
        └─► Prepare for auto-scroll if Play pressed
```

## 📦 Dependencies & Libraries

```
AndroidX
  ├─ androidx.appcompat
  ├─ androidx.activity
  ├─ androidx.constraintlayout
  ├─ androidx.fragment
  │
Material Design 3
  └─ com.google.android.material
```

## 🚀 Performance Optimization

```
┌─────────────────────────────────┐
│  Scroll Animation               │
├─────────────────────────────────┤
│ Uses: ValueAnimator             │
│ Frame Rate: 60 FPS              │
│ Update: requestAnimationFrame    │
│ Transform: translateY (GPU accel)│
│ Result: Smooth scrolling        │
└─────────────────────────────────┘
```

## 🔐 Data Security

```
SharedPreferences
├─ File: shared_prefs/studio_scroller.xml
├─ Location: /data/data/com.local.autoscroll/
├─ Readable by: This app only
├─ Backup: Enabled (can export settings)
└─ Encryption: Standard Android
```

## 📱 Screen Orientation

```
Portrait Mode (Fixed)
└─ Lock prevents rotation during teleprompter
└─ Better for video recording
└─ Easier thumb navigation
```

---

This architecture provides:
✓ Clean separation of concerns  
✓ Easy navigation between screens  
✓ Persistent data storage  
✓ Smooth animations  
✓ Touch-responsive UI  
✓ Lightweight (no heavy dependencies)  
✓ Production-ready code
