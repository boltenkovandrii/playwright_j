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

public class AttributesPage extends BaseBackofficePage {

    private final Locator heading;
    private final Locator addAttributeAction;
    private final Locator addValueAction;
    private final Locator menuToggle;
    private final Locator tabBar;
    private final Locator attributesTab;
    private final Locator featuresTab;
    private final Locator table;

    public AttributesPage(Page page, String locale) {
        super(page, locale);
        heading = page.getByRole(HEADING, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "attributes")).setLevel(1));
        addAttributeAction = page.getByRole(LINK, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "addNewAttribute")));
        addValueAction = page.getByRole(LINK, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "addNewValue")));
        menuToggle = page.getByRole(LINK, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "menu")).setExact(true));
        tabBar = page.getByTestId("head_tabs");
        attributesTab = tabBar.getByRole(LINK, new Locator.GetByRoleOptions().setName(Texts.get(this.locale, "attributes")).setExact(true));
        featuresTab = tabBar.getByRole(LINK, new Locator.GetByRoleOptions().setName(Texts.get(this.locale, "features")).setExact(true));
        table = page.getByRole(TABLE);
    }

    @Override
    public AttributesPage verifyLoaded() {
        super.verifyLoaded();
        assertThat(heading).isVisible();
        return this;
    }

    public AttributesPage checkStructure() {
        AllureArtifacts.screenshot(page, "Checking attributes page structure");
        assertThat(heading).isVisible();
        verifyToolbarActions();
        assertThat(attributesTab).isVisible();
        assertThat(attributesTab).containsClass("current");
        assertThat(featuresTab).isVisible();
        assertThat(table).isVisible();
        verifyColumn("id");
        verifyColumn("name");
        verifyColumn("values");
        verifyColumn("position");
        return this;
    }

    public FeaturesPage openFeaturesTab() {
        featuresTab.click();
        return new FeaturesPage(page, locale).verifyLoaded();
    }

    private void verifyToolbarActions() {
        if (page.viewportSize() == null || page.viewportSize().width >= BasePage.TABLET) {
            assertThat(addAttributeAction).isVisible();
            assertThat(addValueAction).isVisible();
        } else {
            AllureArtifacts.screenshot(page, "Opening Attributes toolbar Menu");
            menuToggle.click();
            assertThat(addAttributeAction).isVisible();
            assertThat(addValueAction).isVisible();
            AllureArtifacts.screenshot(page, "Closing Attributes toolbar Menu");
            menuToggle.click();
        }
    }

    private void verifyColumn(String textKey) {
        assertThat(table.getByRole(COLUMNHEADER, new Locator.GetByRoleOptions().setName(compile("^" + Texts.get(locale, textKey) + ".*")))).isVisible();
    }
}
