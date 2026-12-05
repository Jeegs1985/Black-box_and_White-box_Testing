package com.prep.mobile.tests;

import com.prep.mobile.base.BaseTest;
import com.prep.mobile.pages.HomePage;
import com.prep.mobile.pages.ViewsPage;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class ScrollToElementTest extends BaseTest {

    @Test(description = "Scroll within Views list to WebView using UiScrollable")
    public void scrollToWebView() {
        HomePage home = new HomePage(driver);
        ViewsPage views = home.openViews();
        Assert.assertTrue(views.isLoaded());

        views.scrollToTextAndOpen("WebView");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        WebElement headerOrWeb = wait.until(ExpectedConditions.presenceOfElementLocated(
                AppiumBy.androidUIAutomator(
                        "new UiSelector().textContains(\"WebView\")")));
        Assert.assertTrue(headerOrWeb.isDisplayed(), "WebView screen should be visible after scroll+tap");
    }
}
