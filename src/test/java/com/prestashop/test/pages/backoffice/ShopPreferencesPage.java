package com.prestashop.test.pages.backoffice;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.prestashop.test.base.AllureArtifacts;
import com.prestashop.test.components.BackofficeMenu;
import com.prestashop.test.data.Texts;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static com.microsoft.playwright.options.AriaRole.ALERT;
import static com.microsoft.playwright.options.AriaRole.BUTTON;
import static com.microsoft.playwright.options.AriaRole.HEADING;
import static java.util.regex.Pattern.compile;

public class ShopPreferencesPage extends BaseBackofficePage {

    private final String locale;
    private final Locator heading;
    private final Locator generalTab;
    private final Locator maintenanceTab;
    private final Locator displaySuppliersNo;
    private final Locator displaySuppliersYes;
    private final Locator saveButton;
    private final Locator successAlert;

    public ShopPreferencesPage(Page page, String locale) {
        super(page, locale);
        this.locale = locale == null ? "en" : locale;
        heading = page.getByRole(HEADING, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "preferences")).setLevel(1));
        generalTab = page.getByTestId("subtab-AdminPreferences");
        maintenanceTab = page.getByTestId("subtab-AdminMaintenance");
        displaySuppliersNo = page.getByTestId("form_display_suppliers_0");
        displaySuppliersYes = page.getByTestId("form_display_suppliers_1");
        saveButton = page.getByRole(BUTTON, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "save")));
        successAlert = page.getByRole(ALERT).filter(new Locator.FilterOptions().setHasText(Texts.get(this.locale, "successfulUpdate")));
    }

    @Override
    public ShopPreferencesPage open() {
        new DashboardPage(page, locale).open();
        new BackofficeMenu(page, locale).openShopPreferences();
        return verifyLoaded();
    }

    @Override
    public ShopPreferencesPage verifyLoaded() {
        super.verifyLoaded();
        assertThat(page).hasURL(compile(".*/configure/shop/preferences/preferences.*"));
        assertThat(heading).isVisible();
        return this;
    }

    public ShopPreferencesPage checkStructure() {
        AllureArtifacts.screenshot(page, "Checking Preferences page structure");
        assertThat(heading).isVisible();
        assertThat(generalTab).isVisible();
        assertThat(maintenanceTab).isVisible();
        assertThat(page.getByTestId("form_enable_ssl_everywhere")).isVisible();
        assertThat(page.getByTestId("form_enable_token")).isVisible();
        assertThat(page.getByTestId("form_price_round_mode")).isVisible();
        assertThat(page.getByTestId("form_price_round_type")).isVisible();
        assertThat(page.getByTestId("form_display_suppliers")).isVisible();
        assertThat(page.getByTestId("form_display_manufacturers")).isVisible();
        assertThat(page.getByTestId("form_display_best_sellers")).isVisible();
        assertThat(page.getByTestId("form_multishop_feature_active")).isVisible();
        assertThat(page.getByText(Texts.get(locale, "mainShopActivity"), new Page.GetByTextOptions().setExact(true))).isVisible();
        assertThat(saveButton).isVisible();
        return this;
    }

    public ShopPreferencesPage openMaintenance() {
        AllureArtifacts.screenshot(page, "Opening Maintenance preferences");
        maintenanceTab.click();
        assertThat(page.getByRole(HEADING, new Page.GetByRoleOptions()
                .setName(Texts.get(locale, "maintenance")).setLevel(1))).isVisible();
        return this;
    }

    public ShopPreferencesPage checkMaintenanceStructure() {
        AllureArtifacts.screenshot(page, "Checking Maintenance preferences structure");
        assertThat(page.getByRole(HEADING, new Page.GetByRoleOptions().setName(Texts.get(locale, "maintenance")).setLevel(1))).isVisible();
        assertThat(page.getByTestId("form_enable_shop")).isVisible();
        assertThat(page.getByTestId("form_maintenance_ip")).isVisible();
        assertThat(page.getByTestId("form_maintenance_text")).isVisible();
        assertThat(saveButton).isVisible();
        return this;
    }

    public ShopPreferencesPage openGeneral() {
        AllureArtifacts.screenshot(page, "Returning to General preferences");
        generalTab.click();
        return verifyLoaded();
    }

    public boolean isDisplaySuppliersEnabled() {
        return displaySuppliersYes.isChecked();
    }

    public ShopPreferencesPage setDisplaySuppliers(boolean enabled) {
        AllureArtifacts.screenshot(page, "Setting Display suppliers preference to " + enabled);
        (enabled ? displaySuppliersYes : displaySuppliersNo).check();
        return this;
    }

    public ShopPreferencesPage save() {
        AllureArtifacts.screenshot(page, "Saving shop preferences");
        saveButton.click();
        return this;
    }

    public ShopPreferencesPage verifySuccessConfirmation() {
        assertThat(successAlert).isVisible();
        assertThat(successAlert).containsText(Texts.get(locale, "successfulUpdate"));
        return this;
    }
}
