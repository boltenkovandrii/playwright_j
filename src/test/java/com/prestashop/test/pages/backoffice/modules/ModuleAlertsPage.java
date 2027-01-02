package com.prestashop.test.pages.backoffice.modules;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.prestashop.test.base.AllureArtifacts;
import com.prestashop.test.data.Texts;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static com.microsoft.playwright.options.AriaRole.HEADING;
import static java.util.regex.Pattern.compile;

public class ModuleAlertsPage extends ModulesAbstractPage {

    private final Locator heading;
    private final Locator notificationList;

    public ModuleAlertsPage(Page page, String locale) {
        super(page, locale);
        heading = page.getByRole(HEADING, new Page.GetByRoleOptions()
                .setName(Texts.get(this.locale, "moduleNotificationsHeading"))
                .setLevel(1));
        notificationList = page.locator("#modules-list-container-notification");
    }

    @Override
    public ModuleAlertsPage verifyLoaded() {
        super.verifyLoaded();
        assertThat(page).hasURL(compile(".*/improve/modules/alerts.*"));
        assertThat(heading).isVisible();
        return this;
    }

    public ModuleAlertsPage checkStructure() {
        AllureArtifacts.screenshot(page, "Checking module notifications structure");
        assertThat(heading).isVisible();
        checkHeaderActions();
        checkTabs(ModuleTab.ALERTS);
        assertThat(notificationList).isVisible();
        return this;
    }
}
