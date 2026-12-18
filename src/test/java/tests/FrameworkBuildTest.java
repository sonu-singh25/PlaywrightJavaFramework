package tests;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;
import org.testng.annotations.Test;
import pages.*;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class FrameworkBuildTest extends TestBase {

    String eventTitle="Playwright Framework Test";
    @Test(description = "Create Event -Book that event and verify if its booked")
    public void DemoTest() throws InterruptedException {

        LoginPage loginPage=new LoginPage(page,base_url);
        DashboardPage dashboardPage=loginPage.loginToApplication();
        dashboardPage.waitForEventsToLoad();

        AdminEventsPage adminEventsPage=new AdminEventsPage(page);
        adminEventsPage.gotTo();
        // Step -1 Create Event from Admin page
        adminEventsPage.createEvent(
                eventTitle,
                "Playwright test event",
                "Concert",
                "Test City",
                "2026-12-18T07:25",
                "100",
                "50");

        // Step -2 Find newly created event in the events page

        EventsPage eventsPage=new EventsPage(page);
        eventsPage.goTo();
        Locator targetCard=eventsPage.findEventCard(eventTitle);
        int seatsNumBeforeBooking=eventsPage.getSeatsCount(targetCard);
        BookingFormPage bookingFormPage=eventsPage.proceedToBookingEvent(targetCard);
        bookingFormPage.fillAndConfirm("Test Student",
                "test.student@example.com",
                "9876543210"
        );
    }
}
