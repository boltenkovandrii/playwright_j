package com.prestashop.test.pages.backoffice;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.prestashop.test.base.AllureArtifacts;
import com.prestashop.test.components.BackofficeMenu;
import com.prestashop.test.data.Texts;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static com.microsoft.playwright.options.AriaRole.HEADING;
import static java.util.regex.Pattern.compile;

public class AdvancedParametersInformationPage extends BaseBackofficePage {

    private final String locale;
    private final Locator heading;
    private final Locator configurationInformation;
    private final Locator serverInformation;
    private final Locator databaseInformation;
    private final Locator prestaShopVersion;
    private final Locator phpVersion;
    private final Locator serverSoftwareVersion;

    public AdvancedParametersInformationPage(Page page, String locale) {
        super(page, locale);
        this.locale = locale == null ? "en" : locale;
        heading = page.getByRole(HEADING, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "information")).setLevel(1));
        configurationInformation = page.getByRole(HEADING, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "configurationInformation")).setLevel(3));
        serverInformation = page.getByRole(HEADING, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "serverInformation")).setLevel(3));
        databaseInformation = page.getByRole(HEADING, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "databaseInformation")).setLevel(3));
        prestaShopVersion = page.locator("p").filter(new Locator.FilterOptions().setHasText(Texts.get(this.locale, "prestaShopVersion")));
        phpVersion = page.locator("p").filter(new Locator.FilterOptions().setHasText(Texts.get(this.locale, "phpVersion")));
        serverSoftwareVersion = page.locator("p").filter(new Locator.FilterOptions().setHasText(Texts.get(this.locale, "serverSoftwareVersion")));
    }

    @Override
    public AdvancedParametersInformationPage open() {
        new DashboardPage(page, locale).open();
        new BackofficeMenu(page, locale).openAdvancedInformation();
        return verifyLoaded();
    }

    @Override
    public AdvancedParametersInformationPage verifyLoaded() {
        super.verifyLoaded();
        assertThat(page).hasURL(compile(".*/configure/advanced/system-information/.*"));
        assertThat(heading).isVisible();
        return this;
    }

    public AdvancedParametersInformationPage checkStructure() {
        AllureArtifacts.screenshot(page, "Checking system information page");
        new BackofficeMenu(page, locale).verifyAdvancedParametersMenu();
        assertThat(configurationInformation).isVisible();
        assertThat(serverInformation).isVisible();
        assertThat(databaseInformation).isVisible();
        assertThat(prestaShopVersion).hasCount(1);
        assertThat(prestaShopVersion).containsText(compile("\\d+\\.\\d+\\.\\d+"));
        assertThat(phpVersion).hasCount(1);
        assertThat(phpVersion).containsText(compile("\\d+\\.\\d+"));
        assertThat(serverSoftwareVersion).hasCount(1);
        assertThat(serverSoftwareVersion).containsText(compile("Server software version:\\s*\\S+"));
        return this;
    }
}
