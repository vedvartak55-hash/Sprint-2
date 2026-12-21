package com.qastore.tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class HomePageTest extends BaseTest {

    @Test(priority = 1) // TC01
    public void verifyTitle() {
        String title = driver.getTitle();
        System.out.println("Page title: " + title);
        Assert.assertTrue(title.contains("Amazon"), "Title should contain 'Amazon' but was: " + title);
    }

    @Test(priority = 2) // TC02
    public void verifyUrl() {
    	Assert.assertTrue(driver.getCurrentUrl().contains("google.com"),
    	        "Wrong website opened");
    }

    @Test(priority = 3) // TC03
    public void verifyFeaturedProductsHeading() {
        boolean shown = driver.findElement(
                By.xpath("//*[contains(text(),'Featured Products')]")).isDisplayed();
        Assert.assertTrue(shown, "'Featured Products' heading is not displayed");
    }

    @Test(priority = 4) // TC04
    public void verifyStartShoppingButton() {
    	boolean shown = driver.findElement(
    	        By.xpath("//*[contains(text(),'Buy Now')]")).isDisplayed();
        Assert.assertTrue(shown, "'Start Shopping' button is not displayed");
    }
}
