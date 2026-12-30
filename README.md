
# Demo Web Shop – Web Automation Testing

## Project Overview

This project focuses on automating web application testing for [Demo Web Shop](https://demowebshop.tricentis.com/) using Java and Selenium WebDriver.

The project covers essential e-commerce functionalities through automated UI test cases, including positive and negative testing scenarios.

## Technologies & Tools

- Java
- Selenium WebDriver 4.51.0
- TestNG 7.11.0
- Maven
- WebDriverManager 6.4.0
- IntelliJ IDEA
- Google Chrome

## Automated Test Scenarios

### 1. Registration
- Verify successful registration using valid user data.
- Verify registration with an already registered email.
- Verify registration with an invalid email address.

### 2. Login
- Verify login functionality.
- Verify login-related scenarios.

### 3. Forgot Password
- Verify password recovery using email.
- Verify the confirmation message after submitting the email.
- Verify invalid and unregistered email handling.

### 4. Product Search
- Verify searching for an existing product.
- Verify searching for a non-existing product.
- Verify search behavior with empty or invalid input.

## Test Cases

Detailed test cases, including Test Case IDs, test scenarios, expected results, and actual results, are available in the `Test Cases` folder.

## Project Structure

```text
Demo-Webshop-Testing/
│
├── Test Cases/
│   ├── Test-Suite-Overview.md
│   └── Test Cases.md
│
├── Test-Reports/
│   └── testng-results.xml
│
├── screenshots/
│   ├── Forget Password.jpg
│   ├── Login Page.jpg
│   ├── Login Test.jpg
│   ├── Registration Test 02.jpg
│   ├── Registration Test.jpg
│   ├── Remember Me Persistence.jpg
│   └── Search Bar.jpg
│
├── src/
│   ├── main/java/org/example/
│   └── test/java/
│
├── .gitignore
├── pom.xml
└── README.md
```

## Test Execution Results

**Current Execution Summary:**

| Metric | Result |
|---|---:|
| Total Test Cases | 53 |
| Passed | 53 |
| Failed | 0 |
| Skipped | 0 |

The execution results are documented in the TestNG report available in the `Test-Reports` folder.

## Project Status

**Work in Progress**

This project is currently under development. Additional test cases, application modules, and automation scenarios will be added as testing progresses.

### Current Testing Status

**Covered Modules:**
- Registration
- Login
- Password Recovery
- Product Search

Additional modules and test scenarios are planned.

## How to Run the Project

1. Clone the repository.
2. Open the project in IntelliJ IDEA.
3. Make sure Java and Maven are configured.
4. Allow Maven to download the required dependencies.
5. Run the required TestNG test classes.
6. Google Chrome will be launched through Selenium WebDriver.

## Repository

[GitHub Repository](https://github.com/wafaa-m/Demo-Webshop-Testing)

## Author

**Wafaa Mohamed**

Electronics Engineer | Software Testing Learner
