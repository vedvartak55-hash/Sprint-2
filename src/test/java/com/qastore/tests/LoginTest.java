package com.qastore.tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.SkipException;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    /** Skips the test until you paste the demo e-mail into TestData.java. */
    private void requireEmail() {
        if (TestData.EMAIL.startsWith("PUT_")) {
            throw new SkipException("Set EMAIL in TestData.java first");
        }
    }

    @Test(priority = 1) // TC11
    public void verifyLoginFieldsDisplayed() {
        open("/login");
        Assert.assertTrue(driver.findElement(By.cssSelector(TestData.EMAIL_FIELD)).isDisplayed(),
                "E-mail field not displayed");
        Assert.assertTrue(driver.findElement(By.cssSelector(TestData.PASSWORD_FIELD)).isDisplayed(),
                "Password field not displayed");
        Assert.assertTrue(driver.findElement(By.xpath(TestData.SIGN_IN_BUTTON)).isDisplayed(),
                "Sign In button not displayed");
    }

    @Test(priority = 2) // TC12
    public void validLogin() {
        requireEmail();
        open("/login");
        login(TestData.EMAIL, TestData.PASSWORD);
        Assert.assertTrue(leavesPage("/login", 10),
                "Still on the login page after a valid login");
    }

    @Test(priority = 3) // TC13
    public void invalidPassword() {
        requireEmail();
        open("/login");
        login(TestData.EMAIL, "wrong_password");
        Assert.assertFalse(leavesPage("/login", 4),
                "User was logged in with a wrong password");
    }

    @Test(priority = 4) // TC14
    public void emptyCredentials() {
        open("/login");
        driver.findElement(By.xpath(TestData.SIGN_IN_BUTTON)).click();
        Assert.assertFalse(leavesPage("/login", 4),
                "User left the login page with empty fields");
    }
}
