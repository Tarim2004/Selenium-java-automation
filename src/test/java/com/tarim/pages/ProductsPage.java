package com.tarim.pages;

import com.tarim.utils.WaitUtils;
import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ProductsPage {
    private final WebDriver driver;
    private final By searchInput = By.id("search_product");
    private final By searchButton = By.id("submit_search");
    private final By productCards = By.cssSelector(".features_items .product-image-wrapper");
    private final By searchedHeading = By.cssSelector(".features_items h2.title");

    public ProductsPage(WebDriver driver) {
        this.driver = driver;
        WaitUtils.visible(driver, productCards);
    }

    public ProductsPage searchFor(String product) {
        WebElement search = WaitUtils.visible(driver, searchInput);
        search.clear();
        search.sendKeys(product);
        WaitUtils.clickable(driver, searchButton).click();
        // The "All Products" heading is already on screen, so wait for the new text.
        new WebDriverWait(driver, Duration.ofSeconds(15))
                .ignoring(StaleElementReferenceException.class)
                .until(d -> d.findElement(searchedHeading).getText()
                        .toLowerCase().contains("searched"));
        return this;
    }

    public int getProductCount() {
        return driver.findElements(productCards).size();
    }

    public String getResultsHeading() {
        return WaitUtils.visible(driver, searchedHeading).getText();
    }

    public void addFirstProductToCart() {
        List<WebElement> cards = driver.findElements(productCards);
        if (cards.isEmpty()) {
            throw new IllegalStateException("No product cards are available to add to cart.");
        }

        // A hover overlay and ads can cover the button, so click it with JavaScript.
        WebElement button = cards.get(0).findElement(By.cssSelector("a.add-to-cart"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", button);

        // Wait for the "Added!" popup before leaving the page.
        WaitUtils.visible(driver, By.cssSelector("#cartModal .modal-content"));
    }
}
