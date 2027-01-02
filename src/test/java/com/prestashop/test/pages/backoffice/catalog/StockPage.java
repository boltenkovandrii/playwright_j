package com.prestashop.test.pages.backoffice.catalog;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.prestashop.test.base.AllureArtifacts;
import com.prestashop.test.data.Texts;
import com.prestashop.test.pages.backoffice.BaseBackofficePage;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static com.microsoft.playwright.options.AriaRole.BUTTON;
import static com.microsoft.playwright.options.AriaRole.COLUMNHEADER;
import static com.microsoft.playwright.options.AriaRole.HEADING;
import static com.microsoft.playwright.options.AriaRole.TAB;
import static com.microsoft.playwright.options.AriaRole.TABLE;

public class StockPage extends BaseBackofficePage {

    private final Locator heading;
    private final Locator stockTab;
    private final Locator movementsTab;
    private final Locator table;
    private final Locator applyNewQuantityButton;

    public StockPage(Page page, String locale) {
        super(page, locale);
        heading = page.getByRole(HEADING, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "stockManagement")).setLevel(1));
        Locator tabBar = page.getByTestId("head_tabs");
        stockTab = tabBar.getByRole(TAB, new Locator.GetByRoleOptions().setName(Texts.get(this.locale, "stock")).setExact(true));
        movementsTab = tabBar.getByRole(TAB, new Locator.GetByRoleOptions().setName(Texts.get(this.locale, "movements")).setExact(true));
        table = page.getByRole(TABLE);
        applyNewQuantityButton = page.getByRole(BUTTON, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "applyNewQuantity")));
    }

    @Override
    public StockPage verifyLoaded() {
        super.verifyLoaded();
        assertThat(heading).isVisible();
        return this;
    }

    public StockPage checkStructure() {
        AllureArtifacts.screenshot(page, "Checking stock management structure");
        assertThat(heading).isVisible();
        assertThat(stockTab).isVisible();
        assertThat(stockTab).containsClass("active");
        assertThat(movementsTab).isVisible();
        assertThat(table).isVisible();
        verifyColumn("id");
        verifyColumn("productName");
        verifyColumn("reference");
        verifyColumn("supplier");
        verifyColumn("status");
        verifyColumn("physical");
        verifyColumn("reserved");
        verifyColumn("available");
        verifyColumn("editQuantity");
        assertThat(applyNewQuantityButton).isVisible();
        assertThat(applyNewQuantityButton).isDisabled();
        return this;
    }

    public StockMovementsPage openMovementsTab() {
        movementsTab.click();
        return new StockMovementsPage(page, locale).verifyLoaded();
    }

    private void verifyColumn(String textKey) {
        String columnName = Texts.get(locale, textKey);
        Locator column = "editQuantity".equals(textKey)
                ? table.getByRole(COLUMNHEADER, new Locator.GetByRoleOptions().setName(columnName))
                : table.getByRole(COLUMNHEADER, new Locator.GetByRoleOptions().setName(columnName).setExact(true));
        assertThat(column).isVisible();
    }
}
