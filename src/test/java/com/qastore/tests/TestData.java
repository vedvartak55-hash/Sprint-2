package com.qastore.tests;

/**
 * All test data and locators that you may need to change live here,
 * so the test classes stay short and easy to read.
 */
public class TestData {

    // ---------- Website ----------
    public static final String BASE_URL = "https://qa.randomly.online";

    // ---------- Login details ----------
    // The QA Playground docs give the password below. The e-mail is not readable in
    // the docs, so open https://qa.randomly.online/login, copy the demo e-mail shown
    // there and paste it here. Login tests are skipped until you do this.
    public static final String EMAIL = "PUT_LOGIN_EMAIL_HERE";
    public static final String PASSWORD = "password123";

    // ---------- Locators ----------
    // Verified from the official QA Playground docs (https://qa.randomly.online/docs/):
    public static final String EMAIL_FIELD = "input[type='email']";        // CSS
    public static final String PASSWORD_FIELD = "input[type='password']";  // CSS
    public static final String SIGN_IN_BUTTON = "//button[text()='Sign In']"; // XPath

    // Built from the visible page text. Not verified against the page source,
    // so if a test fails with NoSuchElementException, inspect the element
    // (right-click > Inspect) and fix the locator here:
    public static final String ADD_TO_CART_BUTTON =
            "//button[contains(translate(., 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'add to cart')]";
}
