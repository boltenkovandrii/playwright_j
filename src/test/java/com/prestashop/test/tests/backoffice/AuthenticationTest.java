package com.prestashop.test.tests.backoffice;

import static com.prestashop.test.data.TestData.DEMO_BACKOFFICE_EMAIL;
import static com.prestashop.test.data.TestData.DEMO_BACKOFFICE_PASSWORD;

import java.util.UUID;

import com.microsoft.playwright.Page;
import com.prestashop.test.base.BaseTest;
import com.prestashop.test.pages.backoffice.BaseBackofficePage;
import com.prestashop.test.pages.backoffice.DashboardPage;
import com.prestashop.test.pages.backoffice.LoginPage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

@Tag("regression")
@DisplayName("PrestaShop back office - Authentication")
class AuthenticationTest extends BaseTest {

    @Test
    @DisplayName("BO-AUTH-01 - Back office login page structure.")
    void loginPageStructure(Page page) {
        new LoginPage(page).open().checkStructure();
    }

    @Test
    @DisplayName("BO-AUTH-02 - Back office login validation.")
    @SuppressWarnings("checkstyle:MagicNumber")
    void loginValidation(Page page) {
        // Submitting empty fields shows validation feedback.
        LoginPage login = new LoginPage(page).open();
        login.submitEmpty().verifyFieldRequiredError();

        // A non-existent email is rejected with an authentication error.
        String nonExistentEmail = "qa_scenario_bo_auth_" + UUID.randomUUID().toString().substring(0, 8) + "@example.com";
        login = new LoginPage(page).open();
        login.loginExpectingError(nonExistentEmail, "wrongpass").verifyErrorMessage();

        // The correct email with a wrong password is rejected with an authentication error.
        login = new LoginPage(page).open();
        login.loginExpectingError(DEMO_BACKOFFICE_EMAIL, "wrongpass").verifyErrorMessage();

        // Valid credentials log in successfully and redirect to the Dashboard.
        login = new LoginPage(page).open();
        DashboardPage dashboard = login.login(DEMO_BACKOFFICE_EMAIL, DEMO_BACKOFFICE_PASSWORD).withLocale("en");
        dashboard.verifyLoaded();
    }

    @Test
    @DisplayName("BO-AUTH-03 - Back office logout.")
    void logout(Page page) {
        LoginPage login = new LoginPage(page).open();
        DashboardPage dashboard = login.login(DEMO_BACKOFFICE_EMAIL, DEMO_BACKOFFICE_PASSWORD).withLocale("en");
        dashboard.verifyLoaded();

        LoginPage afterLogout = dashboard.signOut();
        afterLogout.verifyLoaded();

        // Navigating directly to a protected back office URL redirects to the login page.
        new BaseBackofficePage(page, "en").open("index.php?controller=AdminCustomers");
        new LoginPage(page).verifyLoaded();
    }
}
