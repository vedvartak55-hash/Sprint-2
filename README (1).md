# QA Store Automation (Selenium + TestNG)

UI test automation for the QA Playground demo store (https://qa.randomly.online/)
using Java 17, Selenium WebDriver 4, TestNG and Maven.

## Covered
- Home page (title, URL, headings, buttons)
- Menu navigation (data-driven with DataProvider)
- Login (fields, valid, invalid, empty)
- Product list and prices
- Add to cart and cart page

## Before you run
1. Open `src/test/java/com/qastore/tests/TestData.java`.
2. Replace `PUT_LOGIN_EMAIL_HERE` with the demo e-mail shown on https://qa.randomly.online/login.
   (Login tests are skipped until you do.)

## How to run
Eclipse: File > Import > Maven > Existing Maven Projects, then
right-click `src/test/resources/testng.xml` > Run As > TestNG Suite.

Command line:

    mvn test
    mvn test -Dheadless=true

## Requirements
Java 17+, Maven, Google Chrome.
