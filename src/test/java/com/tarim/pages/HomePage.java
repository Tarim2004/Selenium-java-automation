package com.tarim.pages;

import com.tarim.utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {
    private final WebDriver driver;
    private final By logo = By.cssSelector("a[href='/'] img");
    private final By productsLink = By.cssSelector("a[href='/products']");
    private final By signupLoginLink = By.cssSelector("a[href='/login']");
    private final By cartLink = By.cssSelector("a[href='/view_cart']");

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    public boolean isLogoDisplayed() {
        return WaitUtils.visible(driver, logo).isDisplayed();
    }

    public ProductsPage openProducts() {
        WaitUtils.clickable(driver, productsLink).click();
        return new ProductsPage(driver);
    }

    public LoginPage openLogin() {
        WaitUtils.clickable(driver, signupLoginLink).click();
        return new LoginPage(driver);
    }

    public CartPage openCart() {
        WaitUtils.clickable(driver, cartLink).click();
        return new CartPage(driver);
    }
}
