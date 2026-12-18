package tests;

import com.microsoft.playwright.*;
import com.microsoft.playwright.assertions.PlaywrightAssertions;
import com.microsoft.playwright.options.AriaRole;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.nio.file.Paths;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class MockWebTest {

    Playwright playwright;
    Browser browser;
    Page page;
    BrowserContext context;

    @BeforeMethod
    public void setUp() {

        playwright = Playwright.create();
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        context = browser.newContext();

        page = context.newPage();
        page.navigate("https://eventhub.rahulshettyacademy.com/login");
        page.setDefaultTimeout(8000);
        PlaywrightAssertions.setDefaultAssertionTimeout(7000);
    }

    @Test(description = "Mock API Response Test")
    public void DemoTest() throws InterruptedException {

        page.getByPlaceholder("you@email.com").fill("sonu.aryan25@gmail.com");
        page.getByLabel("Password").fill("Abcd1234#");
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Sign in")).click();
        assertThat(page.getByRole(AriaRole.LINK,
                new Page.GetByRoleOptions().setName("Browse Events →"))).isVisible();

        page.route("**/api/events**",route -> route.fulfill(
           new Route.FulfillOptions().setPath(Paths.get("src/main/resources/mock_payload_6.json"))
        ));
        page.navigate("https://eventhub.rahulshettyacademy.com/events");
        page.waitForTimeout(30000);


    }
    @Test
    public void resumeTest(){

        page.getByPlaceholder("you@email.com").fill("sonu.aryan25@gmail.com");
        page.getByLabel("Password").fill("Abcd1234#");
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Sign in")).click();
        assertThat(page.getByRole(AriaRole.LINK,
                new Page.GetByRoleOptions().setName("Browse Events →"))).isVisible();

        page.navigate("https://eventhub.rahulshettyacademy.com/events");

        page.getByTestId("nav-bookings").click();

        page.route("**/api/events**",route -> route.resume(
                new Route.ResumeOptions()
                        .setUrl("https://eventhub.rahulshettyacademy.com/events/94123")
        ));

        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("View Details")).first().click();

    }
}
