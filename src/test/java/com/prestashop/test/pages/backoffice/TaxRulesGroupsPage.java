package com.prestashop.test.pages.backoffice;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.prestashop.test.base.AllureArtifacts;
import com.prestashop.test.data.Texts;
import com.prestashop.test.pages.BasePage;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static com.microsoft.playwright.options.AriaRole.BUTTON;
import static com.microsoft.playwright.options.AriaRole.COLUMNHEADER;
import static com.microsoft.playwright.options.AriaRole.HEADING;
import static com.microsoft.playwright.options.AriaRole.LINK;
import static com.microsoft.playwright.options.AriaRole.TABLE;
import static java.util.regex.Pattern.compile;

public class TaxRulesGroupsPage extends TaxesAbstractPage {

    private final Locator heading;
    private final Locator table;
    private final Locator idColumn;
    private final Locator nameColumn;
    private final Locator enabledColumn;
    private final Locator searchButton;

    public TaxRulesGroupsPage(Page page, String locale) {
        super(page, locale);
        heading = page.getByRole(HEADING, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "taxRules")).setLevel(1));
        table = page.getByRole(TABLE);
        idColumn = table.getByRole(COLUMNHEADER, new Locator.GetByRoleOptions().setName(Texts.get(this.locale, "id")));
        nameColumn = table.getByRole(COLUMNHEADER, new Locator.GetByRoleOptions().setName(Texts.get(this.locale, "name")));
        enabledColumn = table.getByRole(COLUMNHEADER, new Locator.GetByRoleOptions().setName(Texts.get(this.locale, "enabled")));
        searchButton = table.getByRole(BUTTON, new Locator.GetByRoleOptions().setName(Texts.get(this.locale, "backofficeSearch")));
    }

    @Override
    public TaxRulesGroupsPage verifyLoaded() {
        super.verifyLoaded();
        assertThat(page).hasURL(compile(".*controller=AdminTaxRulesGroup.*"));
        assertThat(heading).isVisible();
        return this;
    }

    @Override
    public TaxRulesGroupsPage checkStructure() {
        AllureArtifacts.screenshot(page, "Checking tax rules structure");
        super.checkStructure();
        assertThat(heading).isVisible();
        verifyLegacyAddNewTaxRulesGroupAction();
        assertThat(table).isVisible();
        assertThat(idColumn).isVisible();
        assertThat(nameColumn).isVisible();
        assertThat(enabledColumn).isVisible();
        assertThat(searchButton).isVisible();
        return this;
    }

    private void verifyLegacyAddNewTaxRulesGroupAction() {
        if (page.viewportSize() != null && page.viewportSize().width < BasePage.TABLET) {
            // The legacy AUT page does not render this action below the tablet breakpoint.
            AllureArtifacts.screenshot(page, "Add action not rendered on narrow viewport: Add new tax rules group");
        } else {
            assertThat(page.getByRole(LINK, new Page.GetByRoleOptions().setName(Texts.get(locale, "addNewTaxRulesGroup")))).isVisible();
        }
    }
}
