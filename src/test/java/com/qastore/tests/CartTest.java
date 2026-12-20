package com.qastore.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CartTest extends BaseTest {

    @Test(priority = 1) // TC17
    public void verifyCartPageOpens() {
        clickLink("/cart");
        wait.until(ExpectedConditions.urlContains("/cart"));
        Assert.assertTrue(driver.getCurrentUrl().contains("/cart"), "Cart page did not open");
    }

    @Test(priority = 2) // TC18
    public void addProductAndOpenCart() {
        // Step 1: go to the products page (by clicking, so the cart is kept)
        clickLink("/products");
        wait.until(ExpectedConditions.urlContains("/products"));

        // Step 2: add the first product to the cart
        driver.findElement(By.xpath("(" + TestData.ADD_TO_CART_BUTTON + ")[1]")).click();

        // Step 3: open the cart
        clickLink("/cart");
        wait.until(ExpectedConditions.urlContains("/cart"));

        // Step 4: the cart must not say it is empty
        String pageText = driver.findElement(By.tagName("body")).getText().toLowerCase();
        System.out.println("Cart page text: " + pageText);
        Assert.assertFalse(pageText.contains("cart is empty") || pageText.contains("your cart is empty"),
                "Cart is empty after adding a product");
    }
}
