package com.prestashop.test.pages.backoffice;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.prestashop.test.base.AllureArtifacts;
import com.prestashop.test.data.Texts;
import com.prestashop.test.pages.BasePage;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static com.microsoft.playwright.options.AriaRole.CELL;
import static com.microsoft.playwright.options.AriaRole.HEADING;
import static com.microsoft.playwright.options.AriaRole.LINK;
import static com.microsoft.playwright.options.AriaRole.TABLE;
import static java.util.regex.Pattern.compile;

public class TaxesPage extends TaxesAbstractPage {

    private static final String FRENCH_VAT_20 = "TVA FR 20%";

    private final Locator heading;
    private final Locator addNewTax;
    private final Locator floatingAddButton;
    private final Locator openedFloatingMenu;
    private final Locator table;
    private final Locator frenchVat20;

    public TaxesPage(Page page, String locale) {
        super(page, locale);
        heading = page.getByRole(HEADING, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "taxes")).setLevel(1));
        addNewTax = page.getByRole(LINK, new Page.GetByRoleOptions().setName("Add new tax"));
        floatingAddButton = page.locator("div.btn-floating button");
        openedFloatingMenu = page.locator("div.btn-floating-container.collapse.show");
        table = page.getByRole(TABLE);
        frenchVat20 = table.getByRole(CELL, new Locator.GetByRoleOptions().setName(FRENCH_VAT_20).setExact(true));
    }

    @Override
    public TaxesPage verifyLoaded() {
        super.verifyLoaded();
        assertThat(page).hasURL(compile(".*/improve/international/taxes/.*"));
        assertThat(heading).isVisible();
        return this;
    }

    @Override
    public TaxesPage checkStructure() {
        AllureArtifacts.screenshot(page, "Checking taxes list structure");
        super.checkStructure();
        assertThat(heading).isVisible();
        verifyAddNewTaxAction();
        assertThat(table).isVisible();
        assertThat(frenchVat20).isVisible();
        return this;
    }

    public TaxesPage openTaxesTab() {
        tabs.openTab("taxes");
        return verifyLoaded();
    }

    public TaxRulesGroupsPage openTaxRules() {
        tabs.openTab("taxRules");
        return new TaxRulesGroupsPage(page, locale).verifyLoaded();
    }

    private void verifyAddNewTaxAction() {
        if (page.viewportSize() == null || page.viewportSize().width >= BasePage.TABLET) {
            assertThat(addNewTax).isVisible();
        } else {
            AllureArtifacts.screenshot(page, "Opening floating add menu for Add new tax");
            floatingAddButton.click();
            assertThat(addNewTax).isVisible();
            AllureArtifacts.screenshot(page, "Closing floating add menu for Add new tax");
            floatingAddButton.click();
            assertThat(openedFloatingMenu).hasCount(0); // Wait till the floating menu is closed after clicking the button again
        }
    }
}
