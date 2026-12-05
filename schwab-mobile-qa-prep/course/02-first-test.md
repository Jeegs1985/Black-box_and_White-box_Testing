# Day 3: First Java Appium test

**Prefer the Round 1 lesson path:** [`rounds/round-1-appium-java-basics/`](rounds/round-1-appium-java-basics/) — run `LaunchAppTest` first, then come back here for the fuller navigation test.

## 1) Open the sample project

Path:

`schwab-mobile-qa-prep/course/appium-java-android`

```powershell
cd path\to\schwab-mobile-qa-prep\course\appium-java-android
dir apps\ApiDemos-debug.apk
```

If the APK is missing, finish Day 2 download step.

## 2) Configure device (optional)

Default assumes UDID `emulator-5554` and APK at `apps/ApiDemos-debug.apk`.

Override with system properties if needed:

```powershell
mvn test "-Dappium.udid=emulator-5554" "-Dappium.server=http://127.0.0.1:4723"
```

## 3) Start dependencies

**Terminal A — emulator** (or press Play in Android Studio Device Manager)

**Terminal B — Appium**

```powershell
appium
```

**Terminal C — tests**

```powershell
cd path\to\schwab-mobile-qa-prep\course\appium-java-android
mvn test
```

## 4) What the first test does

`ViewsNavigationTest` launches ApiDemos, taps **Views** by accessibility id, and asserts a known next screen element appears — using an **explicit wait**.

## 5) If it fails

| Symptom | Fix |
|---------|-----|
| `Connection refused` | Appium not running / wrong port |
| `Could not find device` | `adb devices` empty — start emulator |
| `Unable to find package` / app path | Wrong `app` path to APK |
| Session hang | Wait for emulator fully booted; cold boot AVD |
| Dependency errors | `mvn -U test` with network access |

Read the **Appium server** window — it usually names the real cause.

## 6) Day 3 done when

- [ ] `mvn test` shows green for the sample tests
- [ ] You can explain each line of `BaseTest` and the Options setup aloud in 60 seconds
