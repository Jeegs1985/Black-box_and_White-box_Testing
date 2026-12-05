package com.prep.mobile.tests;

import com.prep.mobile.base.BaseTest;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

/**
 * Round 1 hands-on: prove the Appium session starts and the app launches.
 * Creating AndroidDriver with setApp(...) installs/starts ApiDemos; this test
 * only asserts the home screen is interactive.
 */
public class LaunchAppTest extends BaseTest {

    @Test(description = "Round 1: launch ApiDemos via Appium and see a home entry")
    public void launchesApiDemosAndSeesHomeEntry() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        WebElement views = wait.until(
                ExpectedConditions.visibilityOfElementLocated(AppiumBy.accessibilityId("Views")));

        Assert.assertTrue(views.isDisplayed(),
                "ApiDemos home should show the Views entry after launch");
        Assert.assertNotNull(driver.getSessionId(), "Appium session should be active");
    }
}
