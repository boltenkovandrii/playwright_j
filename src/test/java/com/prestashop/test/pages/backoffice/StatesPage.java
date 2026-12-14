package com.prestashop.test.pages.backoffice;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.prestashop.test.base.AllureArtifacts;
import com.prestashop.test.data.Texts;
import com.prestashop.test.pages.BasePage;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static com.microsoft.playwright.options.AriaRole.LINK;
import static com.microsoft.playwright.options.AriaRole.HEADING;
import static com.microsoft.playwright.options.AriaRole.TABLE;
import static java.util.regex.Pattern.compile;

public class StatesPage extends LocationsAbstractPage {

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

    @Override
    public StatesPage checkStructure() {
        AllureArtifacts.screenshot(page, "Checking states list structure");
        super.checkStructure();
        assertThat(heading).isVisible();
        verifyLegacyAddNewStateAction();
        assertThat(table).isVisible();
        return this;
    }

    private void verifyLegacyAddNewStateAction() {
        if (page.viewportSize() != null && page.viewportSize().width < BasePage.TABLET) {
            // The legacy AUT page does not render this action below the tablet breakpoint.
            AllureArtifacts.screenshot(page, "Add action not rendered on narrow viewport: Add new state");
        } else {
            assertThat(page.getByRole(LINK, new Page.GetByRoleOptions().setName(Texts.get(locale, "addNewState")))).isVisible();
        }
    }
}
