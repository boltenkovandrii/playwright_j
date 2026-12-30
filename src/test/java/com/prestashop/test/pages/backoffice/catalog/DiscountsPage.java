package com.prestashop.test.pages.backoffice.catalog;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.prestashop.test.base.AllureArtifacts;
import com.prestashop.test.data.Texts;
import com.prestashop.test.pages.BasePage;
import com.prestashop.test.pages.backoffice.BaseBackofficePage;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static com.microsoft.playwright.options.AriaRole.COLUMNHEADER;
import static com.microsoft.playwright.options.AriaRole.HEADING;
import static com.microsoft.playwright.options.AriaRole.LINK;
import static com.microsoft.playwright.options.AriaRole.TABLE;
import static java.util.regex.Pattern.compile;

public class DiscountsPage extends BaseBackofficePage {

    private final Locator heading;
    private final Locator addCartRuleAction;
    private final Locator menuToggle;
    private final Locator toolbarActions;
    private final Locator table;
    private final Locator noRecordsFound;

    public DiscountsPage(Page page, String locale) {
        super(page, locale);
        heading = page.getByRole(HEADING, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "cartRules")).setLevel(1));
        addCartRuleAction = page.getByRole(LINK, new Page.GetByRoleOptions().setName(compile(".*" + Texts.get(this.locale, "addNewCartRule") + ".*")));
        menuToggle = page.getByRole(LINK, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "menu")).setExact(true));
        toolbarActions = page.locator("#toolbar-nav");
        table = page.getByRole(TABLE);
        noRecordsFound = page.getByText(Texts.get(this.locale, "noRecordsFound"), new Page.GetByTextOptions().setExact(true));
    }

    @Override
    public DiscountsPage verifyLoaded() {
        super.verifyLoaded();
        assertThat(heading).isVisible();
        return this;
    }

    public DiscountsPage checkStructure() {
        AllureArtifacts.screenshot(page, "Checking cart rules page structure");
        assertThat(heading).isVisible();
        verifyAddCartRuleAction();
        if (table.isVisible() && table.getByRole(COLUMNHEADER).count() > 0) {
            verifyColumn("id");
            verifyColumn("name");
            verifyColumn("priority");
            verifyColumn("code");
            verifyColumn("quantity");
            verifyColumn("expirationDate");
            verifyColumn("status");
        } else {
            assertThat(noRecordsFound).isVisible();
        }
        return this;
    }

    private void verifyAddCartRuleAction() {
        if (page.viewportSize() == null || page.viewportSize().width >= BasePage.TABLET) {
            assertThat(addCartRuleAction).isVisible();
        } else {
            AllureArtifacts.screenshot(page, "Opening Discounts toolbar Menu");
            menuToggle.click();
            assertThat(addCartRuleAction).isVisible();
            assertThat(toolbarActions).containsClass("in");
            AllureArtifacts.screenshot(page, "Closing Discounts toolbar Menu");
            menuToggle.click();
            toolbarActions.waitFor(new Locator.WaitForOptions().setState(com.microsoft.playwright.options.WaitForSelectorState.HIDDEN));
        }
    }

    private void verifyColumn(String textKey) {
        assertThat(table.getByRole(COLUMNHEADER, new Locator.GetByRoleOptions().setName(compile("^" + Texts.get(locale, textKey) + ".*")))).isVisible();
    }
}
