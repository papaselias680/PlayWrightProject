package BrowserFactory;

import com.microsoft.playwright.*;

import java.awt.*;
import java.io.FileInputStream;
import java.util.Locale;
import java.util.Properties;

public class PlayWrightBrowserFactory {

    private Page page;

    Browser browser;
    BrowserContext browserContext;

    Properties prop;

    public void initializeBrowser(Properties prop) {
        // Get the browser type from properties
        String browserName = prop.getProperty("browser6").trim();

        // Initialize Playwright and browser instance
        Playwright playwright = Playwright.create();



        switch (browserName.toLowerCase()) {

            case "chromium":
                browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(Boolean.parseBoolean(prop.getProperty("headless"))));
                break;
            case "firefox":
                browser = playwright.firefox().launch(new BrowserType.LaunchOptions().setHeadless(Boolean.parseBoolean(prop.getProperty("headless"))));
                break;
            case "webkit":
                browser = playwright.webkit().launch(new BrowserType.LaunchOptions().setHeadless(Boolean.parseBoolean(prop.getProperty("headless"))));
                break;
            default:
                throw new IllegalArgumentException("Browser not supported: " + browserName);
        }// end switch

        // Set the viewport size to the screen size
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        browserContext = browser.newContext(new Browser.NewContextOptions()
                .setViewportSize((int) screenSize.getWidth(), (int) screenSize.getHeight()));

        browserContext = browser.newContext();
        page = browser.newContext().newPage();

        page.navigate(prop.getProperty("dev_url").trim());

    }

    // Method to get the current page
    public Page getPage() {
        return page;
    }

    // Method to get the browser instance
    public void closeBrowser() {
        if (browser != null) {
            browser.close();
        }
    }

    public Properties initializeProperties() {
        // Initialize properties from a configuration file
        prop = new Properties();
        try {

            FileInputStream file = new FileInputStream("src/test/resources/configs/config.properties.properties");
            prop = new Properties();
            prop.load(file);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return prop;
    }
    // Try fullscreen only for headed mode


}
