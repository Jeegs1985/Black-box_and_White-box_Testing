package com.prep.mobile.base;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.OutputType;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.io.IOException;
import java.net.URI;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;

/**
 * Shared driver lifecycle for the Appium Android lab.
 * Start the emulator and Appium server before running tests.
 */
public abstract class BaseTest {

    protected AndroidDriver driver;

    @BeforeMethod(alwaysRun = true)
    public void setUp() throws Exception {
        Path apk = Path.of("apps", "ApiDemos-debug.apk").toAbsolutePath();
        if (!Files.exists(apk)) {
            throw new IllegalStateException(
                    "Missing APK at " + apk + ". Download ApiDemos-debug.apk into apps/ "
                            + "(see apps/README.md and course/01-windows-setup.md).");
        }

        String server = System.getProperty("appium.server", "http://127.0.0.1:4723");
        String udid = System.getProperty("appium.udid", "emulator-5554");

        UiAutomator2Options options = new UiAutomator2Options()
                .setAutomationName("UiAutomator2")
                .setUdid(udid)
                .setApp(apk.toString())
                .setAutoGrantPermissions(true)
                .setNewCommandTimeout(Duration.ofSeconds(120));

        driver = new AndroidDriver(URI.create(server).toURL(), options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(0));
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) throws IOException {
        if (driver != null) {
            if (!result.isSuccess()) {
                saveScreenshot(result.getMethod().getMethodName());
            }
            driver.quit();
        }
    }

    private void saveScreenshot(String methodName) throws IOException {
        Path dir = Path.of("target", "screenshots");
        Files.createDirectories(dir);
        Path file = dir.resolve(methodName + "-" + System.currentTimeMillis() + ".png");
        Files.write(file, driver.getScreenshotAs(OutputType.BYTES));
        System.out.println("Saved failure screenshot: " + file.toAbsolutePath());
    }
}
