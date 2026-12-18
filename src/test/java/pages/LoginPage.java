package pages;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class LoginPage {

    Page page;
    String base_url;

    private static final String EMAIL_PLACEHOLDER = "you@email.com";
    private static final String PASSWORD_LABEL    = "Password";
    private static final String SIGN_IN_BUTTON    = "Sign in";

    public LoginPage(Page page, String baseURL) {
            this.page=page;
            this.base_url=baseURL;
    }

    public DashboardPage loginToApplication() {

        page.navigate(base_url);
        System.out.println("Title is : " + page.title());
        assertThat(page).hasTitle("EventHub — Discover & Book Events");
        page.getByPlaceholder(EMAIL_PLACEHOLDER).fill("sonu.aryan25@gmail.com");
        page.getByLabel(PASSWORD_LABEL).fill("Abcd1234#");
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(SIGN_IN_BUTTON)).click();
        return new DashboardPage(page);
    }
}
