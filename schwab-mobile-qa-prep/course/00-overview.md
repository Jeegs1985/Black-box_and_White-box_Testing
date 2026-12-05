# Mini-course overview — Appium + Java on Windows (5 days)

Goal: enough **real hands-on** that you can honestly say you’ve built and run Appium Java tests on Android, and explain framework choices in interview Round 2.

## Course rounds (preferred path)

Start here for a clear module sequence:

→ **[`rounds/README.md`](rounds/README.md)**  
→ **Round 1:** [`rounds/round-1-appium-java-basics/`](rounds/round-1-appium-java-basics/) — what Appium is, why Java, architecture, `LaunchAppTest`

Day-by-day install notes below still apply; Round 1 points at them when you need Windows setup detail.

## Reality check (your laptop)

| Platform | On your Windows PC |
|----------|--------------------|
| **Android** | Yes — Android Studio emulator (this course) |
| **iOS Simulator** | **No** — requires macOS + Xcode |
| **iOS knowledge for interview** | Study XCUITest concepts from docs; optional later: BrowserStack free trial for a real iOS device |

Interviewers accept “I’ve automated Android locally with Appium; iOS via XCUITest concepts / cloud” if you’re clear and competent on Android + theory.

## Daily plan (~2–3 hours/day)

| Day | Outcome |
|-----|---------|
| **1** | JDK, Maven, Node, Android Studio, env vars, emulator boots, `adb devices` shows device |
| **2** | Appium 2 + UiAutomator2, Appium Doctor green-ish, Inspector session on ApiDemos |
| **3** | Clone/run this Maven project; first Java test passes (Views → … flow) |
| **4** | Add Page Object, explicit waits, screenshot on failure; second test (preference / accessibility) |
| **5** | Gestures (scroll), read Espresso/XCUITest comparison, write 10 flashcard answers aloud; optional Jenkins/GitHub Actions talking points |

## What “done” looks like for the interview

You can demo or describe:

1. Emulator + Appium server running.
2. A Java TestNG test using `AndroidDriver` + `UiAutomator2Options`.
3. POM with `AppiumBy.accessibilityId`.
4. Explicit wait (no sleep).
5. Failure artifact (screenshot).
6. One-minute story: “Here’s how I’d put this in CI.”

## Folder for code

Hands-on project: [`appium-java-android/`](appium-java-android/)

Start setup: [`01-windows-setup.md`](01-windows-setup.md)
