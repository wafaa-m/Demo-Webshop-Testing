import { test, expect } from '@playwright/test';

test.beforeEach(async ({ page }) => {
    await page.goto('https://demowebshop.tricentis.com/');
    await expect(page).toHaveTitle(/Demo Web Shop/);
    await page.getByRole('link', { name: 'Register' }).click();
    await expect(page).toHaveTitle(/Register/);
    });

test('Register Using Valid Data', async ({ page }) => {
    await page.locator('#gender-female').check();
    await page.locator('#FirstName').fill('Wafaa');
    await page.locator('#LastName').fill('Mohamed');
    const email = `wafaa${Date.now()}@test.com`;
    await page.locator('#Email').fill(email);
    await page.locator('#Password').fill('123456');
    await page.locator('#ConfirmPassword').fill("123456");
    await page.locator('#register-button').click();
    await expect(page.getByText('Your registration completed')).toBeVisible();
});

test('Register Without Selecting Gender', async ({ page }) => {
    await page.locator('#FirstName').fill('Wafaa');
    await page.locator('#LastName').fill('Mohamed');
    const email = `wafaa${Date.now()}@test.com`;
    await page.locator('#Email').fill(email);
    await page.locator('#Password').fill('123456');
    await page.locator('#ConfirmPassword').fill("123456");
    await page.locator('#register-button').click();
    await expect(page.getByText('Your registration completed')).toBeVisible();
});


test('Register Using a Password Containing Special Characters', async ({ page }) => {
    await page.locator('#FirstName').fill('Wafaa');
    await page.locator('#LastName').fill('Mohamed');
    const email = `wafaa${Date.now()}@test.com`;
    await page.locator('#Email').fill(email);
    await page.locator('#Password').fill('123@456');
    await page.locator('#ConfirmPassword').fill("123@456");
    await page.locator('#register-button').click();
    await expect(page.getByText('Your registration completed')).toBeVisible();
    });

test('Register Using a Password Containing Letters', async ({ page }) => {
    await page.locator('#FirstName').fill('Wafaa');
    await page.locator('#LastName').fill('Mohamed');
    const email = `wafaa${Date.now()}@test.com`;
    await page.locator('#Email').fill(email);
    await page.locator('#Password').fill('Abc@456');
    await page.locator('#ConfirmPassword').fill("Abc@456");
    await page.locator('#register-button').click();
    await expect(page.getByText('Your registration completed')).toBeVisible();
    });

test('Registration With All Fields Empty', async ({ page }) => {
    await page.locator('#register-button').click();

    await expect(page.getByText('* First name is required.')).toBeVisible();
    await expect(page.getByText('* Last name is required.')).toBeVisible();
    await expect(page.getByText('* Email is required.')).toBeVisible();
    await expect(page.locator('span[for="Password"]')).toBeVisible();
    await expect(page.locator('span[for="ConfirmPassword"]')).toBeVisible();

    });

test('Registration With Empty First Name', async ({ page }) => {
    await page.locator('#LastName').fill('Mohamed');
    const email = `wafaa${Date.now()}@test.com`;
    await page.locator('#Email').fill(email);
    await page.locator('#Password').fill('Abc@456');
    await page.locator('#ConfirmPassword').fill("Abc@456");
    await page.locator('#register-button').click();
    await expect(page.getByText('* First name is required.')).toBeVisible();
    });

test('Registration With Empty Last Name', async ({ page }) => {
    await page.locator('#FirstName').fill('Wafaa');
    const email = `wafaa${Date.now()}@test.com`;
    await page.locator('#Email').fill(email);
    await page.locator('#Password').fill('Abc@456');
    await page.locator('#ConfirmPassword').fill("Abc@456");
    await page.locator('#register-button').click();
    await expect(page.getByText('* Last name is required.')).toBeVisible();
    });

test('Registration With Empty Email', async ({ page }) => {
    await page.locator('#FirstName').fill('Wafaa');
    await page.locator('#LastName').fill('Mohamed');
    await page.locator('#Password').fill('Abc@456');
    await page.locator('#ConfirmPassword').fill("Abc@456");
    await page.locator('#register-button').click();
    await expect(page.getByText('* Email is required.')).toBeVisible();
    });

test('Registration With Empty Password', async ({ page }) => {
    await page.locator('#FirstName').fill('Wafaa');
    await page.locator('#LastName').fill('Mohamed');
    const email = `wafaa${Date.now()}@test.com`;
    await page.locator('#Email').fill(email);
    await page.locator('#ConfirmPassword').fill("Abc@456");
    await page.locator('#register-button').click();
    await expect(page.locator('span[for="Password"]')).toBeVisible();
    await expect(page.locator('span[for="ConfirmPassword"]')).toHaveText('The password and confirmation password do not match.');
    });

test('Registration With Empty Confirm Password', async ({ page }) => {
   await page.locator('#FirstName').fill('Wafaa');
   await page.locator('#LastName').fill('Mohamed');
   const email = `wafaa${Date.now()}@test.com`;
   await page.locator('#Email').fill(email);
   await page.locator('#Password').fill("Abc@456");
    await page.locator('#register-button').click();
    await expect(page.locator('span[for="ConfirmPassword"]')).toBeVisible();
    });

  test('Registration With Mismatched Password and Confirm Password', async ({ page }) => {
      await page.locator('#gender-female').check();
      await page.locator('#FirstName').fill('Wafaa');
      await page.locator('#LastName').fill('Mohamed');
      const email = `wafaa${Date.now()}@test.com`;
      await page.locator('#Email').fill(email);
      await page.locator('#Password').fill('123456');
      await page.locator('#ConfirmPassword').fill("123456mm");
      await page.locator('#register-button').click();
     await expect(page.locator('span[for="ConfirmPassword"]')).toHaveText('The password and confirmation password do not match.');
     });

test('Real Time Validation Of Invalid Email Format', async ({ page }) => {
      await page.locator('#gender-female').check();
      await page.locator('#FirstName').fill('Wafaa');
      await page.locator('#LastName').fill('Mohamed');
      const email = `wafaa${Date.now()}@test`;
      await page.locator('#Email').fill(email);
      await page.locator('#Password').fill('123456');
      await page.locator('#ConfirmPassword').fill("123456");
      await page.locator('#register-button').click();
      await expect(page.getByText('* Wrong email')).toBeVisible();
      });

test('Registration Using a Short Password', async ({ page }) => {
      await page.locator('#gender-female').check();
      await page.locator('#FirstName').fill('Wafaa');
      await page.locator('#LastName').fill('Mohamed');
      const email = `wafaa${Date.now()}@test.com`;
      await page.locator('#Email').fill(email);
      await page.locator('#Password').fill('1234');
      await page.locator('#ConfirmPassword').fill("1234");
      await page.locator('#register-button').click();
      await expect(page.getByText(' * The password should have at least 6 characters.')).toBeVisible();
      });
test('Registration Using an Already Registered Email', async ({ page }) => {
      await page.locator('#gender-female').check();
      await page.locator('#FirstName').fill('Wafaa');
      await page.locator('#LastName').fill('Mohamed');
      const email = `wafaa${Date.now()}@test.com`;
      await page.locator('#Email').fill(email);
      await page.locator('#Password').fill('123456');
      await page.locator('#ConfirmPassword').fill("123456");
      await page.locator('#register-button').click();
      await expect(page.getByText('Your registration completed')).toBeVisible();
      await page.getByRole('link', { name: 'Log out' }).click();
      await expect(page).toHaveTitle(/Demo Web Shop/);
      await page.getByRole('link', { name: 'Register' }).click();
      await page.locator('#gender-female').check();
      await page.locator('#FirstName').fill('Wafaa');
      await page.locator('#LastName').fill('Mohamed');
      await page.locator('#Email').fill(email);
      await page.locator('#Password').fill('123456');
      await page.locator('#ConfirmPassword').fill("123456");
      await page.locator('#register-button').click();
      await expect(page.getByText('The specified email already exists ')).toBeVisible();
  });