
# Demo Web Shop – Automation Test Cases

## Project Information

| Item | Details |
|---|---|
| Application | [Demo Web Shop](https://demowebshop.tricentis.com/) |
| Testing Type | Web UI Automation Testing |
| Programming Language | Java |
| Automation Framework | Selenium WebDriver 4.51.0 |
| Test Framework | TestNG 7.11.0 |
| Build Tool | Maven |
| Total Test Cases | 53 |
| Execution Result | 53 Passed / 0 Failed / 0 Skipped |

---

## 1. ForgetPassword

| Test Case ID | Test Method | Test Scenario | Expected Result | Actual Result |
|---|---|---|---|---|
| FP_01 | PasswordRecoveryUsingRegisteredEmail | Recover password using a registered email address. | A confirmation message is displayed. | "Email with instructions has been sent to you." is displayed. |
| FP_02 | PasswordRecoveryUsingEmailwithSpaces | Submit an email address containing an internal space. | Email validation rejects the input. | "Wrong email" is displayed. |
| FP_03 | PasswordRecoveryUsingUnregisteredEmail | Recover password using an unregistered email address. | The application reports that the email was not found. | "Email not found." is displayed. |
| FP_04 | PasswordRecoveryUsingInvalidEmailFormat | Submit an invalid email format. | Email-format validation is displayed. | "Wrong email" is displayed. |
| FP_05 | PasswordRecoverywithEmptyEmailField | Submit the recovery form with the email field empty. | Required-email validation is displayed. | "Enter your email" is displayed. |

---

## 2. LoginPageTest

| Test Case ID | Test Method | Test Scenario | Expected Result | Actual Result |
|---|---|---|---|---|
| LP_01 | VerifyRegisterButtoninToolbar | Select the Register button in the toolbar from the login page. | The registration page opens. | Current URL matches `/register`. |
| LP_02 | VerifyNewCustomerRegisterButton | Select the Register button in the New Customer section. | The registration page opens. | Current URL matches `/register`. |
| LP_03 | VerifyForgotPasswordButton | Select the Forgot password link. | The password recovery page opens. | Current URL matches `/passwordrecovery`. |

---

## 3. LoginTest

| Test Case ID | Test Method | Test Scenario | Expected Result | Actual Result |
|---|---|---|---|---|
| LOG_01 | LoginUsingValidCredentials | Log in using a registered email and correct password. | Login succeeds. | The account link displays the registered email. |
| LOG_02 | AccessAccountAfterLogout | Log out and attempt to access the customer account page directly. | The user cannot access the account page after logout. | Account email is verified before logout; resulting URL contains `/login`. |
| LOG_03 | LoginwithUppercasePassword | Log in using the correct password with its original uppercase character. | Login succeeds. | The account link displays the registered email. |
| LOG_04 | LoginwithLowercasePassword | Change an uppercase password character to lowercase and attempt login. | Login is rejected because passwords are case-sensitive. | Unsuccessful-login message is displayed. |
| LOG_05 | LoginUsingValidCredentialswithRememberMeSelected | Log in using valid credentials with Remember Me selected. | Login succeeds. | The account link displays the registered email. |
| LOG_06 | LoginUsingMixedCaseEmailAddress | Log in using the registered email with different letter casing. | Login succeeds. | The account link displays the registered email. |
| LOG_07 | LoginUsingWrongEmail | Attempt login using an incorrect email and password. | Login is rejected. | Unsuccessful-login message is displayed. |
| LOG_08 | LoginUsingInvalidEmailFormat | Enter an invalid email format on the login form. | Email-format validation is displayed. | "Please enter a valid email address." is displayed. |
| LOG_09 | LoginUsingUnregisteredEmail | Attempt login using an unregistered email address. | Login is rejected. | Unsuccessful-login message is displayed. |
| LOG_10 | LoginUsingWrongPassword | Attempt login using a registered email and incorrect password. | Login is rejected. | Unsuccessful-login message is displayed. |
| LOG_11 | LoginwithAllFieldsEmpty | Submit the login form with both email and password empty. | Login is rejected. | Unsuccessful-login message is displayed. |
| LOG_12 | LoginwithEmptyEmailField | Submit the login form with an empty email and an entered password. | Login is rejected. | Unsuccessful-login message is displayed. |
| LOG_13 | LoginwithEmptyPasswordField | Submit the login form with an entered email and empty password. | Login is rejected. | Unsuccessful-login message is displayed. |
| LOG_14 | NavigatetoForgotPasswordfromLoginPage | Navigate to password recovery from the login page. | Password recovery page opens and its tooltip is visible. | URL matches the password recovery URL and tooltip is displayed. |
| LOG_15 | LogoutSuccessfully | Log in using valid credentials and select Logout. | User is logged out and redirected to the home page. | Account email is verified before logout; URL matches the home page. |

---

## 4. RegistrationTest

| Test Case ID | Test Method | Test Scenario | Expected Result | Actual Result |
|---|---|---|---|---|
| REG_01 | RegisterUsingValidData | Register using valid registration data. | Account is created successfully. | "Your registration completed" is displayed. |
| REG_02 | RegisterWithoutSelectingGender | Register using valid data without selecting a gender option. | Registration completes successfully. | "Your registration completed" is displayed. |
| REG_03 | RegisterUsingAPasswordContainingSpecialCharacters | Register using a password containing special characters. | Password is accepted and registration completes. | "Your registration completed" is displayed. |
| REG_04 | RegisterUsingAPasswordContainingLetters | Register using a password containing letters and special characters. | Password is accepted and registration completes. | "Your registration completed" is displayed. |

---

## 5. RegistrationTest02

| Test Case ID | Test Method | Test Scenario | Expected Result | Actual Result |
|---|---|---|---|---|
| REG_05 | RegistrationWithAllFieldsEmpty | Submit the registration form with all fields empty. | Required-field validation messages are displayed. | First Name, Last Name and Email validation elements are checked; Password validation locator is checked twice. |
| REG_06 | RegistrationWithEmptyFirstName | Submit registration with the First Name field empty. | First Name validation is displayed. | First Name validation element is visible. |
| REG_07 | RegistrationWithEmptyLastName | Submit registration with the Last Name field empty. | Last Name validation is displayed. | Last Name validation element is visible. |
| REG_08 | RegistrationWithEmptyEmail | Submit registration with the Email field empty. | Email validation is displayed. | Email validation element is visible. |
| REG_09 | RegistrationWithEmptyPassword | Submit registration with the Password field empty. | Password and Confirm Password validation messages are displayed. | Password and Confirm Password validation elements are visible. |
| REG_10 | RegistrationWithEmptyConfirmPassword | Submit registration with Confirm Password empty. | Confirm Password validation is displayed. | Confirm Password validation element is visible. |
| REG_11 | RegistrationWithMismatchedPasswordAndConfirmPassword | Submit registration using different Password and Confirm Password values. | Password mismatch validation is displayed. | Confirm Password validation element is visible. |
| REG_12 | RealTimeValidationOfInvalidEmailFormat | Enter an invalid email format during registration. | Email-format validation is displayed. | Email validation element is visible. |
| REG_13 | RegistrationUsingAShortPassword | Submit registration using a password shorter than the required length. | Password-length validation is displayed. | Password validation element is visible. |
| REG_14 | RegistrationUsingAnAlreadyRegisteredEmail | Submit registration using an already registered email address. | Duplicate-email validation is displayed. | "The specified email already exists" is displayed. |

---

## 6. SearchBar

| Test Case ID | Test Method | Test Scenario | Expected Result | Actual Result |
|---|---|---|---|---|
| SRCH_01 | SearchWithEmptyField | Submit the search form with the search field empty. | Application requests a search keyword. | "Please enter some search keyword" alert is displayed. |
| SRCH_02 | SearchUsingFullProductName | Search using the full product name "Computing and Internet". | Matching product is displayed. | Search URL matches the query and Computing and Internet is displayed. |
| SRCH_03 | SearchUsingPartialProductName | Search using the partial product name "Computing". | Matching product is displayed. | Search URL matches the query and Computing and Internet is displayed. |
| SRCH_04 | SearchForANonExistingProduct | Search for a product named "table". | No matching products are displayed. | "No products were found that matched your criteria." is displayed. |
| SRCH_05 | SearchUsingNumbers | Search using the numeric query "2468". | No matching products are displayed. | No-results message is displayed. |
| SRCH_06 | SearchUsingSpacesOnly | Search using a space-only query. | Minimum search length validation is displayed. | "Search term minimum length is 3 characters" is displayed. |
| SRCH_07 | SearchUsingDifferentLetterCases | Search for "Computing And Internet" using different letter casing. | Matching product is displayed. | Computing and Internet is displayed. |
| SRCH_08 | SearchUsingEnterKey | Enter "book" and submit the search using the Enter key. | Search is submitted and matching product is displayed. | Search URL matches the query and Health Book is displayed. |
| SRCH_09 | SearchUsingSpecialCharacters | Search using the query "computer #". | No matching products are displayed and the entered query is retained. | No-results message is displayed and search field value equals "computer #". |
| SRCH_10 | SearchUsingLeadingSpaces | Search using " book" with a leading space. | Matching product is displayed. | Health Book is displayed and URL retains the leading-space query. |
| SRCH_11 | SearchUsingTrailingSpaces | Search using "book " with a trailing space. | Matching product is displayed. | Health Book is displayed and URL retains the trailing-space query. |
| SRCH_12 | SearchUsingLeadingAndTrailingSpaces | Search using " book " with leading and trailing spaces. | Matching product is displayed. | Health Book is displayed and URL retains both spaces. |
| SRCH_13 | SearchUsingTwoCharacters | Search using the two-character query "bo". | Minimum search length validation is displayed. | "Search term minimum length is 3 characters" is displayed. |
| SRCH_14 | SearchUsingThreeCharacters | Search using the three-character query "boo". | Matching product is displayed. | Health Book is displayed. |
| SRCH_15 | VerifySearchReturnsAllMatchingProducts | Search using "computer" and verify all matching products. | All matching products are displayed. | The test verifies Build your own cheap computer, Build your own computer, Build your own expensive computer, and Simple Computer. |

---

## 7. TestRememberMePersistence

| Test Case ID | Test Method | Test Scenario | Expected Result | Actual Result |
|---|---|---|---|---|
| RM_01 | VerifyRememberMePersistenceAfterBrowserRestart | Log in with Remember Me selected, close the browser, reopen it using the same browser profile, and revisit the website. | Login state persists after browser restart. | Account link displays the registered email before and after reopening the browser. |

---

## Test Suite Summary

| Test Class | Number of Test Cases |
|---|---:|
| ForgetPassword | 5 |
| LoginPageTest | 3 |
| LoginTest | 15 |
| RegistrationTest | 4 |
| RegistrationTest02 | 10 |
| SearchBar | 15 |
| TestRememberMePersistence | 1 |
| **Total** | **53** |

---

## Test Execution Summary

| Execution Metric | Result |
|---|---:|
| Total Tests | 53 |
| Passed | 53 |
| Failed | 0 |
| Skipped | 0 |
| Execution Duration | 568.998 seconds |
| Execution Date | 26 December 2026 |

**Execution Result:** All 53 automated test cases passed successfully.

*Execution results are based on the actual Maven Surefire / TestNG execution report.*

---

## Notes

- Expected results describe the intended application behavior.
- Actual results document the assertions and checks implemented in the automation scripts.
- The test documentation reflects the supplied Java test classes.
- The execution summary reflects the actual TestNG report.
