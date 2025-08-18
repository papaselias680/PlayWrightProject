package Base;

import BrowserFactory.PlayWrightBrowserFactory;
import Pages.HomePage;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.Tracing;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

import java.util.Properties;

public class BaseTests {

    protected Page page;
    protected HomePage homePage;

    PlayWrightBrowserFactory playWrightBrowserFactory;
    Properties prop;

    @BeforeTest
    public void setup() {

        playWrightBrowserFactory = new PlayWrightBrowserFactory();
        prop = playWrightBrowserFactory.initializeProperties();
        playWrightBrowserFactory.initializeBrowser(prop);
        page = playWrightBrowserFactory.getPage();
        homePage = new HomePage(page);

        page.context().tracing().start(new Tracing.StartOptions()
                .setScreenshots(true)
                .setSnapshots(true)
                .setSources(true));

    }

    @AfterTest
    public void tearDown() {
// Stop tracing and export trace
        page.context().tracing().stop(new Tracing.StopOptions()
                .setPath(java.nio.file.Paths.get("trace.zip")));
        if (page != null) {
            page.close();
        }

    }


}
