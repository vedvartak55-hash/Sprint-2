package com.qastore.tests;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class NavigationTest extends BaseTest {

    // Each row = menu link path, and the text the address bar must contain after clicking it.
    // TC05 Products, TC06 Categories, TC07 Deals, TC08 Wishlist, TC09 Cart, TC10 Sign In
    @DataProvider(name = "menuLinks")
    public Object[][] menuLinks() {
        return new Object[][] {
                {"/products"},
                {"/categories"},
                {"/deals"},
                {"/wishlist"},
                {"/cart"},
                {"/login"}
        };
    }

    @Test(dataProvider = "menuLinks")
    public void menuLinkOpensCorrectPage(String path) {
        clickLink(path);
        wait.until(ExpectedConditions.urlContains(path));
        System.out.println("Opened: " + driver.getCurrentUrl());
        Assert.assertTrue(driver.getCurrentUrl().contains(path),
                "Clicking the menu link did not open " + path);
    }
}
