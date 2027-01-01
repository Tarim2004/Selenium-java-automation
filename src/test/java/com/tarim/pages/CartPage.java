package com.tarim.pages;

import com.tarim.utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage {
    private final WebDriver driver;
    private final By cartRows = By.cssSelector("#cart_info_table tbody tr");
    private final By emptyCartMessage = By.id("empty_cart");

    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    public int getCartItemCount() {
        WaitUtils.urlContains(driver, "view_cart");
        return driver.findElements(cartRows).size();
    }

    public boolean isEmptyMessageDisplayed() {
        return !driver.findElements(emptyCartMessage).isEmpty()
                && driver.findElement(emptyCartMessage).isDisplayed();
    }

    public boolean isCartPageLoaded() {
        return WaitUtils.urlContains(driver, "view_cart");
    }
}
