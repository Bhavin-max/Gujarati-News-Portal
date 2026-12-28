
const { test, expect } = require('@playwright/test');

test.beforeEach(async ({ page }) => {
    await page.goto('http://localhost:8080/');
});

test('Website should open successfully', async ({ page }) => {
    await expect(
        page.getByRole('heading', { name: 'ગુજરાતી ન્યૂઝ પોર્ટલ' })
    ).toBeVisible();
});

test('Gujarat category should work', async ({ page }) => {
    await page.getByRole('button', { name: 'Gujarat' }).click();

    await expect(
        page.getByRole('heading', { name: 'Gujarat News' })
    ).toBeVisible();

    await expect(
        page.getByRole('heading', { name: 'Sports News' })
    ).toBeHidden();
});

test('Search should find Vadodara news', async ({ page }) => {
    await page.locator('#searchInput').fill('Vadodara');

    await expect(
        page.getByRole('heading', {
            name: 'Vadodara Development Project'
        })
    ).toBeVisible();

    await expect(
        page.getByRole('heading', { name: 'Sports News' })
    ).toBeHidden();
});

test('Read More button should work', async ({ page }) => {
    await page.getByRole('button', { name: 'Read More' }).first().click();

    await expect(
        page.locator('#details1')
    ).toBeVisible();
});
