import { test, expect } from '@playwright/test';

test('Homepage should load successfully and display header navigation links', async ({ page }) => {
    await page.goto('https://demowebshop.tricentis.com/');

    await expect(page).toHaveTitle(/Demo Web Shop/);
    await expect(page.getByRole('link', { name: 'Register' })).toBeVisible();
    await expect(page.getByRole('link', { name: 'Log in' })).toBeVisible();
    await expect(page.getByRole('link', { name: 'Shopping cart (0)' })).toBeVisible();
    await expect(page.getByRole('link', { name: 'Wishlist (0)' })).toBeVisible();
});