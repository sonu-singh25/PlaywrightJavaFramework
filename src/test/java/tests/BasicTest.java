package tests;

import com.microsoft.playwright.*;
import com.microsoft.playwright.assertions.PlaywrightAssertions;
import com.microsoft.playwright.options.AriaRole;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.nio.file.Paths;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class BasicTest {

    Playwright playwright;
    Browser browser;
    Page page;
    BrowserContext context;

    @BeforeMethod
    public void setUp(){

        playwright=Playwright.create();
        browser=playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        //Browser browser=playwright.firefox().launch(new BrowserType.LaunchOptions().setHeadless(false));
        //Browser browser=playwright.webkit().launch(new BrowserType.LaunchOptions().setHeadless(false));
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
        page.navigate("https://eventhub.rahulshettyacademy.com/login");
        page.setDefaultTimeout(8000);
        PlaywrightAssertions.setDefaultAssertionTimeout(7000);

    }

    @Test(description = "Create Event -Book that event and verify if its booked")
    public void DemoTest() throws InterruptedException {

        System.out.println("Title is : "+page.title());
        assertThat(page).hasTitle("EventHub — Discover & Book Events");
        page.getByPlaceholder("you@email.com").fill("sonu.aryan25@gmail.com");
        page.getByLabel("Password").fill("Abcd1234#");
        page.getByRole(AriaRole.BUTTON,new Page.GetByRoleOptions().setName("Sign in")).click();
        assertThat(page.getByRole(AriaRole.LINK,
                new Page.GetByRoleOptions().setName("Browse Events →"))).isVisible();

        // Step -1 Create Event from Admin page

        page.navigate("https://eventhub.rahulshettyacademy.com/admin/events");
            page.locator("#event-title-input").fill("QA Summit Rahul Shetty",new Locator.FillOptions().setTimeout(12000));
        page.locator("textarea[placeholder^=\"Describe the event\"]")
                .fill("Rahul Shetty QA Meetups");
        page.getByLabel("Category").selectOption("Concert");
        page.getByLabel("City").fill("Test City");
        page.getByLabel("Venue").fill("Test Venue");
        page.getByLabel("Event Date & Time").fill("2026-12-18T07:25");
        page.getByLabel("Price ($)").fill("100");
        page.getByLabel("Total Seats").fill("50");
        page.locator("#add-event-btn").click(new Locator.ClickOptions().setTimeout(15000));
        assertThat(page.getByText("Event created!")).isVisible();



        // Step -2 Find newly created event in the events page
        page.locator("#nav-events").click();

        Locator  eventCards= page.locator("#event-card");
        System.out.println(eventCards.count());
        System.out.println(eventCards.first());

        Locator targetCard=eventCards.filter(new Locator.FilterOptions().setHasText("QA Summit Rahul Shetty"));
        assertThat(targetCard).isVisible();

        String seatsText=targetCard.getByText("seats").innerText();
        targetCard.getByTestId("book-now-btn").click();
        page.getByLabel("Full Name").fill("Sonu Singh");
        page.getByLabel("Email").fill("sonu.aryan25@gmail.com");
        page.getByLabel("Phone Number").fill("+91 9876543210");
        Thread.sleep(2000);
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Confirm Booking")).click();
         Thread.sleep(2000);

         //Yes, it's case-insensitive. When you pass a plain string to getByText(), it matches like this:
        //Case-insensitive: "Your Tickets Are Reserved." matches
        //Substring: "Success! Your tickets are reserved." matches
        //Whitespace is normalized: extra spaces and line breaks are ignored

        assertThat(page.getByText("Your tickets are reserved.")).isVisible();
        String bookingReference=page.locator(".booking-ref").innerText();
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("View My Bookings")).click();
        Thread.sleep(2000);
        page.getByText(bookingReference).isVisible();


        //Verify in Booking History

        Locator bookingCards=page.locator("#booking-card");
        Locator targetBookingCard= bookingCards.filter(new Locator.FilterOptions().setHasText(bookingReference));
        assertThat(targetBookingCard).isVisible();

        //Go to events page
        page.locator("#nav-events").click();

        Locator  eventCardsAfterBooking= page.locator("#event-card");
        System.out.println(eventCardsAfterBooking.count());
        System.out.println(eventCardsAfterBooking.first());

        Locator targetCardAfterBooking=eventCardsAfterBooking.filter(new Locator.FilterOptions().setHasText("QA Summit Rahul Shetty"));
        assertThat(targetCardAfterBooking).isVisible();
        Thread.sleep(2000);
        String seatsTextAfterBooking=targetCardAfterBooking.getByText("seats").innerText();
        Thread.sleep(2000);
        System.out.println("********");
        System.out.println(seatsText);
        System.out.println(seatsTextAfterBooking);
        System.out.println("********");
    }


    @AfterMethod
    public void tearDown(){

        // Stop tracing and export it into a zip archive.
        context.tracing().stop(new Tracing.StopOptions()
                .setPath(Paths.get("trace.zip")));
    }

}
