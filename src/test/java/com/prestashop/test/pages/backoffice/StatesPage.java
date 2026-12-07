package com.prestashop.test.pages.backoffice;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.prestashop.test.base.AllureArtifacts;
import com.prestashop.test.data.Texts;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static com.microsoft.playwright.options.AriaRole.HEADING;
import static com.microsoft.playwright.options.AriaRole.TABLE;
import static java.util.regex.Pattern.compile;

public class StatesPage extends BaseBackofficePage {

    private final Locator heading;
    private final Locator table;

    public StatesPage(Page page, String locale) {
        super(page, locale);
        heading = page.getByRole(HEADING, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "states")).setLevel(1));
        table = page.getByRole(TABLE);
    }

    @Override
    public StatesPage verifyLoaded() {
        super.verifyLoaded();
        assertThat(page).hasURL(compile(".*controller=AdminStates.*"));
        assertThat(heading).isVisible();
        return this;
    }

    public StatesPage checkStructure() {
        AllureArtifacts.screenshot(page, "Checking states list structure");
        assertThat(heading).isVisible();
        // Legacy page: the add action is only rendered on tablet-wide viewports (see verifyLegacyAddNewAction).
        verifyLegacyAddNewAction("Add new state");
        assertThat(table).isVisible();
        return this;
    }
}
