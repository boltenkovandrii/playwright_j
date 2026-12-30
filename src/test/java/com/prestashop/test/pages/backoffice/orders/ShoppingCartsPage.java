package com.prestashop.test.pages.backoffice.orders;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.prestashop.test.base.AllureArtifacts;
import com.prestashop.test.data.Texts;
import com.prestashop.test.pages.backoffice.BaseBackofficePage;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static com.microsoft.playwright.options.AriaRole.BUTTON;
import static com.microsoft.playwright.options.AriaRole.COLUMNHEADER;
import static com.microsoft.playwright.options.AriaRole.HEADING;
import static com.microsoft.playwright.options.AriaRole.LINK;
import static com.microsoft.playwright.options.AriaRole.ROW;
import static java.util.regex.Pattern.compile;

public class ShoppingCartsPage extends BaseBackofficePage {

    private final Locator heading;
    private final Locator exportCartsAction;
    private final Locator helpLink;
    private final Locator toolbarMenuToggle;
    private final Locator addNewAction;
    private final Locator conversionRateKpi;
    private final Locator abandonedCartsKpi;
    private final Locator averageOrderValueKpi;
    private final Locator netProfitPerVisitorKpi;
    private final Locator listHeading;
    private final Locator table;
    private final Locator searchButton;
    private final Locator viewActions;
    private final Locator selectionCheckboxes;

    public ShoppingCartsPage(Page page, String locale) {
        super(page, locale);
        heading = page.getByRole(HEADING, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "shoppingCarts")).setLevel(1));
        exportCartsAction = page.getByRole(LINK, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "exportCarts")));
        helpLink = page.getByRole(LINK, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "help")).setExact(true));
        toolbarMenuToggle = page.getByRole(LINK, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "menu")).setExact(true));
        addNewAction = page.getByRole(LINK, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "addNewAction")));
        conversionRateKpi = page.getByText(Texts.get(this.locale, "conversionRate"), new Page.GetByTextOptions().setExact(true));
        abandonedCartsKpi = page.getByText(Texts.get(this.locale, "abandonedCarts"), new Page.GetByTextOptions().setExact(true));
        averageOrderValueKpi = page.getByText(Texts.get(this.locale, "averageOrderValue"), new Page.GetByTextOptions().setExact(true));
        netProfitPerVisitorKpi = page.getByText(Texts.get(this.locale, "netProfitPerVisitor"), new Page.GetByTextOptions().setExact(true));
        table = page.locator("#table-cart");
        listHeading = page.locator(".panel-heading").filter(new Locator.FilterOptions().setHasText(Texts.get(this.locale, "shoppingCarts")));
        searchButton = table.getByRole(BUTTON, new Locator.GetByRoleOptions().setName(Texts.get(this.locale, "backofficeSearch")));
        viewActions = table.getByRole(LINK, new Locator.GetByRoleOptions().setName(Texts.get(this.locale, "view")));
        selectionCheckboxes = table.locator("input[name='cartBox[]']");
    }

    @Override
    public ShoppingCartsPage verifyLoaded() {
        super.verifyLoaded();
        assertThat(page).hasURL(compile(".*controller=AdminCarts.*"));
        assertThat(heading).isVisible();
        return this;
    }

    public ShoppingCartsPage checkStructure() {
        AllureArtifacts.screenshot(page, "Checking shopping carts page structure");
        assertThat(heading).isVisible();
        verifyResponsiveToolbarActions();
        assertThat(addNewAction).hasCount(0);
        assertKpiVisible(conversionRateKpi, "conversionRate");
        assertKpiVisible(abandonedCartsKpi, "abandonedCarts");
        assertKpiVisible(averageOrderValueKpi, "averageOrderValue");
        assertKpiVisible(netProfitPerVisitorKpi, "netProfitPerVisitor");
        assertThat(listHeading).isVisible();
        assertThat(table).isVisible();
        verifyColumn("id");
        verifyColumn("orderId");
        verifyColumn("customer");
        verifyColumn("total");
        verifyColumn("carrier");
        verifyColumn("date");
        verifyColumn("online");
        assertThat(searchButton).isVisible();
        assertThat(viewActions).not().hasCount(0);
        verifyEachCartRowHasViewAction();
        assertThat(selectionCheckboxes).not().hasCount(0);
        return this;
    }

    private void verifyResponsiveToolbarActions() {
        if (page.viewportSize() == null || page.viewportSize().width >= BOOTSTRAP_MD) {
            assertThat(exportCartsAction).isVisible();
            assertThat(helpLink).isVisible();
        } else {
            AllureArtifacts.screenshot(page, "Opening Shopping Carts toolbar Menu");
            toolbarMenuToggle.click();
            assertThat(exportCartsAction).isVisible();
            assertThat(helpLink).isVisible();
            AllureArtifacts.screenshot(page, "Closing Shopping Carts toolbar Menu");
            toolbarMenuToggle.click();
        }
    }

    private void assertKpiVisible(Locator kpi, String textKey) {
        assertThat(kpi).isVisible();
        assertThat(kpi).containsText(Texts.get(locale, textKey));
    }

    private void verifyColumn(String textKey) {
        assertThat(table.getByRole(COLUMNHEADER, new Locator.GetByRoleOptions().setName(compile("^" + Texts.get(locale, textKey) + ".*")))).isVisible();
    }

    private void verifyEachCartRowHasViewAction() {
        for (Locator row : table.getByRole(ROW).all()) {
            Locator rowViewAction = row.getByRole(LINK, new Locator.GetByRoleOptions().setName(Texts.get(locale, "view")));
            if (rowViewAction.count() > 0) {
                assertThat(rowViewAction).isVisible();
            }
        }
    }

}
