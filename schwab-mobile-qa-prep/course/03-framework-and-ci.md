# Days 4–5: Framework habits + interview talking points

## Day 4 — harden the sample

In the Maven project you already have:

- `BaseTest` — driver lifecycle, screenshot on failure hook
- `HomePage` / `ViewsPage` — Page Object examples
- Explicit waits — no `Thread.sleep`

**Your practice tasks**

1. Add a new page object for one more ApiDemos screen you inspect in Appium Inspector.
2. Add one new `@Test` that uses only page-object methods (no raw `driver.findElement` in the test).
3. Force a failure once and confirm a PNG appears under `target/screenshots/`.
4. Say out loud: “Why accessibility id over XPath?”

## Day 5 — gestures + native frameworks + CI story

### Scroll / swipe (concept)

Appium uses W3C Actions (finger gestures). In interviews:

> “I use W3C pointer actions for swipe/scroll, or Android UiScrollable for finding off-screen elements by text. I avoid fixed pixel magic numbers when a scrollable locator exists.”

Try the sample `ScrollTest` if present; otherwise demonstrate a scroll in Inspector manually and describe it.

### Espresso vs XCUITest vs Appium (memorize)

| | Appium | Espresso | XCUITest |
|--|--------|----------|----------|
| Scope | Android + iOS (and more) | Android | iOS |
| Process | Out-of-process | In-app | Out-of-process (via WDA) |
| Language for tests | Java, etc. | Java/Kotlin | Swift/Obj-C |
| Speed / sync | Slower; needs good waits | Fast; UI-thread sync | Medium; explicit waits common |
| Best for | Cross-platform E2E teams | Deep Android white-box | Deep iOS native |

### CI/CD talking point (even before you wire Jenkins)

> “On every PR I’d run a small smoke pack on an Android emulator job: start emulator, start Appium, `mvn test`, publish screenshots and surefire reports. Nightly I’d expand devices via a cloud farm. Failures must attach screenshot + Appium log so triage doesn’t start with ‘works on my machine.’”

Lean DevOps angle: short feedback loops, fix or quarantine flakes quickly, don’t let red builds become noise.

### Finance / Schwab angle (Round 3)

> “I’d be careful with test accounts, PII, and any flow that moves money. Prefer synthetic data, mask logs, and mark high-risk journeys (login, transfers, trading) for real-device + heightened regression before release.”

## Flashcards — speak answers without notes

1. Appium architecture  
2. Appium 2 drivers + `appium:` capabilities  
3. Locator preference order  
4. Explicit vs implicit waits  
5. noReset vs fullReset  
6. Emulator vs real device  
7. Framework layers  
8. Flaky test triage steps  
9. Your honest Appium experience + lab  
10. Why leave + why Schwab (reframed)

## After Day 5

Say on the Cursor voice call: **“Start Round 2.”**
