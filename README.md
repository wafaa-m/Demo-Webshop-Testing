# Demo Web Shop – Web Automation Testing

## Project Overview
This project focuses on automating web application testing for the [Demo Web Shop](https://demowebshop.tricentis.com/) using Java and Selenium WebDriver.

The project covers essential e-commerce functionalities through automated UI test cases.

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

### 3. Forgot Password
- Verify password recovery using email.
- Verify the confirmation message after submitting the email.

### 4. Product Search
- Verify searching for an existing product.
- Verify searching for a non-existing product.
- Verify search behavior with empty or invalid input.

## Project Structure

```text
Demo-Webshop-Testing
│
├── src
│   ├── main
│   └── test
│       └── java
│           ├── RegistrationTest.java
│           ├── RegistrationTest02.java
│           ├── LoginTest.java
│           ├── LoginPageTest.java
│           ├── ForgetPassword.java
│           ├── SearchBar.java
│           └── TestRememberMePersistence.java
│
├── pom.xml
└── README.md
```
## Project Status
**Work in Progress** – This project is currently under development. More test cases and automation scenarios will be added as the project progresses.

### Current Testing Status

- Total Test Cases Executed: 53
- Passed: 53
- Failed: 0
- Skipped: 0

### Covered Modules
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
