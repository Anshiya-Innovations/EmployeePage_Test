package com.test;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;

public class RegisterTest {

    public static void main(String[] args) {

        try (Playwright playwright = Playwright.create()) {

            Browser browser = playwright.chromium().launch(
                    new BrowserType.LaunchOptions().setHeadless(false));

            Page page = browser.newPage();

            // Open Login Page
            page.navigate("http://localhost:5001/");

            // Click Register Tab
            page.getByRole(
                    AriaRole.BUTTON,
                    new Page.GetByRoleOptions().setName("Register"))
                    .click();

            page.waitForTimeout(2000);

            // Fill Full Name
            page.locator("input[placeholder='John Doe']")
                    .fill("Raji");

            // Fill Employee ID
            page.locator("input[placeholder='EMP001']")
                    .fill("EMP008");

            // Fill Password
            page.locator("input[type='password']").nth(0)
                    .fill("Raji@008");

            // Fill Confirm Password
            page.locator("input[type='password']").nth(1)
                    .fill("Raji@008");

            // Click Continue
            page.getByRole(
                    AriaRole.BUTTON,
                    new Page.GetByRoleOptions().setName("Continue"))
                    .click();

            // Wait for Success Popup
            page.waitForTimeout(3000);

            System.out.println("Registration Completed Successfully");

            browser.close();
        }
    }
}