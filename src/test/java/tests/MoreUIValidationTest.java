package tests;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class MoreUIValidationTest {

    Playwright playwright;
    Browser browser;
    Page page;
    Page newPage;
    BrowserContext context;

    @BeforeMethod
    public void setUp(){

        playwright=Playwright.create();
        Browser browser=playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        context=browser.newContext(); // Operate on first browser instance at the same time
        page=context.newPage();
        //BrowserContext context2=browser.newContext(); // Operates on second browser instance
        //browser.newPage();
        page.navigate("https://rahulshettyacademy.com/loginpagePractise/");
    }
    @Test
    public void ChildWindowHandle() {
        Locator blinkingTexts=page.locator(".blinkingText");
        newPage=context.waitForPage(() -> blinkingTexts.first().click());
        newPage.waitForLoadState();

        String entireText=newPage.locator(".red").textContent();
        String emailId=entireText.split("at")[1].split(" ")[1];
        //System.out.println(emailId);
        page.getByLabel("Username:").fill(emailId);
        String enteredEmailId=page.getByLabel("Username:").inputValue();
        System.out.println(enteredEmailId);
        page.waitForTimeout(5000);
        //System.out.println(text);
    }

    @Test
    public void UIControls(){

        //This will work only when that radio button has "type=radio"
        Locator radioButtonUser=page.getByRole(AriaRole.RADIO,new Page.GetByRoleOptions().setName("User"));
        radioButtonUser.click();

        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Okay")).click();

        //Check if radio button is selected or not
        Assert.assertTrue(radioButtonUser.isChecked());

        //This will work only if that element has "type=checkbox"
        //.click() is also valid
        //page.getByRole(AriaRole.CHECKBOX, new Page.GetByRoleOptions().setName("I Agree to the terms and conditions")).click();
        Locator checkBoxTerms=page.getByRole(AriaRole.CHECKBOX, new Page.GetByRoleOptions().setName("I Agree to the terms and conditions"));
        checkBoxTerms.check();
        Assert.assertTrue(checkBoxTerms.isChecked());

        //Handling DropDowns
        page.getByRole(AriaRole.COMBOBOX).selectOption("Consultant");




    }
}
