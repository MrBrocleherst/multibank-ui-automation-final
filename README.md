# Multibank UI Automation - Final

This repository is a production-style UI automation framework skeleton for the MultiBank coding challenge.
Framework code lives in `src/main/java/com/multibank/framework`, tests in `src/test/java`.

Key features:
- Java + Maven + Selenium + TestNG + WebDriverManager
- Page Object Model (BasePage + Pages)
- ThreadLocal WebDriver (parallel-ready)
- Wait utilities and safe element actions
- TestNG listeners (TestListener) with Allure attachments
- RetryAnalyzer in framework
- Config-driven (src/test/resources/config.properties)

Replace placeholder selectors with live ones from the site as needed.

## Quick start
1. Install JDK 11+ and Maven.
2. Run tests:
   mvn -B clean test
3. Run with specific browser:
   mvn clean test -Dbrowser=firefox -Dheadless=true
4. Allure (if installed):
   allure serve target/allure-results

> **Note:** This project was created as a technical test assignment for Company MultiBank.io
> Author: Edem Seitasanov. Not for distribution.
