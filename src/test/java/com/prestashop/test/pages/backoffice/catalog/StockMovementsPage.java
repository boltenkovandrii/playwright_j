package com.prestashop.test.pages.backoffice.catalog;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.prestashop.test.base.AllureArtifacts;
import com.prestashop.test.data.Texts;
import com.prestashop.test.pages.backoffice.BaseBackofficePage;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static com.microsoft.playwright.options.AriaRole.COLUMNHEADER;
import static com.microsoft.playwright.options.AriaRole.HEADING;
import static com.microsoft.playwright.options.AriaRole.TAB;
import static com.microsoft.playwright.options.AriaRole.TABLE;

public class StockMovementsPage extends BaseBackofficePage {

    private final Locator heading;
    private final Locator stockTab;
    private final Locator movementsTab;
    private final Locator table;

    public StockMovementsPage(Page page, String locale) {
        super(page, locale);
        heading = page.getByRole(HEADING, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "stockManagement")).setLevel(1));
        Locator tabBar = page.getByTestId("head_tabs");
        stockTab = tabBar.getByRole(TAB, new Locator.GetByRoleOptions().setName(Texts.get(this.locale, "stock")).setExact(true));
        movementsTab = tabBar.getByRole(TAB, new Locator.GetByRoleOptions().setName(Texts.get(this.locale, "movements")).setExact(true));
        table = page.getByRole(TABLE);
    }

    @Override
    public StockMovementsPage verifyLoaded() {
        super.verifyLoaded();
        assertThat(heading).isVisible();
        return this;
    }

    public StockMovementsPage checkStructure() {
        AllureArtifacts.screenshot(page, "Checking stock movements structure");
        assertThat(heading).isVisible();
        assertThat(stockTab).isVisible();
        assertThat(movementsTab).isVisible();
        assertThat(movementsTab).containsClass("active");
        assertThat(table).isVisible();
        verifyColumn("id");
        verifyColumn("productName");
        verifyColumn("reference");
        verifyColumn("type");
        verifyColumn("quantity");
        verifyColumn("dateTime");
        verifyColumn("employee");
        return this;
    }

    private void verifyColumn(String textKey) {
        assertThat(table.getByRole(COLUMNHEADER, new Locator.GetByRoleOptions().setName(Texts.get(locale, textKey)).setExact(true))).isVisible();
    }
}
