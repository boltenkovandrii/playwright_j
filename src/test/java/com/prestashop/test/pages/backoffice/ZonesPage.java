package com.prestashop.test.pages.backoffice;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.prestashop.test.base.AllureArtifacts;
import com.prestashop.test.data.Texts;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static com.microsoft.playwright.options.AriaRole.CELL;
import static com.microsoft.playwright.options.AriaRole.HEADING;
import static com.microsoft.playwright.options.AriaRole.LINK;
import static com.microsoft.playwright.options.AriaRole.ROW;
import static com.microsoft.playwright.options.AriaRole.TABLE;
import static java.util.regex.Pattern.compile;

public class ZonesPage extends LocationsAbstractPage {

    private static final String EUROPE_ZONE = "Europe";

    private final Locator heading;
    private final Locator addNewZone;
    private final Locator floatingAddButton;
    private final Locator floatingMenuOverlay;
    private final Locator table;
    private final Locator europeZone;

    public ZonesPage(Page page, String locale) {
        super(page, locale);
        heading = page.getByRole(HEADING, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "zones")).setLevel(1));
        addNewZone = page.getByRole(LINK, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "addNewZone")));
        floatingAddButton = page.locator("div.btn-floating button");
        floatingMenuOverlay = page.locator("div.btn-floating-menu");
        table = page.getByRole(TABLE);
        europeZone = table.getByRole(CELL, new Locator.GetByRoleOptions().setName(EUROPE_ZONE).setExact(true));
    }

    @Override
    public ZonesPage verifyLoaded() {
        super.verifyLoaded();
        assertThat(page).hasURL(compile(".*/improve/international/zones/.*"));
        assertThat(heading).isVisible();
        return this;
    }

    @Override
    public ZonesPage checkStructure() {
        AllureArtifacts.screenshot(page, "Checking zones list structure");
        super.checkStructure();
        assertThat(heading).isVisible();
        verifyAddNewZoneAction();
        assertThat(table).isVisible();
        assertThat(europeZone).isVisible();
        return this;
    }

    public ZoneFormPage openEditForZone(String zoneName) {
        AllureArtifacts.screenshot(page, "Opening zone for editing: " + zoneName);
        zoneRow(zoneName).getByRole(LINK, new Locator.GetByRoleOptions().setName("edit").setExact(true)).click();
        return new ZoneFormPage(page, locale).verifyLoaded();
    }

    public ZonesPage verifyZoneVisible(String zoneName) {
        assertThat(zoneRow(zoneName)).isVisible();
        return this;
    }

    public boolean isZoneVisible(String zoneName) {
        return zoneRow(zoneName).isVisible();
    }

    public ZonesPage verifySuccessConfirmation() {
        assertThat(updateSuccessAlert()).isVisible();
        return this;
    }

    public ZonesPage openZonesTab() {
        tabs.openTab("zones");
        return verifyLoaded();
    }

    public CountriesPage openCountries() {
        tabs.openTab("countries");
        return new CountriesPage(page, locale).verifyLoaded();
    }

    private Locator zoneRow(String zoneName) {
        return table.getByRole(ROW).filter(new Locator.FilterOptions().setHasText(zoneName));
    }

    private void verifyAddNewZoneAction() {
        if (page.viewportSize() == null || page.viewportSize().width >= BOOTSTRAP_MD) {
            assertThat(addNewZone).isVisible();
        } else {
            AllureArtifacts.screenshot(page, "Opening floating add menu for Add new zone");
            floatingAddButton.click();
            floatingMenuOverlay.hover(); //to wait till menu is opened
            assertThat(addNewZone).isVisible();
            AllureArtifacts.screenshot(page, "Closing floating add menu for Add new zone");
            floatingAddButton.click();
        }
    }
}
