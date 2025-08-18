package Basics;

import Utils.ReadFromExcel;
import com.microsoft.playwright.*;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class LaunchBrowser {

@Test
// This method launches a Chromium browser, navigates to a login page, fills in the credentials from an Excel file, and verifies the login.
    public void launchChromium() {


        try (Playwright playwright = Playwright.create()) {
            // Launch a browser instance
            Browser browser;// = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));

            // Launch Microsoft Edge browser in non-headless mode
            browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setChannel("msedge").setHeadless(false));



            // Read username from Excel file
            ReadFromExcel reader = new ReadFromExcel();
            String username = reader.username;
            String password = reader.password;


            BrowserContext context = browser.newContext();

            // Open a new page (Child)
            Page page = context.newPage();

            // Navigate to a URL
            page.navigate("https://www.saucedemo.com/");
            // Fill in the username and password fields
            page.fill("#user-name", username);
            page.fill("#password", password);
            Thread.sleep(5000);
            //page.click("#login-button");

            Locator loginButton = page.locator("#login-button");
            // Wait for the login button to be visible before clicking
            loginButton.click();


            //Verify the title of the page

            String productsTitle = page.textContent(".title");
            Assertions.assertEquals("Products", productsTitle, "Login failed: Products page not displayed.");

            Thread.sleep(5000);

            // Close the browser
            browser.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
