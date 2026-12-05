# Day 1–2: Windows setup (follow in order)

Do these on your **Windows** laptop. Copy commands into **PowerShell** or **Command Prompt** as noted.

---

## 0) Checklist of installers

Download/install in this order:

1. **JDK 17** (Temurin or Oracle JDK 17) — https://adoptium.net/
2. **Maven 3.9+** — https://maven.apache.org/download.cgi  
   Or install via Chocolatey: `choco install maven`
3. **Node.js LTS** — https://nodejs.org/
4. **Android Studio** — https://developer.android.com/studio
5. **Git** (if not already) — https://git-scm.com/
6. **Appium Inspector** (desktop) — https://github.com/appium/appium-inspector/releases

Optional later: IntelliJ IDEA Community (nice for Java) — https://www.jetbrains.com/idea/

---

## 1) Verify Java and Maven

Open **PowerShell**:

```powershell
java -version
javac -version
mvn -version
node -v
npm -v
```

You want Java 17 (or 11+), Maven 3.8+, Node 18+.

If `java` works but `mvn` does not: add Maven’s `bin` folder to your user **PATH**.

---

## 2) Install Android Studio and SDK

1. Run the Android Studio installer; choose **Standard** setup.
2. Finish the wizard (it downloads the Android SDK).
3. Open **Settings → Languages & Frameworks → Android SDK**.
4. Note **Android SDK Location**. On Windows it is usually:

   `C:\Users\<YourName>\AppData\Local\Android\Sdk`

5. In **SDK Platforms**, install at least one recent API (e.g. **API 34**).
6. In **SDK Tools**, ensure these are checked:
   - Android SDK Build-Tools  
   - Android SDK Platform-Tools  
   - Android Emulator  
   - (Optional) Intel x86 Emulator Accelerator / Android Emulator Hypervisor Driver  

Apply / OK and wait for downloads.

---

## 3) Set environment variables (Windows)

1. Press **Win**, search **Environment Variables**, open **Edit the system environment variables** → **Environment Variables**.
2. Under **User variables**, create:

| Variable | Value (example) |
|----------|-----------------|
| `JAVA_HOME` | `C:\Program Files\Eclipse Adoptium\jdk-17.x.x-hotspot` (your real JDK path) |
| `ANDROID_HOME` | `C:\Users\<YourName>\AppData\Local\Android\Sdk` |

3. Edit user **Path** and **add**:

- `%JAVA_HOME%\bin`
- `%ANDROID_HOME%\platform-tools`
- `%ANDROID_HOME%\emulator`
- Maven `bin` if not already there

4. **Close all terminals**, open a new PowerShell, then:

```powershell
echo $env:JAVA_HOME
echo $env:ANDROID_HOME
adb version
```

If `adb` is not found, the Path entry is wrong — fix and open a **new** terminal.

---

## 4) Create an Android Virtual Device (emulator)

1. In Android Studio: **Device Manager** (phone icon) → **Create Virtual Device**.
2. Pick a phone, e.g. **Pixel 6**.
3. Download a **system image** with **Google APIs**, x86_64, API 34 (or 33).
4. Finish → click **Play** to boot.
5. First boot can take several minutes. Wait until the home screen appears.
6. In PowerShell:

```powershell
adb devices
```

Expected:

```
List of devices attached
emulator-5554   device
```

If you see `unauthorized`, wait; if empty, emulator is still booting or `adb` Path is wrong.

**UDID tip:** `emulator-5554` is what you pass to Appium as `udid`.

### Hypervisor / slow emulator

- Enable virtualization in BIOS if Android Studio warns you.
- Install **Android Emulator Hypervisor Driver** from SDK Tools.
- Allocate enough RAM in AVD settings (2–4 GB).

---

## 5) Install Appium 2 + UiAutomator2 driver

In PowerShell (**Run as your user**, not required as Admin unless npm global fails):

```powershell
npm install -g appium
appium --version
appium driver install uiautomator2
appium driver list --installed
```

You should see `uiautomator2` listed.

### Doctor check

```powershell
appium driver doctor uiautomator2
```

Fix anything marked as fatal (usually `ANDROID_HOME`, `adb`, or Java). Warnings about optional tools are OK for Day 1.

### Start the server

```powershell
appium
```

Leave this window open. Default URL: `http://127.0.0.1:4723`  
(Appium 2 has **no** `/wd/hub` unless you add a base path.)

---

## 6) Download the practice APK (ApiDemos)

1. Open: https://github.com/appium/android-apidemos/releases  
2. Download `ApiDemos-debug.apk` (or the latest debug APK asset).  
3. Save it as:

```
schwab-mobile-qa-prep\course\appium-java-android\apps\ApiDemos-debug.apk
```

Or from PowerShell (from the Maven project folder), after creating `apps`:

```powershell
cd path\to\schwab-mobile-qa-prep\course\appium-java-android
New-Item -ItemType Directory -Force -Path apps | Out-Null
# Prefer downloading from the releases page in browser if Invoke-WebRequest redirects annoy you.
```

Confirm the file exists before Day 3 tests.

---

## 7) Appium Inspector smoke session

1. Start **emulator**.
2. Start **`appium`** in a terminal.
3. Open **Appium Inspector**.
4. Remote host: `127.0.0.1`, port `4723`, path `/`.
5. Capabilities (JSON):

```json
{
  "platformName": "Android",
  "appium:automationName": "UiAutomator2",
  "appium:udid": "emulator-5554",
  "appium:app": "C:\\FULL\\PATH\\TO\\apps\\ApiDemos-debug.apk"
}
```

Use **double backslashes** or forward slashes in the path.

6. Start Session. ApiDemos should open. Click **Views** — note the **accessibility id** is often `Views`.

If session fails: read the Appium terminal log (most errors are wrong path, emulator not ready, or missing driver).

---

## 8) Day 1–2 definition of done

- [ ] `java`, `mvn`, `node`, `adb` all work in a **new** PowerShell
- [ ] Emulator boots; `adb devices` shows `device`
- [ ] `appium` starts; `uiautomator2` installed
- [ ] Inspector opens ApiDemos
- [ ] APK saved under `apps/`

Then go to [`02-first-test.md`](02-first-test.md).

---

## iOS note (so nobody wastes a day)

You **cannot** install a full iOS Simulator on Windows. For interview prep:

- Learn XCUITest / WebDriverAgent concepts from the interview guides.
- Optional: create a free **BrowserStack** / **Sauce** trial and run one iOS Appium session in the cloud later.

Do **not** try “iOS emulator for Windows” third-party tools for this prep — unreliable and not what Schwab uses.
