package com.prestashop.test.pages.backoffice.customers;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.prestashop.test.base.AllureArtifacts;
import com.prestashop.test.data.Texts;
import com.prestashop.test.pages.BasePage;
import com.prestashop.test.pages.backoffice.BaseBackofficePage;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static com.microsoft.playwright.options.AriaRole.BUTTON;
import static com.microsoft.playwright.options.AriaRole.COMBOBOX;
import static com.microsoft.playwright.options.AriaRole.HEADING;
import static com.microsoft.playwright.options.AriaRole.LINK;
import static com.microsoft.playwright.options.AriaRole.RADIO;
import static java.util.regex.Pattern.compile;
import static com.microsoft.playwright.options.WaitForSelectorState.HIDDEN;

public class CustomerFormPage extends BaseBackofficePage {

    private static final int CUSTOMER_FORM_COMBOBOX_COUNT = 4;

    private final Locator form;
    private final Locator firstName;
    private final Locator lastName;
    private final Locator email;
    private final Locator password;
    private final Locator emailLabel;
    private final Locator passwordLabel;
    private final Locator saveButton;
    private final Locator heading;
    private final Locator customerSectionHeading;
    private final Locator helpLink;
    private final Locator floatingActionsButton;
    private final Locator floatingActionsMenu;
    private final Locator mrOption;
    private final Locator mrsOption;
    private final Locator birthdayLabel;
    private final Locator enabledLabel;
    private final Locator enabledNo;
    private final Locator enabledYes;
    private final Locator partnerOffersLabel;
    private final Locator partnerOffersNo;
    private final Locator partnerOffersYes;
    private final Locator defaultGroupLabel;
    private final Locator defaultGroupField;
    private final Locator cancelLink;

    public CustomerFormPage(Page page, String locale) {
        super(page, locale);
        form = page.locator("form[name='customer']");
        firstName = page.locator("#customer_first_name");
        lastName = page.locator("#customer_last_name");
        email = page.locator("#customer_email");
        password = page.locator("#customer_password");
        emailLabel = form.locator("label[for='customer_email']");
        passwordLabel = form.locator("label[for='customer_password']");
        saveButton = form.getByRole(BUTTON, new Locator.GetByRoleOptions().setName(Texts.get(this.locale, "save")));
        heading = page.getByRole(HEADING, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "creatingNewCustomer")).setLevel(1));
        customerSectionHeading = page.getByRole(HEADING, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "customer")).setLevel(3));
        helpLink = page.getByRole(LINK, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "help")).setExact(true));
        floatingActionsButton = page.locator("div.btn-floating > button");
        floatingActionsMenu = page.locator("div.btn-floating-container");
        mrOption = form.getByRole(RADIO, new Locator.GetByRoleOptions().setName(Texts.get(this.locale, "mr")).setExact(true));
        mrsOption = form.getByRole(RADIO, new Locator.GetByRoleOptions().setName(Texts.get(this.locale, "mrs")).setExact(true));
        birthdayLabel = page.getByText(Texts.get(this.locale, "birthday"), new Page.GetByTextOptions().setExact(true));
        enabledLabel = page.getByText(Texts.get(this.locale, "enabled"), new Page.GetByTextOptions().setExact(true));
        enabledNo = form.locator("#customer_is_enabled_0");
        enabledYes = form.locator("#customer_is_enabled_1");
        partnerOffersLabel = page.getByText(Texts.get(this.locale, "partnerOffers"), new Page.GetByTextOptions().setExact(true));
        partnerOffersNo = form.locator("#customer_is_partner_offers_subscribed_0");
        partnerOffersYes = form.locator("#customer_is_partner_offers_subscribed_1");
        defaultGroupLabel = page.getByText(Texts.get(this.locale, "defaultCustomerGroup"), new Page.GetByTextOptions().setExact(true));
        defaultGroupField = page.getByRole(COMBOBOX, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "customer")));
        cancelLink = form.getByRole(LINK, new Locator.GetByRoleOptions().setName(Texts.get(this.locale, "cancel")).setExact(true));
    }

    @Override
    public CustomerFormPage verifyLoaded() {
        super.verifyLoaded();
        assertThat(form).isVisible();
        assertThat(firstName).isVisible();
        return this;
    }

    public CustomerFormPage checkStructure() {
        AllureArtifacts.screenshot(page, "Checking new customer form structure");
        assertThat(heading).isVisible();
        assertThat(customerSectionHeading).isVisible();
        verifyResponsiveHelpAction();
        assertThat(mrOption).isVisible();
        assertThat(mrsOption).isVisible();
        assertThat(firstName).isVisible();
        assertThat(firstName).hasAttribute("required", "required");
        assertThat(lastName).isVisible();
        assertThat(lastName).hasAttribute("required", "required");
        assertThat(email).isVisible();
        assertThat(email).hasAttribute("required", "required");
        assertThat(emailLabel).containsText(Texts.get(locale, "email"));
        assertThat(password).isVisible();
        assertThat(password).hasAttribute("required", "required");
        assertThat(passwordLabel).containsText(Texts.get(locale, "password"));
        assertThat(birthdayLabel).isVisible();
        assertThat(form.getByRole(COMBOBOX)).hasCount(CUSTOMER_FORM_COMBOBOX_COUNT);
        assertThat(enabledLabel).isVisible();
        assertThat(enabledNo).isVisible();
        assertThat(enabledYes).isChecked();
        assertThat(partnerOffersLabel).isVisible();
        assertThat(partnerOffersNo).isChecked();
        assertThat(partnerOffersYes).isVisible();
        assertThat(defaultGroupLabel).isVisible();
        assertThat(defaultGroupField).isVisible();
        assertThat(cancelLink).isVisible();
        assertThat(saveButton).isVisible();
        return this;
    }

    private void verifyResponsiveHelpAction() {
        if (page.viewportSize() == null || page.viewportSize().width >= BasePage.BOOTSTRAP_MD) {
            assertThat(helpLink).isVisible();
        } else {
            AllureArtifacts.screenshot(page, "Opening floating customer form Help action");
            floatingActionsButton.click();
            assertThat(floatingActionsMenu).containsClass("show");
            assertThat(helpLink).isVisible();
            AllureArtifacts.screenshot(page, "Closing floating customer form Help action");
            floatingActionsButton.click();
            floatingActionsMenu.waitFor(new Locator.WaitForOptions().setState(HIDDEN));
        }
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
