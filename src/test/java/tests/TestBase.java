package tests;

import com.microsoft.playwright.*;
import com.microsoft.playwright.assertions.PlaywrightAssertions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.file.Paths;
import java.util.Properties;

public class TestBase {

    Playwright playwright;
    Browser browser;
    Page page;
    BrowserContext context;
    String base_url;

    @BeforeMethod(alwaysRun = true)
    public void setUp() throws IOException {

        Properties properties=new Properties();
        FileInputStream fs=new FileInputStream(new File(System.getProperty("user.dir")+"/src/test/resources/config.properties"));
        properties.load(fs);

        playwright = Playwright.create();
        String browser1=System.getProperty("browser")!=null? System.getProperty("browser"): properties.getProperty("browser");
        String envName=System.getProperty("env")!=null? System.getProperty("env"): properties.getProperty("env");
        if(browser1.equalsIgnoreCase("chrome")) {
            browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        }
        else if (browser1.equalsIgnoreCase("webkit")){
            browser=playwright.webkit().launch(new BrowserType.LaunchOptions().setHeadless(false));
        }
        else if (browser1.equalsIgnoreCase("firefox")){
            browser=playwright.firefox().launch(new BrowserType.LaunchOptions().setHeadless(false));
        }
        else {

            throw new IllegalArgumentException("Invalid browser: " + properties.getProperty("browser"));
        }

        context=browser.newContext();

        // ---------- Start tracing ----------
        // Records everything that happens in this context so a failed test can be replayed
        // step by step in the Trace Viewer.
        // Must start BEFORE the page is created so the whole test is recorded.
        context.tracing().start(new Tracing.StartOptions()
                .setScreenshots(true)   // screenshot after each action
                .setSnapshots(true)     // DOM snapshot of the page at each step
                .setSources(true));     // link each step to the line of test code that caused it

        page=context.newPage();
        page.setDefaultTimeout(8000);
        PlaywrightAssertions.setDefaultAssertionTimeout(7000);
        base_url=properties.getProperty(envName+".base_url");
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(){

        // Stop tracing and export it into a zip archive.
        context.tracing().stop(new Tracing.StopOptions()
                .setPath(Paths.get("trace.zip")));

    }
}
