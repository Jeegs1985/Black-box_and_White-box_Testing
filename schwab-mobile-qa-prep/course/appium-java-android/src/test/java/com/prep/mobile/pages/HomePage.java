package com.prep.mobile.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HomePage {

    private final AndroidDriver driver;
    private final WebDriverWait wait;

    public HomePage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public ViewsPage openViews() {
        WebElement views = wait.until(
                ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("Views")));
        views.click();
        return new ViewsPage(driver);
    }

    public boolean isLoaded() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(AppiumBy.accessibilityId("Views")))
                .isDisplayed();
    }
}
