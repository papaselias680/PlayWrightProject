package Pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class HomePage {

    Page page ;

    private String welcomeText = "h2[contains(.,'Welcome to Ndosi Online Automation Boot-Camp')]";
    private String learningMaterialsLocator = "button:has-text('Learning Materials')";
    private String seleniumPracticeButton = "button:has-text('Selenium Practice')";

    // Method to verify if the welcome text is visible
    public boolean verifyWelcomeTextIsVisible() {
        page.waitForSelector(welcomeText);
        return  page.isVisible(welcomeText);
    }

    public boolean isHomePageLoaded() {
        // Check if the welcome text is visible
        return verifyWelcomeTextIsVisible();
    }

    public HomePage(Page page) {
        // Navigate to the home page
        this.page = page;


    }
    public HomePage clickLearningMaterials() {
        // Click on the Learning Materials button


        page.click(learningMaterialsLocator);

        return new HomePage(page);
    }

    public void clickSeleniumPractice() {
        // Click on the Selenium Practice button
        page.click(seleniumPracticeButton);
    }




}
