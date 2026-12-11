package com.prestashop.test.pages.backoffice;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Response;
import com.prestashop.test.base.AllureArtifacts;
import com.prestashop.test.data.BackofficeModule;
import com.prestashop.test.data.Texts;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static com.microsoft.playwright.options.AriaRole.COLUMNHEADER;
import static com.microsoft.playwright.options.AriaRole.HEADING;
import static java.util.regex.Pattern.compile;

public class PaymentPreferencesPage extends BaseBackofficePage {

    private final Locator heading;
    private final Locator currencySection;
    private final Locator groupSection;
    private final Locator countrySection;
    private final Locator carrierSection;
    private final Locator currencySaveButton;
    private final Locator groupSaveButton;
    private final Locator countrySaveButton;
    private final Locator carrierSaveButton;
    private final Locator successNotification;

    public PaymentPreferencesPage(Page page, String locale) {
        super(page, locale);
        heading = page.getByRole(HEADING, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "preferences")).setLevel(1));
        currencySection = restrictionSection(Texts.get(this.locale, "currencyRestrictions"));
        groupSection = restrictionSection(Texts.get(this.locale, "groupRestrictions"));
        countrySection = restrictionSection(Texts.get(this.locale, "countryRestrictions"));
        carrierSection = restrictionSection(Texts.get(this.locale, "carrierRestrictions"));
        currencySaveButton = page.locator("#form-currency-restrictions-save-button");
        groupSaveButton = page.locator("#form-group-restrictions-save-button");
        countrySaveButton = page.locator("#form-country-restrictions-save-button");
        carrierSaveButton = page.locator("#form-carrier-restrictions-save-button");
        successNotification = page.locator("div[role='alert'].alert-success")
                .filter(new Locator.FilterOptions().setHasText(Texts.get(this.locale, "successfulUpdate")));
    }

    @Override
    public PaymentPreferencesPage verifyLoaded() {
        super.verifyLoaded();
        assertThat(page).hasURL(compile(".*/improve/payment/preferences.*"));
        assertThat(heading).isVisible();
        assertThat(currencySection).isVisible();
        return this;
    }

    public PaymentPreferencesPage checkStructure() {
        AllureArtifacts.screenshot(page, "Checking payment preferences structure");
        assertThat(heading).isVisible();
        verifyRestrictionSection(currencySection, currencySaveButton);
        verifyRestrictionSection(groupSection, groupSaveButton);
        verifyRestrictionSection(countrySection, countrySaveButton);
        verifyRestrictionSection(carrierSection, carrierSaveButton);
        return this;
    }

    public boolean currencyRestrictionChecked(String currency, BackofficeModule module) {
        return currencyRestriction(currency, module).isChecked();
    }

    public PaymentPreferencesPage toggleCurrencyRestriction(String currency, BackofficeModule module) {
        AllureArtifacts.screenshot(page, "Toggling " + module.technicalName() + " restriction for " + currency);
        currencyRestriction(currency, module)
                .locator("xpath=ancestor::div[contains(@class,'md-checkbox')]")
                .click();
        return this;
    }

    public PaymentPreferencesPage saveCurrencyRestrictions() {
        AllureArtifacts.screenshot(page, "Saving currency restrictions");
        page.waitForResponse(this::isPreferencesDocument, currencySaveButton::click);
        page.waitForLoadState();
        return verifyLoaded();
    }

    public PaymentPreferencesPage verifySuccessAlert() {
        assertThat(successNotification).isVisible();
        assertThat(successNotification).containsText(Texts.get(locale, "successfulUpdate"));
        return this;
    }

    public PaymentPreferencesPage reload() {
        page.reload();
        return verifyLoaded();
    }

    /**
     * Cleanup helper: sets the restriction to the given state and saves only when it differs.
     * No reload is needed: the save response already shows the stored state, and an unchanged page was loaded from the server.
     */
    public PaymentPreferencesPage ensureCurrencyRestriction(String currency, BackofficeModule module, boolean checked) {
        if (currencyRestrictionChecked(currency, module) != checked) {
            toggleCurrencyRestriction(currency, module)
                    .saveCurrencyRestrictions()
                    .verifySuccessAlert();
        }
        return this;
    }

    private void verifyRestrictionSection(Locator section, Locator saveButton) {
        assertThat(section).isVisible();
        // The table header exposes only the localized module display name, which is resolved for the current locale.
        assertThat(section.getByRole(COLUMNHEADER, new Locator.GetByRoleOptions()
                .setName(BackofficeModule.BANK_TRANSFER.localizedName(locale)).setExact(true)))
                .isVisible();
        assertThat(saveButton).isVisible();
    }

    private Locator restrictionSection(String headingText) {
        return page.locator("div.card").filter(new Locator.FilterOptions()
                .setHas(page.getByRole(HEADING, new Page.GetByRoleOptions().setName(headingText).setLevel(3))));
    }

    private Locator currencyRestriction(String currency, BackofficeModule module) {
        Locator row = currencySection.locator("tbody tr").filter(new Locator.FilterOptions().setHasText(currency));
        return row.locator("input[name='form[currency_restrictions][" + module.technicalName() + "][]']");
    }

    private boolean isPreferencesDocument(Response response) {
        return "document".equals(response.request().resourceType())
                && "POST".equals(response.request().method())
                && response.url().contains("/improve/payment/preferences");
    }
}
