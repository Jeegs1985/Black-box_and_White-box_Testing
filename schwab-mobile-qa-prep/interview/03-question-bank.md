# Question bank (JD-mapped)

Questions an interviewer is likely to ask for this Schwab mobile QA Automation Engineer role, grouped by intent.

## From the JD responsibilities

| JD theme | Likely question |
|----------|-----------------|
| Appium + Java scripts | How do you structure Appium tests in Java? Show a mental model of a login test. |
| Suites constantly running / failure reporting | How do you detect and triage flaky vs real failures? |
| Cross-org + vendors on/offshore | How do you align environments and ownership with vendors? |
| End-to-end across apps | How do you approach E2E when multiple apps/systems are involved? |
| Future QA tooling | How do you evaluate a new tool (device farm, reporter, etc.)? |
| PO / Scrum Master liaison | How do you negotiate scope when the sprint is overloaded? |

## Required qualifications → probes

| Requirement | Probe |
|-------------|-------|
| Schwab systems (you lack this) | Have you worked on Schwab products? How would you ramp? |
| 1+ year mobile app development | Have you built mobile apps, or only tested? What’s your mobile OS knowledge? |
| 2+ years frameworks | Describe a framework you built or heavily maintained. |
| 2+ years automated scripts | Volume, ownership, maintenance burden? |
| Java coding | OOP, collections, exceptions, polymorphism in tests. |
| XCUI / Espresso / Kotlin / Swift preferred | Do you know native frameworks vs Appium? |
| JIRA / Zephyr | How do you link automation results to test cases/defects? |
| Distributed concurrent releases | Two releases same week — how do you prioritize? |
| iOS and/or Android understanding | Activity/Fragment, app lifecycle, permissions, installs. |

## Preferred

- CI/CD and Lean DevOps: pipeline stages for mobile tests.
- Financial/trading: test data, compliance-minded defects, “can’t break money movement.”

## Behavioral classics (you asked for these)

- Strengths / weaknesses (professional + personal)
- Why leave current job
- Why this role / why Schwab
- Tell me about yourself
- Conflict with developer
- Tight deadline / cutting scope
- Mistake / wrong decision
- Leadership without authority
- Feedback you received and what you changed

## Java deep-dives Schwab loops often use

Reported in public Schwab SDET experiences:

- Polymorphism in your automation project
- Interface vs abstract class
- Collections choice for test data
- Checked vs unchecked exceptions
- Framework design end-to-end (layers, config, parallel, reporting)

## Mobile technical shortlist (study these answers)

1. Appium architecture (client → server → driver → device)
2. UiAutomator2 vs XCUITest vs Espresso
3. Capabilities / Options (Appium 2 `appium:` prefix)
4. Locators: accessibility id > id > UiSelector / predicates > XPath
5. Waits and flakiness
6. Gestures (W3C Actions)
7. noReset vs fullReset
8. Emulator vs real device vs BrowserStack-class farms
9. Parallel sessions / device matrix
10. Screenshot + logs + video on failure
11. Hybrid / WebView context
12. Integrating Maven/TestNG (or Cucumber) into Jenkins/GitHub Actions
