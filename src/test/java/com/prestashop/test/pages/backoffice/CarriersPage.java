package com.prestashop.test.pages.backoffice;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Response;
import com.prestashop.test.base.AllureArtifacts;
import com.prestashop.test.data.Texts;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static com.microsoft.playwright.options.AriaRole.COLUMNHEADER;
import static com.microsoft.playwright.options.AriaRole.HEADING;
import static com.microsoft.playwright.options.WaitForSelectorState.VISIBLE;
import static java.util.regex.Pattern.compile;

public class CarriersPage extends BaseBackofficePage {

    private final Locator heading;
    private final Locator table;
    private final Locator addButton;
    private final Locator toolbarToggle;
    private final Locator successAlerts;
    private final Locator deleteDialog;
    private final Locator deleteMessage;
    private final Locator deleteConfirmButton;
    private final Locator deleteCancelButton;

    public CarriersPage(Page page, String locale) {
        super(page, locale);
        heading = page.getByRole(HEADING, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "carriers")).setLevel(1));
        table = page.locator("#table-carrier");
        addButton = page.locator("#page-header-desc-carrier-new_carrier");
        toolbarToggle = page.locator("a.dropdown-toolbar[data-target='#toolbar-nav']");
        successAlerts = page.locator("div.alert.alert-success");
        deleteDialog = page.locator("#popup_container");
        deleteMessage = page.locator("#popup_message");
        deleteConfirmButton = page.locator("#popup_ok");
        deleteCancelButton = page.locator("#popup_cancel");
    }

    @Override
    public CarriersPage verifyLoaded() {
        super.verifyLoaded();
        assertThat(page).hasURL(compile(".*controller=AdminCarriers.*"));
        assertThat(heading).isVisible();
        assertThat(table).isVisible();
        return this;
    }

    public CarriersPage checkStructure() {
        AllureArtifacts.screenshot(page, "Checking carriers list structure");
        assertThat(heading).isVisible();
        ensureToolbarExpanded();
        assertThat(addButton).isVisible();
        assertThat(table).isVisible();
        verifyColumn(Texts.get(locale, "id"));
        verifyColumn(Texts.get(locale, "name"));
        verifyColumn(Texts.get(locale, "delay"));
        verifyColumn(Texts.get(locale, "status"));
        verifyColumn(Texts.get(locale, "freeShipping"));
        return this;
    }

    public CarrierWizardPage openNewCarrier() {
        AllureArtifacts.screenshot(page, "Opening new carrier wizard");
        ensureToolbarExpanded();
        page.waitForResponse(this::isCarrierWizardDocument, addButton::click);
        return new CarrierWizardPage(page, locale).verifyLoaded();
    }

    public CarrierWizardPage openCarrierForEdit(String carrierName) {
        AllureArtifacts.screenshot(page, "Opening carrier for editing: " + carrierName);
        page.waitForResponse(this::isCarrierWizardDocument, () -> carrierRow(carrierName).locator("a.edit").click());
        return new CarrierWizardPage(page, locale).verifyLoaded();
    }

    public CarriersPage verifyCarrierVisible(String carrierName) {
        assertThat(carrierRow(carrierName)).isVisible();
        return this;
    }

    public CarriersPage verifyCarrierNotVisible(String carrierName) {
        assertThat(carrierRow(carrierName)).hasCount(0);
        return this;
    }

    public CarriersPage verifySuccessAlert(String message) {
        Locator alert = successAlerts.filter(new Locator.FilterOptions().setHasText(message));
        assertThat(alert).isVisible();
        assertThat(alert).containsText(message);
        return this;
    }

    /**
     * Deletes the carrier through the row's delete action and the confirmation dialog, then verifies the
     * success message and that the carrier is no longer listed.
     */
    public CarriersPage deleteCarrier(String carrierName) {
        AllureArtifacts.screenshot(page, "Deleting carrier: " + carrierName);
        Locator row = carrierRow(carrierName);
        assertThat(row).isVisible();
        Locator dropdownToggle = row.locator("button.dropdown-toggle");
        // The responsive grid hides the dropdown toggle on narrow viewports and shows the delete link directly.
        if (dropdownToggle.isVisible()) {
            dropdownToggle.click();
        }
        row.locator("a.delete").click();
        deleteDialog.waitFor(new Locator.WaitForOptions().setState(VISIBLE));
        assertThat(deleteMessage).containsText(Texts.get(locale, "deleteSelectedItem"));
        assertThat(deleteMessage).containsText(carrierName);
        page.waitForResponse(this::isCarriersDocument, deleteConfirmButton::click);
        table.waitFor(new Locator.WaitForOptions().setState(VISIBLE));
        return verifySuccessAlert(Texts.get(locale, "successfulDeletion")).verifyCarrierNotVisible(carrierName);
    }

    /**
     * Cleanup helper: deletes the carrier only when it is still listed, using the same verified delete flow.
     */
    public CarriersPage deleteCarrierIfPresent(String carrierName) {
        if (carrierRow(carrierName).count() > 0) {
            deleteCarrier(carrierName);
        }
        return this;
    }

    /**
     * Cleanup helper: dismisses a delete confirmation left open by a failed step.
     */
    public CarriersPage cancelDeleteDialogIfVisible() {
        if (deleteDialog.isVisible()) {
            AllureArtifacts.screenshot(page, "Cancelling open delete confirmation");
            deleteCancelButton.click();
        }
        return this;
    }

    private void ensureToolbarExpanded() {
        if (!addButton.isVisible()) {
            AllureArtifacts.screenshot(page, "Expanding carriers toolbar");
            toolbarToggle.click();
            addButton.waitFor(new Locator.WaitForOptions().setState(VISIBLE));
        }
    }

    private void verifyColumn(String name) {
        assertThat(table.getByRole(COLUMNHEADER, new Locator.GetByRoleOptions().setName(name))).isVisible();
    }

    private Locator carrierRow(String carrierName) {
        return table.locator("tbody tr").filter(new Locator.FilterOptions().setHasText(carrierName));
    }

    private boolean isCarrierWizardDocument(Response response) {
        return "document".equals(response.request().resourceType()) && response.url().contains("controller=AdminCarrierWizard");
    }

    private boolean isCarriersDocument(Response response) {
        return "document".equals(response.request().resourceType()) && response.url().contains("controller=AdminCarriers");
    }
}
