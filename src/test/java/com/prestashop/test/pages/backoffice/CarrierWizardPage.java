package com.prestashop.test.pages.backoffice;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Request;
import com.microsoft.playwright.Response;
import com.microsoft.playwright.TimeoutError;
import com.prestashop.test.base.AllureArtifacts;
import com.prestashop.test.data.Texts;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static com.microsoft.playwright.options.WaitForSelectorState.VISIBLE;
import static java.util.regex.Pattern.compile;

public class CarrierWizardPage extends BaseBackofficePage {

    private static final double VALIDATION_REQUEST_TIMEOUT_MS = 5_000;
    private static final int MAX_NEXT_CLICK_ATTEMPTS = 3;

    private final Locator wizard;
    private final Locator pageTitle;
    private final Locator name;
    private final Locator delay;
    private final Locator speedGradeField;
    private final Locator nextLink;
    private final Locator finishLink;
    private final Locator generalSettingsStep;
    private final Locator shippingLocationsStep;
    private final Locator sizeAndGroupsStep;
    private final Locator summaryStep;
    private final Locator requiredErrors;
    private final Locator upperRange;
    private final Locator summaryName;
    private final Locator summaryZones;
    private final Locator zonesTable;

    public CarrierWizardPage(Page page, String locale) {
        super(page, locale);
        wizard = page.locator("#carrier_wizard");
        pageTitle = page.locator("h1.page-title");
        name = page.locator("#name");
        delay = page.locator("#step_carrier_general input[id^='delay_']:visible");
        speedGradeField = page.locator("#grade");
        nextLink = page.locator("#carrier_wizard .actionBar a.buttonNext");
        finishLink = page.locator("#carrier_wizard .actionBar a.buttonFinish");
        generalSettingsStep = page.locator("#step-1");
        shippingLocationsStep = page.locator("#step-2");
        sizeAndGroupsStep = page.locator("#step-3");
        summaryStep = page.locator("#step-4");
        requiredErrors = page.locator("#step-1 .wizard_error");
        upperRange = page.locator("#step_carrier_ranges input[name='range_sup[0]']");
        summaryName = page.locator("#summary_name");
        summaryZones = page.locator("#summary_zones");
        zonesTable = page.locator("#zones_table");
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

    public CarrierWizardPage submitEmptyGeneralSettingsAndCheckErrors() {
        AllureArtifacts.screenshot(page, "Submitting empty carrier general settings");
        fillGeneralSettings("", "");
        nextLink.click();
        requiredErrors.waitFor(new Locator.WaitForOptions().setState(VISIBLE));
        assertThat(requiredErrors).containsText(Texts.get(locale, "carrierNameRequired"));
        assertThat(requiredErrors).containsText(Texts.get(locale, "carrierDelayRequired"));
        assertThat(generalSettingsStep).isVisible();
        assertThat(shippingLocationsStep).isHidden();
        return this;
    }

    public CarrierWizardPage fillGeneralSettings(String carrierName, String transitTime) {
        AllureArtifacts.screenshot(page, "Filling carrier general settings: " + carrierName);
        name.fill(carrierName);
        delay.fill(transitTime);
        return this;
    }

    public CarrierWizardPage nextToShippingLocations() {
        clickNextUntilValidationRequested();
        shippingLocationsStep.waitFor(new Locator.WaitForOptions().setState(VISIBLE));
        return this;
    }

    public CarrierWizardPage fillShippingLocations(String upperRangeValue, String zone, String fee) {
        AllureArtifacts.screenshot(page, "Filling carrier shipping locations and costs");
        upperRange.fill(upperRangeValue);
        Locator zoneRow = zoneRow(zone);
        zoneRow.locator("input.input_zone").check();
        zoneRow.locator("input[name^='fees[']").fill(fee);
        return this;
    }

    public CarrierWizardPage nextToSizeAndGroups() {
        nextLink.click();
        sizeAndGroupsStep.waitFor(new Locator.WaitForOptions().setState(VISIBLE));
        return this;
    }

    public CarrierWizardPage nextToSummary() {
        nextLink.click();
        summaryStep.waitFor(new Locator.WaitForOptions().setState(VISIBLE));
        return this;
    }

    public CarrierWizardPage verifySummary(String carrierName, String zone) {
        AllureArtifacts.screenshot(page, "Checking carrier summary");
        assertThat(summaryName).hasText(carrierName);
        assertThat(summaryZones).containsText(zone);
        return this;
    }

    public String speedGrade() {
        return speedGradeField.inputValue();
    }

    public CarrierWizardPage setSpeedGrade(String grade) {
        AllureArtifacts.screenshot(page, "Setting carrier speed grade: " + grade);
        speedGradeField.fill(grade);
        return this;
    }

    public CarriersPage finish() {
        AllureArtifacts.screenshot(page, "Finishing carrier wizard");
        page.waitForResponse(this::isCarriersDocument, finishLink::click);
        return new CarriersPage(page, locale).verifyLoaded();
    }

    /**
     * Clicks "Next" on step 1 and waits until the wizard has sent its outgoing validation request.
     * <p>
     * Known AUT race: when the validation messages of step 1 are displayed, the AUT removes them with a 200 ms
     * fade-out as soon as an input receives focus (carrier_wizard.js, {@code bind_inputs}). A "Next" click that is
     * dispatched while this removal is in progress is not handled by the wizard: no {@code validate_step} request is
     * sent and the step does not change. Playwright still reports the click as successful, so waiting for the outgoing
     * request is the state check that detects the lost click. Only the outgoing request is awaited, not its response:
     * a slow response must not trigger a repeated click. Waiting for the next step to become visible is left to
     * {@link #nextToShippingLocations()}. The click is repeated only while no validation messages are displayed,
     * because visible messages mean the step was rejected and must fail the test.
     */
    private void clickNextUntilValidationRequested() {
        for (int attempt = 1; ; attempt++) {
            try {
                page.waitForRequest(this::isWizardValidationRequest,
                        new Page.WaitForRequestOptions().setTimeout(VALIDATION_REQUEST_TIMEOUT_MS), nextLink::click);
                return;
            } catch (TimeoutError e) {
                if (attempt >= MAX_NEXT_CLICK_ATTEMPTS || requiredErrors.count() > 0) {
                    throw e;
                }
            }
        }
    }

    private boolean isWizardValidationRequest(Request request) {
        return "POST".equals(request.method()) && request.url().contains("controller=AdminCarrierWizard");
    }

    private Locator zoneRow(String zone) {
        return zonesTable.locator("tr.fees").filter(new Locator.FilterOptions()
                .setHas(page.getByText(zone, new Page.GetByTextOptions().setExact(true))));
    }

    private boolean isCarriersDocument(Response response) {
        return "document".equals(response.request().resourceType()) && response.url().contains("controller=AdminCarriers");
    }
}
