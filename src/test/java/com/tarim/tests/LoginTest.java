package com.tarim.tests;

import com.tarim.base.BaseTest;
import com.tarim.pages.HomePage;
import com.tarim.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {
    @Test
    public void verifyLoginPageCanBeOpened() {
        LoginPage loginPage = new HomePage(driver).openLogin();
        Assert.assertTrue(driver.getCurrentUrl().contains("/login"),
                "Login page should be opened.");
    }

    @Test
    public void verifyInvalidLoginShowsError() {
        LoginPage loginPage = new HomePage(driver).openLogin();
        loginPage.login("invalid.user@example.com", "WrongPassword123");
        Assert.assertTrue(loginPage.getLoginError().toLowerCase().contains("incorrect"),
                "An error should be displayed for invalid credentials.");
    }
}
