package pages;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class BookingFormPage {

    Page page;
    public BookingFormPage(Page page){
        this.page=page;
    }

    private static final String FULL_NAME_LABEL   = "Full Name";
    private static final String CUSTOMER_EMAIL_ID = "#customer-email";
    private static final String PHONE_PLACEHOLDER = "+91 98765 43210";

    public void fillAndConfirm(String fullName,String emailId,String phone){

        page.getByLabel(FULL_NAME_LABEL).fill(fullName);
        page.locator(CUSTOMER_EMAIL_ID).fill(emailId);
        page.getByPlaceholder(PHONE_PLACEHOLDER).fill(phone);
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Confirm Booking")).click();
        // #confirm-booking
        assertThat(page.getByText("Your tickets are reserved.")).isVisible();
    }

}
