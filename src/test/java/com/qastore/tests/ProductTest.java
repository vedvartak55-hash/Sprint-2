package com.qastore.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

public class ProductTest extends BaseTest {

    @Test(priority = 1) // TC15
    public void verifyProductsDisplayed() {
        open("/products");
        List<WebElement> buttons = driver.findElements(By.xpath(TestData.ADD_TO_CART_BUTTON));
        System.out.println("Add to Cart buttons found: " + buttons.size());
        Assert.assertTrue(buttons.size() > 0, "No products found on the products page");
    }

    @Test(priority = 2) // TC16
    public void verifyPricesDisplayed() {
        open("/products");
        // Wait until the products have loaded
        driver.findElement(By.xpath(TestData.ADD_TO_CART_BUTTON));

        String pageText = driver.findElement(By.tagName("body")).getText();
        // A price looks like a currency symbol followed by a number, e.g. $29.99
        boolean hasPrice = pageText.matches("(?s).*[$₹€£]\\s?\\d+.*");
        Assert.assertTrue(hasPrice, "No product price found on the page");
    }
}
