package com.prestashop.test.pages.backoffice;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.prestashop.test.base.AllureArtifacts;
import com.prestashop.test.data.Texts;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static com.microsoft.playwright.options.AriaRole.CELL;
import static com.microsoft.playwright.options.AriaRole.HEADING;
import static com.microsoft.playwright.options.AriaRole.TABLE;
import static java.util.regex.Pattern.compile;

public class TaxesPage extends BaseBackofficePage {

    private static final String FRENCH_VAT_20 = "TVA FR 20%";

    private final Locator heading;
    private final Locator table;
    private final Locator frenchVat20;

    public TaxesPage(Page page, String locale) {
        super(page, locale);
        heading = page.getByRole(HEADING, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "taxes")).setLevel(1));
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

    public TaxesPage checkStructure() {
        AllureArtifacts.screenshot(page, "Checking taxes list structure");
        assertThat(heading).isVisible();
        assertThat(table).isVisible();
        assertThat(frenchVat20).isVisible();
        return this;
    }
}
