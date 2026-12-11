package com.prestashop.test.pages.backoffice;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Response;
import com.prestashop.test.base.AllureArtifacts;
import com.prestashop.test.data.Texts;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static com.microsoft.playwright.options.AriaRole.COLUMNHEADER;
import static com.microsoft.playwright.options.AriaRole.HEADING;
import static java.util.regex.Pattern.compile;

public class PaymentPreferencesPage extends BaseBackofficePage {

    private final Locator heading;

    public PaymentPreferencesPage(Page page, String locale) {
        super(page, locale);
        heading = page.getByRole(HEADING, new Page.GetByRoleOptions()
                .setName(Texts.get(this.locale, "preferences")).setLevel(1));
    }

    @Override
    public PaymentPreferencesPage verifyLoaded() {
        super.verifyLoaded();
        assertThat(page).hasURL(compile(".*/improve/payment/preferences.*"));
        assertThat(heading).isVisible();
        assertThat(restrictionSection(Texts.get(locale, "currencyRestrictions"))).isVisible();
        return this;
    }

    public PaymentPreferencesPage checkStructure() {
        AllureArtifacts.screenshot(page, "Checking payment preferences structure");
        assertThat(heading).isVisible();
        verifyRestrictionSection("currencyRestrictions", "form-currency-restrictions-save-button");
        verifyRestrictionSection("groupRestrictions", "form-group-restrictions-save-button");
        verifyRestrictionSection("countryRestrictions", "form-country-restrictions-save-button");
        verifyRestrictionSection("carrierRestrictions", "form-carrier-restrictions-save-button");
        return this;
    }

    public boolean currencyRestrictionChecked(String currency, String moduleTechnicalName) {
        return currencyRestriction(currency, moduleTechnicalName).isChecked();
    }

    public PaymentPreferencesPage toggleCurrencyRestriction(String currency, String moduleTechnicalName) {
        AllureArtifacts.screenshot(page, "Toggling " + moduleTechnicalName + " restriction for " + currency);
        currencyRestriction(currency, moduleTechnicalName)
                .locator("xpath=ancestor::div[contains(@class,'md-checkbox')]")
                .click();
        return this;
    }

    public PaymentPreferencesPage saveCurrencyRestrictions() {
        AllureArtifacts.screenshot(page, "Saving currency restrictions");
        page.waitForResponse(this::isPreferencesDocument, () -> page.locator("#form-currency-restrictions-save-button").click());
        page.waitForLoadState();
        return verifyLoaded();
    }

    public PaymentPreferencesPage verifySuccessAlert() {
        Locator alert = page.locator("div[role='alert'].alert-success").filter(new Locator.FilterOptions().setHasText(Texts.get(locale, "successfulUpdate")));
        assertThat(alert).isVisible();
        assertThat(alert).containsText(Texts.get(locale, "successfulUpdate"));
        return this;
    }

    public PaymentPreferencesPage reload() {
        page.reload();
        return verifyLoaded();
    }

    private void verifyRestrictionSection(String textKey, String saveButtonId) {
        Locator section = restrictionSection(Texts.get(locale, textKey));
        assertThat(section).isVisible();
        assertThat(section.getByRole(COLUMNHEADER, new Locator.GetByRoleOptions().setName(Texts.get(locale, "bankTransfer")).setExact(true))).isVisible();
        assertThat(page.locator("#" + saveButtonId)).isVisible();
    }

    private Locator restrictionSection(String headingText) {
        return page.locator("div.card").filter(new Locator.FilterOptions()
                .setHas(page.getByRole(HEADING, new Page.GetByRoleOptions().setName(headingText).setLevel(3))));
    }

    private Locator currencyRestriction(String currency, String moduleTechnicalName) {
        Locator row = restrictionSection(Texts.get(locale, "currencyRestrictions")).locator("tbody tr")
                .filter(new Locator.FilterOptions().setHasText(currency));
        return row.locator("input[name='form[currency_restrictions][" + moduleTechnicalName + "][]']");
    }

    private boolean isPreferencesDocument(Response response) {
        return "document".equals(response.request().resourceType())
                && "POST".equals(response.request().method())
                && response.url().contains("/improve/payment/preferences");
    }
}
