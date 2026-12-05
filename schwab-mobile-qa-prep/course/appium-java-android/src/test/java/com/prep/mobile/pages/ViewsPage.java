package com.prep.mobile.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ViewsPage {

    private final AndroidDriver driver;
    private final WebDriverWait wait;

    public ViewsPage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public boolean isLoaded() {
        // "Animation" is a stable child item on the Views list in ApiDemos
        WebElement animation = wait.until(
                ExpectedConditions.visibilityOfElementLocated(AppiumBy.accessibilityId("Animation")));
        return animation.isDisplayed();
    }

    public void openWebView() {
        // May require scrolling on smaller AVDs — see ScrollToElementTest
        WebElement webView = wait.until(
                ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("WebView")));
        webView.click();
    }

    public void scrollToTextAndOpen(String visibleText) {
        String selector = "new UiScrollable(new UiSelector().scrollable(true))"
                + ".scrollIntoView(new UiSelector().text(\"" + visibleText + "\"))";
        WebElement item = wait.until(
                ExpectedConditions.elementToBeClickable(AppiumBy.androidUIAutomator(selector)));
        item.click();
    }
}
