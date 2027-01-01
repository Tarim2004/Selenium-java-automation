package com.tarim.tests;

import com.tarim.base.BaseTest;
import com.tarim.pages.HomePage;
import com.tarim.pages.ProductsPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ProductTest extends BaseTest {
    @Test
    public void verifyProductsPageAndSearch() {
        ProductsPage products = new HomePage(driver).openProducts();
        Assert.assertTrue(products.getProductCount() > 0,
                "Products should be displayed.");

        products.searchFor("top");
        Assert.assertTrue(products.getResultsHeading().toLowerCase().contains("searched"),
                "Search results heading should be displayed.");
        Assert.assertTrue(products.getProductCount() > 0,
                "Search should return at least one matching product.");
    }
}
