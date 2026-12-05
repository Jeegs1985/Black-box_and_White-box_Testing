# Round 1 — Appium Java basics + launch an app

**Goal:** Understand Appium’s client–server model in Java terms you already know from Selenium, then run one test that **starts a session and launches** the practice app.

**Time:** ~2–3 hours the first time (mostly installs). ~30 minutes if Android Studio + Appium are already working.

**Code:** [`../../appium-java-android/`](../../appium-java-android/) — start with `LaunchAppTest`.

---

## Lesson 1.1 — What is Appium?

Appium is an **open-source test automation framework** for:

- **Native** mobile apps (Android / iOS)
- **Hybrid** apps (native shell + WebView)
- **Mobile web** in a device browser

You write tests in a language you choose (here: **Java**). Appium drives the real UI the way a user would — taps, typing, swipes — **without recompiling** the app under test.

If you know **Selenium WebDriver**, you already know the mental model: your code talks WebDriver protocol to a server; the server talks to a browser. Appium does the same for **phones and emulators**.

### What Appium is not

- Not a unit-test framework (that’s JUnit/TestNG themselves)
- Not Espresso or XCUITest — those are **native** drivers; Appium **uses** UiAutomator2 / XCUITest under the hood
- Not a device farm (BrowserStack/Sauce are separate; Appium can talk to them)

---

## Lesson 1.2 — Why Java for this role (and for you)

Schwab’s JD asks for **Appium with Java**. That matches your stack:

| You already use | Same idea in this lab |
|-----------------|------------------------|
| Selenium Java client | Appium Java client (`io.appium:java-client`) |
| WebDriver + browser driver | `AndroidDriver` + UiAutomator2 |
| TestNG / Cucumber runners | TestNG in this lab (Cucumber can wrap later) |
| Page Object Model | Screen / page objects for mobile |

**Why teams pick Java for Appium**

1. Strong typing and IDE support for large frameworks  
2. Same language as many backend/Android test helpers  
3. Mature Appium Java client + Maven/Gradle ecosystems  
4. Easy to share utilities with existing Selenium Java suites  

You do **not** need to rewrite your career in Kotlin/Swift to contribute Appium E2E in Java. Native Espresso/XCUITest knowledge is a **plus** for partnering with mobile devs — Round 3 covers that comparison.

---

## Lesson 1.3 — Client–server architecture

```text
┌─────────────────────┐     HTTP / W3C WebDriver      ┌──────────────────┐
│  Your Java test     │  ───────────────────────────► │  Appium Server   │
│  (java-client)      │  ◄─────────────────────────── │  (Node.js)       │
│  AndroidDriver      │           JSON responses      └────────┬─────────┘
└─────────────────────┘                                        │
                                                               │ routes to
                                                               ▼
                                                      ┌──────────────────┐
                                                      │ Platform driver  │
                                                      │ UiAutomator2     │
                                                      │ (Android)        │
                                                      └────────┬─────────┘
                                                               │
                                                               ▼
                                                      ┌──────────────────┐
                                                      │ Emulator / phone │
                                                      │ + your APK       │
                                                      └──────────────────┘
```

### Pieces to name in an interview

1. **Client** — your test process. Classes like `AndroidDriver`, `UiAutomator2Options`, `AppiumBy`.  
2. **Appium Server** — process you start with `appium` (default `http://127.0.0.1:4723`).  
3. **Driver** — Appium 2 installs these separately (`appium driver install uiautomator2`).  
4. **Device** — emulator UDID (e.g. `emulator-5554`) or a real phone with USB debugging.

### Appium 2 detail (say this once, correctly)

- Drivers are **plugins**, not baked into the server forever.  
- Non-standard capabilities use the **`appium:`** prefix (or typed Options classes in Java).  
- Base path is `/` — **not** `/wd/hub` unless you configure an old-style base path.

### Map from Selenium

| Selenium | Appium |
|----------|--------|
| `ChromeDriver` / `RemoteWebDriver` | `AndroidDriver` / `IOSDriver` |
| Browser options | `UiAutomator2Options` / `XCUITestOptions` |
| `By.id` | `AppiumBy.id` / `AppiumBy.accessibilityId` |
| Selenium Grid node | Device farm or multiple Appium sessions |

---

## Lesson 1.4 — Hands-on: launch the app (first green test)

### Prerequisites checklist

Follow [`../../01-windows-setup.md`](../../01-windows-setup.md) until:

- [ ] `adb devices` shows `emulator-5554   device` (or your UDID)
- [ ] `appium` is running in a terminal
- [ ] `apps/ApiDemos-debug.apk` exists under the Maven project (see `apps/README.md`)

### What “launch” means in Appium

Creating an `AndroidDriver` with `setApp(...)` **installs/starts** the APK and opens a session. That **is** launching the app. Round 1’s test proves the session is alive and the home UI is reachable.

### Steps

1. **Terminal A** — start the Android emulator (Android Studio Device Manager → Play).  
2. **Terminal B** — `appium`  
3. **Terminal C**:

```powershell
cd path\to\schwab-mobile-qa-prep\course\appium-java-android
mvn -Dtest=LaunchAppTest test
```

### Expected result

- ApiDemos opens on the emulator  
- TestNG reports `LaunchAppTest.launchesApiDemosAndSeesHomeEntry` **PASS**  
- Maven exits successfully  

### Read these three files (in order)

1. `src/test/java/com/prep/mobile/base/BaseTest.java` — Options + driver create/quit  
2. `src/test/java/com/prep/mobile/tests/LaunchAppTest.java` — Round 1 exercise  
3. `pom.xml` — `java-client` + TestNG only (no separate `selenium-java`)

### If it fails

| Symptom | Likely fix |
|---------|------------|
| Connection refused | Start `appium`; check port 4723 |
| No devices | Boot emulator; re-run `adb devices` |
| Missing APK | Download into `apps/` per `apps/README.md` |
| Session hang | Wait for emulator home screen; cold boot AVD |

---

## Round 1 complete when

- [ ] You can explain Appium in **one** spoken minute (client → server → driver → device)  
- [ ] You can say why Java fits this Schwab JD **and** your background  
- [ ] `LaunchAppTest` is green on your machine  
- [ ] You know where `UiAutomator2Options.setApp` lives in `BaseTest`

**Round 1 leaves off here.** Do **not** jump into Page Objects or scroll tests until Round 2 — those are next (`ViewsNavigationTest` / POM).

**Next:** Round 2 — locators, explicit waits, and Page Object navigation (coming next in this folder tree).
