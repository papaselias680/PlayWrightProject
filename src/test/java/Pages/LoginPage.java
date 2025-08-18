package Pages;

import Utils.ReadFromExcel;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

import java.io.IOException;

public class LoginPage  {

    Page page;
    // Read username from Excel file
    ReadFromExcel reader = new ReadFromExcel();
    String username = reader.username;
    String password = reader.password;

     public LoginPage() throws IOException {
            this.page = page;

     }

     public void enterCredentials() {
         // Fill in the username and password fields
         page.fill("#user-name", username);
         page.fill("#password", password);

     }

     public void clickLoginButton() {
         Locator loginButton = page.locator("#submit-btn");
         // Wait for the login button to be visible before clicking
         loginButton.click();
     }
}
