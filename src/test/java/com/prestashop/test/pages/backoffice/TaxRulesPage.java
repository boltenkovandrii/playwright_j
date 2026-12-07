package com.prestashop.test.pages.backoffice;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.prestashop.test.base.AllureArtifacts;
import com.prestashop.test.data.Texts;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static com.microsoft.playwright.options.AriaRole.BUTTON;
import static com.microsoft.playwright.options.AriaRole.COLUMNHEADER;
import static com.microsoft.playwright.options.AriaRole.HEADING;
import static com.microsoft.playwright.options.AriaRole.TABLE;
import static java.util.regex.Pattern.compile;

public class TaxRulesPage extends BaseBackofficePage {

    private final Locator heading;
    private final Locator table;
    private final Locator idColumn;
    private final Locator nameColumn;
    private final Locator enabledColumn;
    private final Locator searchButton;

    public TaxRulesPage(Page page, String locale) {
        super(page, locale);
        heading = page.getByRole(HEADING, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "taxRules")).setLevel(1));
        table = page.getByRole(TABLE);
        idColumn = table.getByRole(COLUMNHEADER, new Locator.GetByRoleOptions().setName("ID"));
        nameColumn = table.getByRole(COLUMNHEADER, new Locator.GetByRoleOptions().setName("Name"));
        enabledColumn = table.getByRole(COLUMNHEADER, new Locator.GetByRoleOptions().setName("Enabled"));
        searchButton = table.getByRole(BUTTON, new Locator.GetByRoleOptions().setName("Search"));
    }

    @Override
    public TaxRulesPage verifyLoaded() {
        super.verifyLoaded();
        assertThat(page).hasURL(compile(".*controller=AdminTaxRulesGroup.*"));
        assertThat(heading).isVisible();
        return this;
    }

    public TaxRulesPage checkStructure() {
        AllureArtifacts.screenshot(page, "Checking tax rules structure");
        assertThat(heading).isVisible();
        // Legacy page: the add action is only rendered on tablet-wide viewports (see verifyLegacyAddNewAction).
        verifyLegacyAddNewAction("Add new tax rules group");
        assertThat(table).isVisible();
        assertThat(idColumn).isVisible();
        assertThat(nameColumn).isVisible();
        assertThat(enabledColumn).isVisible();
        assertThat(searchButton).isVisible();
        return this;
    }
}
