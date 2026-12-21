# QA Store Automation (Selenium + TestNG + Maven)

UI test automation for the QA Playground demo store (https://qa.randomly.online/),
written in Java with Selenium WebDriver 4, TestNG and Maven.

## What is tested

The suite in `testng.xml` runs 10 tests:

| Module | Class | Tests | What is checked |
| --- | --- | --- | --- |
| Home Page | `HomePageTest` | 4 | Page title, URL, "Featured Products" heading, "Start Shopping" button |
| Navigation | `NavigationTest` | 6 | Products, Categories, Deals, Wishlist, Cart and Sign In menu links (one data-driven test) |

`LoginTest`, `ProductTest` and `CartTest` are also in the project but are not part of the suite, so they do not run.

## Latest run

| Total | Passed | Failed | Skipped | Pass rate |
| --- | --- | --- | --- | --- |
| 10 | 7 | 3 | 0 | 70% |

The 3 failures (TC01, TC02, TC04) are induced on purpose: the expected value in each
test in `HomePageTest.java` was changed to demonstrate failure reporting. They are not
website defects. To restore a clean run, change `'Amazon'`, `'google.com'` and `'Buy Now'`
back to `'QA'`, `'qa.randomly.online'` and `'Start Shopping'`.

## Tech stack

- Java 17
- Selenium WebDriver 4.39.0
- TestNG 7.11.0
- Maven
- Google Chrome (Selenium Manager downloads the matching ChromeDriver automatically)

## Project structure

```
QAStoreAutomation
├── pom.xml
├── README.md
├── .gitignore
└── src/test
    ├── java/com/qastore/tests
    │   ├── BaseTest.java          opens and closes Chrome for every test
    │   ├── TestData.java          URLs, credentials and locators in one place
    │   ├── HomePageTest.java
    │   ├── NavigationTest.java
    │   ├── LoginTest.java         not in the suite
    │   ├── ProductTest.java       not in the suite
    │   └── CartTest.java          not in the suite
    └── resources
        └── testng.xml             lists the classes that run
```

## How to run

**Requirements:** Java 17+, Maven, Google Chrome, and an internet connection.

**Eclipse**
1. File > Import > Maven > Existing Maven Projects, and select the project folder.
2. Right-click the project > Maven > Update Project (tick Force Update).
3. Install the TestNG plugin if needed: Help > Eclipse Marketplace > search "TestNG".
4. Right-click `src/test/resources/testng.xml` > Run As > TestNG Suite.

Run it from `testng.xml`. Running the whole project as "TestNG Test" also runs the classes that are not in the suite.

**Command line**

```
mvn test
mvn test -Dheadless=true
```

The second command runs Chrome without a window.

## Concepts used

- Inheritance: every test class extends `BaseTest`
- `@BeforeMethod` and `@AfterMethod` for browser setup and teardown
- `@DataProvider` for data-driven navigation tests
- CSS selector and XPath locators, implicit and explicit waits
- Assertions with TestNG `Assert`

## Reports

The test report, bug report and test summary are in `reports/QAStore_Test_Report_10_Tests.xlsx`.

## Author

Ved Vartak
