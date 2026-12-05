# Online Food Ordering Automation Testing Framework

A Java-based UI automation framework using Selenium WebDriver, TestNG, Maven, Page Object Model (POM), WebDriverManager and ExtentReports.

## Important project note
This starter framework currently runs against **SauceDemo** (`https://www.saucedemo.com/`), a public practice shopping website. Its login, product listing, cart and checkout journeys are used as stand-ins for food-ordering flows. It is not a live food-delivery integration. To make this a true food-ordering project, replace the page locators and workflows with those of a suitable food-ordering test application.

## Features
- Page Object Model for maintainable page interactions
- TestNG test suite and assertions
- WebDriverManager browser-driver setup
- Configurable browser, URL and test credentials
- Explicit waits and reusable driver utilities
- ExtentReports HTML report
- Screenshot capture on test failure
- Positive and negative login tests
- Add/remove cart tests
- Checkout and order confirmation test

## Technology stack
- Java 17
- Selenium WebDriver 4
- TestNG
- Maven
- Page Object Model
- WebDriverManager
- ExtentReports

## Prerequisites
1. JDK 17 or later
2. Maven 3.8+
3. Google Chrome installed
4. Internet access for Maven dependencies and the demo site

Check installation:
```bash
java -version
mvn -version
```

## Run the tests
From the project root:
```bash
mvn clean test
```

To run a specific test class:
```bash
mvn -Dtest=LoginTests test
mvn -Dtest=CartTests test
mvn -Dtest=CheckoutTests test
```

## Test credentials
SauceDemo public practice account:
- Username: `standard_user`
- Password: `secret_sauce`

These are public demo credentials, not personal credentials. Do not put real passwords, API keys or private data in GitHub.

## Reports and screenshots
- TestNG output: `test-output/`
- Extent report: `reports/ExtentReport.html`
- Failure screenshots: `reports/screenshots/`

Create the reports folder automatically when tests run.

## Project structure
```text
Online-Food-Ordering-Automation-Framework/
├── src/
│   ├── main/
│   │   ├── java/com/foodorder/
│   │   │   ├── driver/DriverFactory.java
│   │   │   ├── pages/LoginPage.java
│   │   │   ├── pages/InventoryPage.java
│   │   │   ├── pages/CartPage.java
│   │   │   ├── pages/CheckoutPage.java
│   │   │   └── utils/ConfigReader.java
│   │   └── resources/config.properties
│   └── test/
│       └── java/com/foodorder/
│           ├── base/BaseTest.java
│           ├── listeners/TestListener.java
│           └── tests/LoginTests.java, CartTests.java, CheckoutTests.java
├── reports/
├── pom.xml
├── testng.xml
└── README.md
```

## Framework flow
1. TestNG starts a test.
2. `BaseTest` reads configuration and creates the browser.
3. Page classes perform actions using Selenium.
4. Test classes verify expected results with TestNG assertions.
5. `TestListener` records results and captures screenshots on failures.
6. ExtentReports creates an HTML execution report.

## GitHub upload
1. Create a new **public** GitHub repository.
2. Extract this ZIP file on your computer.
3. Open the extracted project folder.
4. Upload the project contents (including the `src` folder, `pom.xml`, `testng.xml`, `config.properties`, `.gitignore` and `README.md`).
5. Do not upload `target/`, personal credentials or generated local files.
6. Commit the files and copy the repository URL.

## Suggested future enhancements
- Add data-driven tests using Excel or CSV
- Add cross-browser execution for Chrome and Firefox
- Add parallel execution with TestNG
- Add CI execution with GitHub Actions
- Add API tests and database validation where a suitable test environment exists
- Replace SauceDemo pages with actual restaurant, menu, cart and order pages
