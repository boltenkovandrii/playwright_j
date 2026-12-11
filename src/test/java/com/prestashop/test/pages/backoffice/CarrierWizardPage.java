package com.prestashop.test.pages.backoffice;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Response;
import com.prestashop.test.base.AllureArtifacts;
import com.prestashop.test.data.Texts;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static com.microsoft.playwright.options.WaitForSelectorState.VISIBLE;
import static java.util.regex.Pattern.compile;

public class CarrierWizardPage extends BaseBackofficePage {

    private static final String GENERAL_SETTINGS_STEP = "#step-1";
    private static final String SHIPPING_LOCATIONS_STEP = "#step-2";
    private static final String SIZE_AND_GROUPS_STEP = "#step-3";
    private static final String SUMMARY_STEP = "#step-4";
    private static final String ZONES_TABLE = "#zones_table";

    private final Locator wizard;
    private final Locator pageTitle;
    private final Locator name;
    private final Locator delay;
    private final Locator nextLink;
    private final Locator finishLink;
    private final Locator requiredErrors;

    public CarrierWizardPage(Page page, String locale) {
        super(page, locale);
        wizard = page.locator("#carrier_wizard");
        pageTitle = page.locator("h1.page-title");
        name = page.locator("#name");
        delay = page.locator("#step_carrier_general input[id^='delay_']:visible");
        nextLink = page.locator("#carrier_wizard .actionBar a.buttonNext");
        finishLink = page.locator("#carrier_wizard .actionBar a.buttonFinish");
        requiredErrors = page.locator(GENERAL_SETTINGS_STEP + " .wizard_error");
    }

    @Override
    public CarrierWizardPage verifyLoaded() {
        super.verifyLoaded();
        assertThat(page).hasURL(compile(".*controller=AdminCarrierWizard.*"));
        assertThat(pageTitle).isVisible();
        assertThat(wizard).isVisible();
        assertThat(name).isVisible();
        return this;
    }

    public CarrierWizardPage submitEmptyGeneralSettings() {
        AllureArtifacts.screenshot(page, "Submitting empty carrier general settings");
        nextLink.click();
        requiredErrors.waitFor(new Locator.WaitForOptions().setState(VISIBLE));
        assertThat(requiredErrors).containsText(Texts.get(locale, "carrierNameRequired"));
        assertThat(requiredErrors).containsText(Texts.get(locale, "carrierDelayRequired"));
        assertThat(page.locator(GENERAL_SETTINGS_STEP)).isVisible();
        assertThat(page.locator(SHIPPING_LOCATIONS_STEP)).isHidden();
        return this;
    }

    public CarrierWizardPage fillGeneralSettings(String carrierName, String transitTime) {
        AllureArtifacts.screenshot(page, "Filling carrier general settings: " + carrierName);
        name.fill(carrierName);
        delay.fill(transitTime);
        return this;
    }

    public CarrierWizardPage nextToShippingLocations() {
        nextLink.click();
        page.locator(SHIPPING_LOCATIONS_STEP).waitFor(new Locator.WaitForOptions().setState(VISIBLE));
        return this;
    }

    public CarrierWizardPage fillShippingLocations(String upperRange, String zone, String fee) {
        AllureArtifacts.screenshot(page, "Filling carrier shipping locations and costs");
        page.locator("#step_carrier_ranges input[name='range_sup[0]']").fill(upperRange);
        Locator zoneRow = zoneRow(zone);
        zoneRow.locator("input.input_zone").check();
        zoneRow.locator("input[name^='fees[']").fill(fee);
        return this;
    }

    public CarrierWizardPage nextToSizeAndGroups() {
        nextLink.click();
        page.locator(SIZE_AND_GROUPS_STEP).waitFor(new Locator.WaitForOptions().setState(VISIBLE));
        return this;
    }

    public CarrierWizardPage nextToSummary() {
        nextLink.click();
        page.locator(SUMMARY_STEP).waitFor(new Locator.WaitForOptions().setState(VISIBLE));
        return this;
    }

    public CarrierWizardPage verifySummary(String carrierName, String zone) {
        AllureArtifacts.screenshot(page, "Checking carrier summary");
        assertThat(page.locator("#summary_name")).hasText(carrierName);
        assertThat(page.locator("#summary_zones")).containsText(zone);
        return this;
    }

    public String speedGrade() {
        return page.locator("#grade").inputValue();
    }

    public CarrierWizardPage setSpeedGrade(String grade) {
        AllureArtifacts.screenshot(page, "Setting carrier speed grade: " + grade);
        page.locator("#grade").fill(grade);
        return this;
    }

    public CarriersPage finish() {
        AllureArtifacts.screenshot(page, "Finishing carrier wizard");
        page.waitForResponse(this::isCarriersDocument, finishLink::click);
        return new CarriersPage(page, locale).verifyLoaded();
    }

    private Locator zoneRow(String zone) {
        return page.locator(ZONES_TABLE + " tr.fees").filter(new Locator.FilterOptions()
                .setHas(page.getByText(zone, new Page.GetByTextOptions().setExact(true))));
    }

    private boolean isCarriersDocument(Response response) {
        return "document".equals(response.request().resourceType()) && response.url().contains("controller=AdminCarriers");
    }
}
