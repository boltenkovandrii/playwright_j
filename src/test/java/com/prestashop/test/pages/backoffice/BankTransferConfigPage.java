package com.prestashop.test.pages.backoffice;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Response;
import com.prestashop.test.base.AllureArtifacts;
import com.prestashop.test.data.Texts;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static java.util.regex.Pattern.compile;

public class BankTransferConfigPage extends BaseBackofficePage {

    private final Locator form;
    private final Locator ownerField;
    private final Locator detailsField;
    private final Locator addressField;
    private final Locator saveButton;
    private final Locator settingsUpdatedNotification;

    public BankTransferConfigPage(Page page, String locale) {
        super(page, locale);
        form = page.locator("#module_form");
        ownerField = page.locator("#BANK_WIRE_OWNER");
        detailsField = page.locator("#BANK_WIRE_DETAILS");
        addressField = page.locator("#BANK_WIRE_ADDRESS");
        saveButton = page.locator("#module_form_submit_btn");
        settingsUpdatedNotification = page.locator("div.module_confirmation.alert-success")
                .filter(new Locator.FilterOptions().setHasText(Texts.get(this.locale, "moduleSettingsUpdated")));
    }

    @Override
    public BankTransferConfigPage verifyLoaded() {
        super.verifyLoaded();
        assertThat(page).hasURL(compile(".*configure=ps_wirepayment.*"));
        assertThat(form).isVisible();
        assertThat(ownerField).isVisible();
        return this;
    }

    public String accountOwner() {
        return ownerField.inputValue();
    }

    public String accountDetails() {
        return detailsField.inputValue();
    }

    public String bankAddress() {
        return addressField.inputValue();
    }

    public boolean hasAccountFields(String owner, String details, String address) {
        return owner.equals(accountOwner()) && details.equals(accountDetails()) && address.equals(bankAddress());
    }

    /**
     * Precondition check: the AUT rejects empty values for the three account fields, so they must hold a value before the test starts.
     */
    public BankTransferConfigPage verifyAccountFieldsNotEmpty() {
        AllureArtifacts.screenshot(page, "Checking Bank transfer account fields are not empty");
        assertThat(ownerField).not().hasValue("");
        assertThat(detailsField).not().hasValue("");
        assertThat(addressField).not().hasValue("");
        return this;
    }

    public BankTransferConfigPage setAccountFields(String owner, String details, String address) {
        AllureArtifacts.screenshot(page, "Updating Bank transfer account fields");
        ownerField.fill(owner);
        detailsField.fill(details);
        addressField.fill(address);
        return this;
    }

    public BankTransferConfigPage save() {
        AllureArtifacts.screenshot(page, "Saving Bank transfer settings");
        page.waitForResponse(this::isConfigurationDocument, saveButton::click);
        page.waitForLoadState();
        return verifyLoaded();
    }

    public BankTransferConfigPage verifySettingsUpdated() {
        assertThat(settingsUpdatedNotification).isVisible();
        assertThat(settingsUpdatedNotification).containsText(Texts.get(locale, "moduleSettingsUpdated"));
        return this;
    }

    public BankTransferConfigPage reload() {
        page.reload();
        return verifyLoaded();
    }

    /**
     * Cleanup helper: writes the recorded account values back when they differ, then reloads the page.
     */
    public BankTransferConfigPage restoreAccountFields(String owner, String details, String address) {
        if (!hasAccountFields(owner, details, address)) {
            setAccountFields(owner, details, address).save().verifySettingsUpdated();
        }
        return reload();
    }

    private boolean isConfigurationDocument(Response response) {
        return "document".equals(response.request().resourceType())
                && "POST".equals(response.request().method())
                && response.url().contains("configure=ps_wirepayment");
    }
}
