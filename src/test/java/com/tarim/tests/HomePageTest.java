package com.tarim.tests;

import com.tarim.base.BaseTest;
import com.tarim.pages.HomePage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class HomePageTest extends BaseTest {
    @Test
    public void verifyHomePageIsDisplayed() {
        HomePage homePage = new HomePage(driver);
        Assert.assertTrue(homePage.isLogoDisplayed(),
                "Automation Exercise logo should be visible on the home page.");
        Assert.assertTrue(driver.getTitle().contains("Automation Exercise"),
                "Unexpected home page title.");
    }
}
