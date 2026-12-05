package com.prep.mobile.tests;

import com.prep.mobile.base.BaseTest;
import com.prep.mobile.pages.HomePage;
import com.prep.mobile.pages.ViewsPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ViewsNavigationTest extends BaseTest {

    @Test(description = "Open Views from ApiDemos home using accessibility id + POM")
    public void openViewsScreen() {
        HomePage home = new HomePage(driver);
        Assert.assertTrue(home.isLoaded(), "Home screen should show Views entry");

        ViewsPage views = home.openViews();
        Assert.assertTrue(views.isLoaded(), "Views screen should show Animation entry");
    }
}
