package com.tarim.tests;

import com.tarim.base.BaseTest;
import com.tarim.pages.CartPage;
import com.tarim.pages.HomePage;
import com.tarim.pages.ProductsPage;
import com.tarim.config.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CartTest extends BaseTest {
    @Test
    public void verifyCartPageCanBeOpened() {
        CartPage cart = new HomePage(driver).openCart();
        Assert.assertTrue(cart.isCartPageLoaded(), "Cart page should open.");
    }

    @Test
    public void verifyProductCanBeAddedToCart() {
        ProductsPage products = new HomePage(driver).openProducts();
        Assert.assertTrue(products.getProductCount() > 0,
                "At least one product should be displayed.");

        products.addFirstProductToCart();

        // Navigate directly; the same browser session retains the cart.
        driver.get(ConfigReader.get("baseUrl") + "/view_cart");
        CartPage cart = new CartPage(driver);
        Assert.assertTrue(cart.getCartItemCount() > 0,
                "The cart should contain the product that was added.");
    }
}
