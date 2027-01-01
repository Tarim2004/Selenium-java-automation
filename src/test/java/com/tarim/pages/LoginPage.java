package com.tarim.pages;

import com.tarim.utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
    private final WebDriver driver;
    private final By loginEmail = By.cssSelector("input[data-qa='login-email']");
    private final By loginPassword = By.cssSelector("input[data-qa='login-password']");
    private final By loginButton = By.cssSelector("button[data-qa='login-button']");
    private final By loginError = By.cssSelector("form[action='/login'] p");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public LoginPage login(String email, String password) {
        WaitUtils.visible(driver, loginEmail).clear();
        driver.findElement(loginEmail).sendKeys(email);
        driver.findElement(loginPassword).clear();
        driver.findElement(loginPassword).sendKeys(password);
        WaitUtils.clickable(driver, loginButton).click();
        return this;
    }

    public String getLoginError() {
        return WaitUtils.visible(driver, loginError).getText();
    }
}
