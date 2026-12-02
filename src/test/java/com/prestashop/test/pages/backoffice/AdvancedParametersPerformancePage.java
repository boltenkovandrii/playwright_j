package com.prestashop.test.pages.backoffice;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.prestashop.test.base.AllureArtifacts;
import com.prestashop.test.components.BackofficeMenu;
import com.prestashop.test.data.Texts;
import org.junit.jupiter.api.Assertions;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static com.microsoft.playwright.options.AriaRole.BUTTON;
import static com.microsoft.playwright.options.AriaRole.COMBOBOX;
import static com.microsoft.playwright.options.AriaRole.HEADING;
import static java.util.regex.Pattern.compile;

public class AdvancedParametersPerformancePage extends BaseBackofficePage {

    private final String locale;
    private final Locator heading;
    private final Locator smartyHeading;
    private final Locator debugModeHeading;
    private final Locator cachingHeading;
    private final Locator smartyCache;
    private final Locator templateCompilation;
    private final Locator useCache;
    private final Locator saveButtons;

    public AdvancedParametersPerformancePage(Page page, String locale) {
        super(page, locale);
        this.locale = locale == null ? "en" : locale;
        heading = page.getByRole(HEADING, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "performance")).setLevel(1));
        smartyHeading = page.getByRole(HEADING, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "smarty")).setLevel(3));
        debugModeHeading = page.getByRole(HEADING, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "debugMode")).setLevel(3));
        cachingHeading = page.getByRole(HEADING, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "caching")).setLevel(3));
        smartyCache = page.getByTestId("smarty_cache");
        templateCompilation = page.getByRole(COMBOBOX, new Page.GetByRoleOptions().setName("Template compilation"));
        useCache = page.getByTestId("caching_use_cache");
        saveButtons = page.getByRole(BUTTON, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "save")));
    }

    @Override
    public AdvancedParametersPerformancePage open() {
        new DashboardPage(page, locale).open();
        new BackofficeMenu(page, locale).openAdvancedPerformance();
        return verifyLoaded();
    }

    @Override
    public AdvancedParametersPerformancePage verifyLoaded() {
        super.verifyLoaded();
        assertThat(page).hasURL(compile(".*/configure/advanced/performance/.*"));
        assertThat(heading).isVisible();
        return this;
    }

    public AdvancedParametersPerformancePage checkStructure() {
        AllureArtifacts.screenshot(page, "Checking performance settings");
        assertThat(smartyHeading).isVisible();
        assertThat(debugModeHeading).isVisible();
        assertThat(cachingHeading).isVisible();
        assertThat(smartyCache).isVisible();
        assertThat(templateCompilation).isVisible();
        assertThat(useCache).isVisible();
        Assertions.assertTrue(saveButtons.count() > 0, "Performance settings should expose save actions");
        return this;
    }
}
