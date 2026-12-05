Online Food Ordering Automation Testing Framework
![Java](https://img.shields.io/badge/Java-17-orange?logo=openjdk)
![Selenium](https://img.shields.io/badge/Selenium-4.27.0-43B02A?logo=selenium)
![TestNG](https://img.shields.io/badge/TestNG-7.10.2-red)
![Maven](https://img.shields.io/badge/Maven-3.9%2B-C71A36?logo=apachemaven)
![ExtentReports](https://img.shields.io/badge/ExtentReports-5.1.2-blue)
A Java-based UI automation testing framework built with Selenium WebDriver, TestNG, Maven, Page Object Model (POM), WebDriverManager, and ExtentReports.
> **Test-target note:** This starter version runs against [SauceDemo](https://www.saucedemo.com/), a public practice shopping website. It automates login, product listing, cart, and checkout workflows as examples of common ordering journeys. It is not connected to a live food-delivery service. To make it a true food-ordering project, replace the page locators and workflows with those of a suitable food-ordering test application.
---
Table of Contents
Project Overview
Project Objectives
Technology Stack
Framework Features
Framework Architecture
Test Scenarios
Project Structure
Prerequisites
Setup and Execution
Reports and Screenshots
Test Credentials
Future Enhancements
---
Project Overview
The Online Food Ordering Automation Testing Framework is a sample UI automation project designed to demonstrate how Selenium WebDriver and TestNG can be organized into a reusable test framework.
The current practice-site workflow covers:
User login and invalid-login validation
Product listing and selection
Adding and removing items from the cart
Cart content verification
Checkout form submission
Order confirmation validation
Project Objectives
Automate repeatable browser-based regression scenarios.
Apply the Page Object Model to separate page actions from test logic.
Use TestNG annotations and assertions to organize test execution.
Centralize browser and test configuration.
Capture screenshots when tests fail.
Generate an HTML execution report.
Technology Stack
Technology	Purpose
Java 17	Programming language
Selenium WebDriver 4.27.0	Browser automation
TestNG 7.10.2	Test execution and assertions
Apache Maven	Dependency and build management
Page Object Model	Maintainable test architecture
WebDriverManager	Browser driver setup
ExtentReports 5.1.2	HTML test reporting
Framework Features
Page Object Model: page locators and actions are separated from test cases.
Reusable driver setup: browser initialization and cleanup are centralized.
Configuration file: URL, browser, wait times and demo credentials are stored in `config.properties`.
Explicit waits: waits are used for important page elements and actions.
TestNG suite: test classes are configured in `testng.xml`.
Failure evidence: the listener attempts to capture a screenshot for failed tests.
HTML reporting: execution results are written to an ExtentReports report.
Framework Architecture
```text
TestNG Test Classes
        |
        v
    BaseTest
        |
        v
   DriverFactory
        |
        v
   Page Classes (POM)
        |
        v
 Selenium WebDriver
        |
        v
    SauceDemo
        |
        v
 TestNG Listener --> ExtentReports + Failure Screenshots
```
Test Scenarios
ID	Test scenario	Expected result
TC01	Login with valid demo credentials	Products page is displayed
TC02	Login with invalid credentials	Error message is displayed
TC03	Add a product to cart	Cart badge shows one item
TC04	Remove a product from cart	Cart badge is cleared
TC05	Open cart after adding a product	Cart displays the selected item
TC06	Complete checkout	Order confirmation is displayed
Project Structure
```text
Online-Food-Ordering-Automation-Framework/
├── src/
│   ├── main/
│   │   ├── java/com/foodorder/
│   │   │   ├── driver/
│   │   │   │   └── DriverFactory.java
│   │   │   ├── pages/
│   │   │   │   ├── LoginPage.java
│   │   │   │   ├── InventoryPage.java
│   │   │   │   ├── CartPage.java
│   │   │   │   └── CheckoutPage.java
│   │   │   └── utils/
│   │   │       └── ConfigReader.java
│   │   └── resources/
│   │       └── config.properties
│   └── test/
│       └── java/com/foodorder/
│           ├── base/
│           │   └── BaseTest.java
│           ├── listeners/
│           │   └── TestListener.java
│           └── tests/
│               ├── LoginTests.java
│               ├── CartTests.java
│               └── CheckoutTests.java
├── reports/
├── config.properties
├── pom.xml
├── testng.xml
├── .gitignore
└── README.md
```
Prerequisites
Install the following before running the project:
JDK 17 or later
Apache Maven 3.8 or later
Google Chrome
VS Code with Extension Pack for Java and Maven for Java, or another Java IDE
Internet access to download Maven dependencies and access the practice website
Verify Java and Maven:
```bash
java -version
mvn -version
```
Setup and Execution
Clone or download this repository.
Open the project root folder in VS Code.
Ensure JDK 17 and Maven are installed and available in the terminal.
Allow Maven to download dependencies.
Run the complete TestNG suite from the project root:
```bash
mvn clean test
```
Run an individual test class:
```bash
mvn -Dtest=LoginTests test
mvn -Dtest=CartTests test
mvn -Dtest=CheckoutTests test
```
Reports and Screenshots
After test execution, check:
`reports/ExtentReport.html` — ExtentReports HTML report
`reports/screenshots/` — screenshots captured for failed tests
`test-output/` — TestNG output (if generated)
The `reports` directory can be created during execution. It does not need to contain files in the GitHub repository beforehand.
Test Credentials
The framework uses the public SauceDemo practice account:
Field	Value
Website	https://www.saucedemo.com/
Username	`standard_user`
Password	`secret_sauce`
These are public demo credentials. Never commit personal passwords, access tokens, API keys, or private environment files to GitHub.
Future Enhancements
Replace the practice-site pages with a real food-ordering test application.
Add data-driven tests using CSV or Excel.
Add Firefox and cross-browser execution.
Add parallel TestNG execution.
Add API testing for order and menu services where a test API is available.
Add GitHub Actions for continuous integration.
Add database validation in a controlled test environment.
---
Author: Add your name here  
Project Type: Java Selenium Automation Testing  
Repository: Add your GitHub repository URL here
