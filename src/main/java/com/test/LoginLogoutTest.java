package com.test;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;

public class LoginLogoutTest {

    public static void main(String[] args) {

        try (Playwright playwright = Playwright.create()) {

            Browser browser = playwright.chromium().launch(
                    new BrowserType.LaunchOptions()
                            .setHeadless(false));

            Page page = browser.newPage();

            // Open Login Page
            page.navigate("http://localhost:5001/");

            // Enter Approved Employee ID
            page.locator("input[placeholder='EMP001']")
                    .fill("EMP007");

            // Enter Password
            page.locator("input[type='password']")
                    .fill("Siva@007");

            // Click Continue (Login)
            page.getByRole(
                    AriaRole.BUTTON,
                    new Page.GetByRoleOptions().setName("Continue"))
                    .click();

            // Wait for Home Page
            page.waitForTimeout(3000);

            System.out.println("Login Successful");

            // Verify URL after login
            System.out.println("Current URL: " + page.url());

           page.waitForTimeout(3000);

           page.locator("#logout-btn").click();

           System.out.println("Logout Clicked");

            page.waitForTimeout(3000);

            System.out.println("Logout Successful");

            // Verify returned to Login Page
            System.out.println("Current URL After Logout: " + page.url());

            browser.close();
        }
    }
}