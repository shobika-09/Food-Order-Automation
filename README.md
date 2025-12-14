YoYumm Food Ordering Automation (BDD + TestNG Framework):

Automated testing framework for YoYumm – Online Food Ordering website, built using Cucumber BDD with TestNG for test execution. Designed for stability, readability, and reusability.

Tech Stack:

Java

Selenium WebDriver

TestNG (for running and managing tests)

Cucumber (BDD) (for behavior-driven scenarios)

Maven

Page Object Model (POM)

Framework Structure:

pages → Page Object classes for UI elements & actions

stepDefinitions → Cucumber step implementations

runners → TestRunner class integrating Cucumber with TestNG

features → Gherkin feature files describing scenarios

utils → Helper classes for WebDriver setup & utilities

Test Scenarios Covered :

Open YoYumm website

Login with valid credentials

Search for “burger”

Select Burger King restaurant

Add Double Cheeseburger to cart

Verify the item is successfully added to the cart

Key Highlights:

BDD implementation using Cucumber for readable and maintainable test cases

TestNG integration for structured test execution and reporting

Reusable Page Object Model design for maintainability

Explicit waits for stable and reliable automation

Clear separation of test logic from page actions

Automated on a real-time demo application

How to Run

Clone the repository

Import it as a Maven project in your IDE

Run TestRunner.java as a TestNG Test
