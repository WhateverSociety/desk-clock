# Desk Clock — Getting Your APK

## What's in this project
- **Flip clock** with amber / white / green / teal themes
- **Study timer** — 5 / 10 / 25 / 50 min presets + custom, progress ring, vibration on done
- **Settings** — 24h/12h, show/hide seconds, theme, auto-dim schedule, pixel drift
- **Always-on optimised** — pure black OLED background, pixel drift every 3 min, auto-dim 10 pm–7 am
- **Landscape locked**, immersive fullscreen, keeps screen on natively

---

## Get the APK in 4 steps (free, no Android Studio needed)

### Step 1 — Create a GitHub account
Go to https://github.com and sign up (it's free).

### Step 2 — Create a new repository and upload this project

**Option A — GitHub Desktop (easiest)**
1. Download GitHub Desktop from https://desktop.github.com
2. File → New Repository → name it `desk-clock`, make it Public
3. Copy the entire `DeskClock/` folder contents into the repo folder
4. Click "Commit to main" → "Push to origin"

**Option B — Web upload**
1. On GitHub, click **+** → New repository → name `desk-clock`, Public, click Create
2. Click **uploading an existing file**
3. Drag and drop the entire `DeskClock/` folder (all files and subfolders)
4. Click **Commit changes**

### Step 3 — Watch it build
1. In your new repository, click the **Actions** tab
2. You'll see "Build APK" running — it takes about 3–5 minutes
3. When the circle turns green with a tick, it's done

### Step 4 — Download your APK
1. Click the completed workflow run
2. Scroll to the bottom — **Artifacts** section
3. Click **DeskClock-debug** to download a zip
4. Unzip it — inside is `app-debug.apk`

---

## Install on your phone
1. Transfer `app-debug.apk` to your Android phone (email, Google Drive, USB, whatever)
2. On the phone: **Settings → Security → Install unknown apps** → allow your file manager
3. Open the APK file and tap Install
4. Launch **Desk Clock** from your home screen

## Make it always-on
- Android **Settings → Display → Screen timeout** → set to max (or "Never" on some devices)
- Or: **Settings → Developer options → Stay awake** (keeps screen on while charging)
- Plug the phone in — the app holds a Wake Lock, but charging removes heat risk

## Rebuilding after changes
If you edit any files and push to GitHub again, the Actions workflow re-runs automatically
and produces a fresh APK as a new artifact.

---

## Project structure (for reference)
```
DeskClock/
├── app/src/main/
│   ├── assets/app/index.html     ← the entire UI (clock + timer + settings)
│   ├── java/.../MainActivity.kt  ← thin native shell (fullscreen, keep-on)
│   ├── res/                      ← icons, layout, themes
│   └── AndroidManifest.xml
├── .github/workflows/build.yml   ← the CI that builds the APK
└── BUILD.md                      ← this file
```
