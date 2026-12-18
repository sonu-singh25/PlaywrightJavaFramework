package tests;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.nio.file.Paths;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class UIValidationsContinuedTest {

    Playwright playwright;
    Browser browser;
    Page page;
    Page newPage;
    BrowserContext context;

    @BeforeMethod
    public void setUp() {

        playwright = Playwright.create();
        Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        context = browser.newContext(); // Operate on first browser instance at the same time
        page = context.newPage();
        //BrowserContext context2=browser.newContext(); // Operates on second browser instance
        //browser.newPage();
        page.setDefaultTimeout(5000);
        page.navigate("https://rahulshettyacademy.com/AutomationPractice/");
    }

    @Test
    public void popUpValidations() {

        assertThat(page.getByPlaceholder("Hide/Show Example")).isVisible();
        page.locator("#hide-textbox").click();
        assertThat(page.getByPlaceholder("Hide/Show Example")).isHidden();

        //Handling Dialog/Alert
        page.onDialog(dialog -> dialog.accept());
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Alert")).click();

        //Mouse Hover

        page.getByRole(AriaRole.BUTTON,new Page.GetByRoleOptions().setName("Mouse Hover")).hover();
        page.waitForTimeout(2000);
        //page.getByRole(AriaRole.LINK,new Page.GetByRoleOptions().setName("Top")).click();

        //Handling a Frame inside a web page
        FrameLocator frameLocator=page.frameLocator("#courses-iframe");
        frameLocator.getByRole(AriaRole.LINK, new FrameLocator.GetByRoleOptions().setName("Learning Paths")).click();
        String text=frameLocator.locator(".inner-box h1").innerText();
        System.out.println(text);
    }

    @Test
    public void screenShotTest(){

        page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get("image.png")));
        Locator displayEditBox=page.getByPlaceholder("Hide/Show Example");
        displayEditBox.screenshot(new Locator.ScreenshotOptions().setPath(Paths.get("locator.png")));

    }
}
