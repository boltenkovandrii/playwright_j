package com.prestashop.test.pages.backoffice;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.prestashop.test.base.AllureArtifacts;
import com.prestashop.test.data.Texts;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class LoginPage extends BaseBackofficePage {

    private final Locator loginForm;
    private final Locator logo;
    private final Locator emailInput;
    private final Locator passwordInput;
    private final Locator submitButton;
    private final Locator stayLoggedInCheckbox;
    private final Locator forgotPasswordLink;
    private final Locator backToPrestaShopLink;
    private final Locator error;

    public LoginPage(Page page) {
        super(page, "en");
        loginForm = page.locator("#login_form");
        logo = page.locator("#logo");
        emailInput = page.locator("#email");
        passwordInput = page.locator("#passwd");
        submitButton = page.locator("#submit_login");
        stayLoggedInCheckbox = page.locator("#stay_logged_in");
        forgotPasswordLink = page.locator("#forgot-password-link");
        backToPrestaShopLink = page.locator("a.login-back");
        error = page.locator("#error");
    }

    public LoginPage open() {
        return open("");
    }

    public LoginPage open(String path) {
        page.navigate(baseUrl() + "/admin-dev/" + path);
        return verifyLoaded();
    }

    @Override
    public LoginPage verifyLoaded() {
        super.verifyLoaded();
        assertThat(loginForm).isVisible();
        return this;
    }

    public LoginPage checkStructure() {
        AllureArtifacts.screenshot(page, "Checking back office login page structure");
        assertThat(logo).isVisible();
        assertThat(emailInput).isVisible();
        assertThat(passwordInput).isVisible();
        assertThat(submitButton).isVisible();
        assertThat(stayLoggedInCheckbox).isVisible();
        assertThat(forgotPasswordLink).isVisible();
        assertThat(backToPrestaShopLink).isVisible();
        return this;
    }

    public LoginPage submitEmpty() {
        AllureArtifacts.screenshot(page, "Submitting empty back office login form");
        submitButton.click();
        return this;
    }

    public LoginPage loginExpectingError(String email, String password) {
        AllureArtifacts.screenshot(page, "Submitting back office login with email: " + email);
        emailInput.fill(email);
        passwordInput.fill(password);
        passwordInput.press("Enter");
        assertThat(error).isVisible();
        return this;
    }

    public DashboardPage login(String email, String password) {
        return login(email, password, "en");
    }

    public DashboardPage login(String email, String password, String locale) {
        AllureArtifacts.screenshot(page, "Logging in to back office as " + email);
        emailInput.fill(email);
        passwordInput.fill(password);
        passwordInput.press("Enter");
        page.waitForURL("**/admin-dev/index.php?controller=AdminDashboard*");
        return new DashboardPage(page, locale).verifyLoaded();
    }

    public LoginPage verifyFieldRequiredError() {
        assertThat(page.getByText(Texts.get(locale, "thisFieldRequired")).first()).isVisible();
        return this;
    }

    public LoginPage verifyErrorMessage() {
        assertThat(error).isVisible();
        assertThat(error).containsText(Texts.get(locale, "employeeLoginError"));
        return this;
    }
}
