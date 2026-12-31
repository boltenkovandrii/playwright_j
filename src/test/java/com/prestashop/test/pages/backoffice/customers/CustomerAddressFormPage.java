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
import static com.microsoft.playwright.options.AriaRole.TEXTBOX;
import static com.microsoft.playwright.options.WaitForSelectorState.HIDDEN;
import static java.util.regex.Pattern.compile;

public class CustomerAddressFormPage extends BaseBackofficePage {

    private final Locator addressForm;
    private final Locator heading;
    private final Locator customerEmail;
    private final Locator addressAlias;
    private final Locator addressAliasLabel;
    private final Locator firstName;
    private final Locator firstNameLabel;
    private final Locator lastName;
    private final Locator lastNameLabel;
    private final Locator address;
    private final Locator addressLabel;
    private final Locator postalCode;
    private final Locator postalCodeLabel;
    private final Locator city;
    private final Locator cityLabel;
    private final Locator country;
    private final Locator countryLabel;
    private final Locator identificationNumber;
    private final Locator identificationNumberLabel;
    private final Locator vatNumber;
    private final Locator vatNumberLabel;
    private final Locator address2;
    private final Locator address2Label;
    private final Locator helpLink;
    private final Locator floatingActionsButton;
    private final Locator floatingActionsMenu;
    private final Locator addressesSectionLabel;
    private final Locator cancelLink;
    private final Locator saveButton;

    public CustomerAddressFormPage(Page page, String locale) {
        super(page, locale);
        heading = page.getByRole(HEADING, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "addresses")).setLevel(1));
        customerEmail = page.getByRole(TEXTBOX, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "customerEmail")));
        addressForm = page.locator("form").filter(new Locator.FilterOptions().setHas(customerEmail));
        addressesSectionLabel = addressForm.getByText(Texts.get(this.locale, "addresses"));
        addressAliasLabel = addressForm.locator("label[for='customer_address_alias']");
        firstNameLabel = addressForm.locator("label[for='customer_address_first_name']");
        lastNameLabel = addressForm.locator("label[for='customer_address_last_name']");
        addressLabel = addressForm.locator("label[for='customer_address_address1']");
        postalCodeLabel = addressForm.locator("label[for='customer_address_postcode']");
        cityLabel = addressForm.locator("label[for='customer_address_city']");
        countryLabel = addressForm.locator("label[for='customer_address_id_country']");
        identificationNumberLabel = addressForm.locator("label[for='customer_address_dni']");
        vatNumberLabel = addressForm.locator("label[for='customer_address_vat_number']");
        address2Label = addressForm.locator("label[for='customer_address_address2']");
        addressAlias = addressForm.locator("#customer_address_alias");
        firstName = addressForm.locator("#customer_address_first_name");
        lastName = addressForm.locator("#customer_address_last_name");
        address = addressForm.locator("#customer_address_address1");
        postalCode = addressForm.locator("#customer_address_postcode");
        city = addressForm.locator("#customer_address_city");
        country = addressForm.getByRole(COMBOBOX);
        identificationNumber = addressForm.locator("#customer_address_dni");
        vatNumber = addressForm.locator("#customer_address_vat_number");
        address2 = addressForm.locator("#customer_address_address2");
        helpLink = page.getByRole(LINK, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "help")).setExact(true));
        floatingActionsButton = page.locator("div.btn-floating > button");
        floatingActionsMenu = page.locator("div.btn-floating-container");
        cancelLink = addressForm.getByRole(LINK, new Locator.GetByRoleOptions().setName(Texts.get(this.locale, "cancel")).setExact(true));
        saveButton = addressForm.getByRole(BUTTON, new Locator.GetByRoleOptions().setName(Texts.get(this.locale, "save")).setExact(true));
    }

    @Override
    public CustomerAddressFormPage verifyLoaded() {
        super.verifyLoaded();
        assertThat(page).hasURL(compile(".*/sell/addresses/new.*"));
        assertThat(heading).isVisible();
        return this;
    }

    public CustomerAddressFormPage checkStructure() {
        AllureArtifacts.screenshot(page, "Checking new address form structure");
        assertThat(heading).isVisible();
        verifyResponsiveHelpAction();
        assertThat(addressesSectionLabel).isVisible();
        assertThat(customerEmail).isVisible();
        assertThat(customerEmail).hasAttribute("required", "required");
        assertThat(addressAlias).isVisible();
        assertThat(addressAlias).hasAttribute("required", "required");
        assertThat(addressAliasLabel).containsText(Texts.get(locale, "addressAlias"));
        assertThat(firstName).isVisible();
        assertThat(firstName).hasAttribute("required", "required");
        assertThat(firstNameLabel).containsText(Texts.get(locale, "firstName"));
        assertThat(lastName).isVisible();
        assertThat(lastName).hasAttribute("required", "required");
        assertThat(lastNameLabel).containsText(Texts.get(locale, "lastName"));
        assertThat(address).isVisible();
        assertThat(address).hasAttribute("required", "required");
        assertThat(addressLabel).containsText(Texts.get(locale, "address"));
        assertThat(postalCode).isVisible();
        assertThat(postalCode).hasAttribute("required", "required");
        assertThat(postalCodeLabel).containsText(Texts.get(locale, "postalCode"));
        assertThat(city).isVisible();
        assertThat(city).hasAttribute("required", "required");
        assertThat(cityLabel).containsText(Texts.get(locale, "city"));
        assertThat(country).isVisible();
        assertThat(countryLabel).containsText("*");
        assertThat(identificationNumber).isVisible();
        assertThat(identificationNumberLabel).containsText(Texts.get(locale, "identificationNumber"));
        assertThat(vatNumber).isVisible();
        assertThat(vatNumberLabel).containsText(Texts.get(locale, "vatNumber"));
        assertThat(address2).isVisible();
        assertThat(address2Label).containsText(Texts.get(locale, "address2"));
        assertThat(cancelLink).isVisible();
        assertThat(saveButton).isVisible();
        return this;
    }

    private void verifyResponsiveHelpAction() {
        if (page.viewportSize() == null || page.viewportSize().width >= BasePage.BOOTSTRAP_MD) {
            assertThat(helpLink).isVisible();
        } else {
            AllureArtifacts.screenshot(page, "Opening floating address form Help action");
            floatingActionsButton.click();
            assertThat(floatingActionsMenu).containsClass("show");
            assertThat(helpLink).isVisible();
            AllureArtifacts.screenshot(page, "Closing floating address form Help action");
            floatingActionsButton.click();
            floatingActionsMenu.waitFor(new Locator.WaitForOptions().setState(HIDDEN));
        }
    }
}
