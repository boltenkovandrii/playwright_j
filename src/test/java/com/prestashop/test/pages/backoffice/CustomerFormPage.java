package com.prestashop.test.pages.backoffice;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.prestashop.test.base.AllureArtifacts;
import com.prestashop.test.data.Texts;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static com.microsoft.playwright.options.AriaRole.BUTTON;
import static com.microsoft.playwright.options.AriaRole.RADIO;
import static java.util.regex.Pattern.compile;

public class CustomerFormPage extends BaseBackofficePage {

    private final Locator form;
    private final Locator firstName;
    private final Locator lastName;
    private final Locator email;
    private final Locator password;
    private final Locator saveButton;

    public CustomerFormPage(Page page, String locale) {
        super(page, locale);
        form = page.locator("form[name='customer']");
        firstName = page.locator("#customer_first_name");
        lastName = page.locator("#customer_last_name");
        email = page.locator("#customer_email");
        password = page.locator("#customer_password");
        saveButton = form.getByRole(BUTTON, new Locator.GetByRoleOptions().setName(Texts.get(this.locale, "save")));
    }

    @Override
    public CustomerFormPage verifyLoaded() {
        super.verifyLoaded();
        assertThat(form).isVisible();
        assertThat(firstName).isVisible();
        return this;
    }

    public CustomerFormPage selectSocialTitle(String title) {
        AllureArtifacts.screenshot(page, "Selecting social title: " + title);
        form.getByRole(RADIO, new Locator.GetByRoleOptions().setName(title)).check();
        return this;
    }

    public CustomerFormPage fillRequiredFields(String first, String last, String mail, String pass) {
        AllureArtifacts.screenshot(page, "Filling required customer fields for " + mail);
        firstName.fill(first);
        lastName.fill(last);
        email.fill(mail);
        password.fill(pass);
        return this;
    }

    public CustomerFormPage setLastName(String value) {
        AllureArtifacts.screenshot(page, "Setting customer last name: " + value);
        lastName.fill(value);
        return this;
    }

    public CustomerFormPage setEmail(String value) {
        AllureArtifacts.screenshot(page, "Setting customer email: " + value);
        email.fill(value);
        return this;
    }

    public String getFirstName() {
        return firstName.inputValue();
    }

    public String getLastName() {
        return lastName.inputValue();
    }

    public CustomerFormPage submitEmptyExpectingBlocked() {
        AllureArtifacts.screenshot(page, "Submitting empty customer form");
        saveButton.click();
        assertThat(page).hasURL(compile(".*/sell/customers/new.*"));
        assertThat(page.locator("#customer_first_name:invalid")).isVisible();
        return this;
    }

    public CustomerFormPage submitInvalidEmailExpectingBlocked() {
        AllureArtifacts.screenshot(page, "Submitting customer form with an invalid email");
        saveButton.click();
        assertThat(page).hasURL(compile(".*/sell/customers/new.*"));
        assertThat(page.locator("#customer_email:invalid")).isVisible();
        return this;
    }

    public CustomersPage save() {
        AllureArtifacts.screenshot(page, "Saving customer");
        saveButton.click();
        return new CustomersPage(page, locale).verifyLoaded();
    }
}
