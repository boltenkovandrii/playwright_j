package com.prestashop.test.pages.backoffice.catalog;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.prestashop.test.base.AllureArtifacts;
import com.prestashop.test.data.Texts;
import com.prestashop.test.pages.backoffice.BaseBackofficePage;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static com.microsoft.playwright.options.AriaRole.BUTTON;
import static com.microsoft.playwright.options.AriaRole.HEADING;
import static com.microsoft.playwright.options.AriaRole.LINK;
import static com.microsoft.playwright.options.AriaRole.TABLE;

public class MonitoringPage extends BaseBackofficePage {

    private final Locator heading;
    private final Locator addNewAction;
    private final Locator focusOnCatalogBlock;
    private final Locator learnMoreLink;
    private final Locator closeControl;
    private final Locator emptyCategoriesHeading;
    private final Locator combinationsWithoutQuantityHeading;
    private final Locator productsWithoutCombinationsHeading;
    private final Locator disabledProductsHeading;
    private final Locator emptyCategoriesGrid;
    private final Locator combinationsWithoutQuantityGrid;
    private final Locator productsWithoutCombinationsGrid;
    private final Locator disabledProductsGrid;
    private final Locator disabledProductsEmptyState;
    private final Locator disabledProductsBulkActions;

    public MonitoringPage(Page page, String locale) {
        super(page, locale);
        heading = page.getByRole(HEADING, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "monitoring")).setLevel(1));
        addNewAction = page.getByRole(LINK, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "addNewAction")));
        focusOnCatalogBlock = page.getByText(Texts.get(this.locale, "focusOnCatalog"), new Page.GetByTextOptions().setExact(true)).locator("xpath=../..");
        learnMoreLink = focusOnCatalogBlock.getByRole(LINK, new Locator.GetByRoleOptions().setName(Texts.get(this.locale, "learnMore")).setExact(true));
        closeControl = focusOnCatalogBlock.getByText(Texts.get(this.locale, "close"));
        emptyCategoriesHeading = page.getByRole(HEADING, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "listEmptyCategories")));
        combinationsWithoutQuantityHeading = page.getByRole(HEADING,
                new Page.GetByRoleOptions().setName(Texts.get(this.locale, "listCombinationsWithoutQuantity")));
        productsWithoutCombinationsHeading = page.getByRole(HEADING,
                new Page.GetByRoleOptions().setName(Texts.get(this.locale, "listWithoutCombinationsOrQuantity")));
        disabledProductsHeading = page.getByRole(HEADING, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "listDisabledProducts")));
        emptyCategoriesGrid = gridFor(emptyCategoriesHeading);
        combinationsWithoutQuantityGrid = gridFor(combinationsWithoutQuantityHeading);
        productsWithoutCombinationsGrid = gridFor(productsWithoutCombinationsHeading);
        disabledProductsGrid = gridFor(disabledProductsHeading);
        disabledProductsEmptyState = disabledProductsGrid.getByText(Texts.get(this.locale, "noRecordsFound"), new Locator.GetByTextOptions().setExact(true));
        disabledProductsBulkActions = disabledProductsGrid.getByRole(BUTTON, new Locator.GetByRoleOptions().setName(Texts.get(this.locale, "bulkActions")));
    }

    @Override
    public MonitoringPage verifyLoaded() {
        super.verifyLoaded();
        assertThat(heading).isVisible();
        return this;
    }

    public MonitoringPage checkStructure() {
        AllureArtifacts.screenshot(page, "Checking catalog monitoring structure");
        assertThat(heading).isVisible();
        assertThat(addNewAction).hasCount(0);
        assertThat(focusOnCatalogBlock).isVisible();
        assertThat(learnMoreLink).isVisible();
        assertThat(closeControl).isVisible();
        checkList(emptyCategoriesHeading, emptyCategoriesGrid);
        checkList(combinationsWithoutQuantityHeading, combinationsWithoutQuantityGrid);
        checkList(productsWithoutCombinationsHeading, productsWithoutCombinationsGrid);
        checkList(disabledProductsHeading, disabledProductsGrid);
        if (disabledProductsEmptyState.count() > 0) {
            assertThat(disabledProductsEmptyState).isVisible();
        } else {
            assertThat(disabledProductsBulkActions).isVisible();
        }
        return this;
    }

    private Locator gridFor(Locator listHeading) {
        return page.locator(".js-grid-panel").filter(new Locator.FilterOptions().setHas(listHeading));
    }

    private void checkList(Locator listHeading, Locator grid) {
        assertThat(listHeading).isVisible();
        assertThat(grid.getByRole(BUTTON, new Locator.GetByRoleOptions().setName(Texts.get(locale, "settings")))).isVisible();
        Locator table = grid.getByRole(TABLE);
        Locator emptyState = grid.getByText(Texts.get(locale, "noRecordsFound"), new Locator.GetByTextOptions().setExact(true));
        if (emptyState.count() > 0) {
            assertThat(emptyState).isVisible();
        } else {
            assertThat(table).isVisible();
        }
    }
}
