package com.qastore.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.time.Duration;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Every test class extends this class.
 * It opens Chrome before each test and closes it after each test.
 */
public class BaseTest {

    protected WebDriver driver;
    protected WebDriverWait wait;

    @BeforeMethod
    public void setup() {
        // Hide the harmless "Unable to find CDP implementation" warning
        Logger.getLogger("org.openqa.selenium.devtools").setLevel(Level.OFF);
        Logger.getLogger("org.openqa.selenium.chromium").setLevel(Level.OFF);

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--disable-notifications");
        options.addArguments("--remote-allow-origins=*");

        // Run without a browser window:  mvn test -Dheadless=true
        if (Boolean.getBoolean("headless")) {
            options.addArguments("--headless=new");
            options.addArguments("--window-size=1920,1080");
        }

        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        driver.get(TestData.BASE_URL);
        System.out.println("Website opened");
    }

    /** Opens a page of the site, e.g. open("/login"). */
    protected void open(String path) {
        driver.get(TestData.BASE_URL + path);
    }

    /** Clicks a menu link whose address ends with the given path, e.g. clickLink("/cart"). */
    protected void clickLink(String path) {
        driver.findElement(By.cssSelector("a[href$='" + path + "']")).click();
    }

    /** Fills the login form and clicks Sign In. */
    protected void login(String email, String password) {
        driver.findElement(By.cssSelector(TestData.EMAIL_FIELD)).sendKeys(email);
        driver.findElement(By.cssSelector(TestData.PASSWORD_FIELD)).sendKeys(password);
        driver.findElement(By.xpath(TestData.SIGN_IN_BUTTON)).click();
    }

    /** Returns true if the address bar stops containing 'part' within the given seconds. */
    protected boolean leavesPage(String part, int seconds) {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(seconds))
                    .until(ExpectedConditions.not(ExpectedConditions.urlContains(part)));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
            System.out.println("Browser closed");
        }
    }
}
