package tests;

import com.microsoft.playwright.Locator;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.*;
import utils.DataProviderUtil;

import java.io.IOException;
import java.util.HashMap;

public class FrameworkBuildDataDrivenTest extends TestBase {

    @DataProvider(name="eventBookingData")
    public Object[][] getData() throws IOException {
        return DataProviderUtil.getJsonDataToMap("/src/test/resources/eventBookingData.json");
    }

    @Test(dataProvider = "eventBookingData", groups = {"smoke"}, description = "Create Event -Book that event and verify if its booked")
    public void DemoTest(HashMap<String,String> data) throws InterruptedException {

        LoginPage loginPage=new LoginPage(page,base_url);
        DashboardPage dashboardPage=loginPage.loginToApplication();
        dashboardPage.waitForEventsToLoad();

        AdminEventsPage adminEventsPage=new AdminEventsPage(page);
        adminEventsPage.gotTo();
        // Step -1 Create Event from Admin page
        adminEventsPage.createEvent(
                data.get("titlePrefix"),
                data.get("description"),
                data.get("city"),
                data.get("venue"),
                data.get("dateTime"),
                data.get("price"),
                data.get("totalSeats"));

        // Step -2 Find newly created event in the events page

        EventsPage eventsPage=new EventsPage(page);
        eventsPage.goTo();
        Locator targetCard=eventsPage.findEventCard( data.get("titlePrefix"));
        int seatsNumBeforeBooking=eventsPage.getSeatsCount(targetCard);
        BookingFormPage bookingFormPage=eventsPage.proceedToBookingEvent(targetCard);
        bookingFormPage.fillAndConfirm(data.get("fullName"),
                data.get("email"),
                data.get("phone")
        );
    }
}
