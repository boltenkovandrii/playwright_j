package com.prestashop.test.pages.backoffice.catalog;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.prestashop.test.base.AllureArtifacts;
import com.prestashop.test.data.Texts;
import com.prestashop.test.pages.BasePage;
import com.prestashop.test.pages.backoffice.BaseBackofficePage;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static com.microsoft.playwright.options.AriaRole.BUTTON;
import static com.microsoft.playwright.options.AriaRole.COLUMNHEADER;
import static com.microsoft.playwright.options.AriaRole.HEADING;
import static com.microsoft.playwright.options.AriaRole.LINK;
import static com.microsoft.playwright.options.AriaRole.TABLE;
import static com.microsoft.playwright.options.AriaRole.TEXTBOX;
import static java.util.regex.Pattern.compile;

public class FeaturesPage extends BaseBackofficePage {

    private final Locator heading;
    private final Locator addFeatureAction;
    private final Locator addFeatureValueAction;
    private final Locator menuToggle;
    private final Locator tabBar;
    private final Locator featuresTab;
    private final Locator table;
    private final Locator searchButton;
    private final Locator bulkActionsButton;

    public FeaturesPage(Page page, String locale) {
        super(page, locale);
        heading = page.getByRole(HEADING, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "features")).setLevel(1));
        addFeatureAction = page.locator("#page-header-desc-feature-new_feature");
        addFeatureValueAction = page.locator("#page-header-desc-feature-new_feature_value");
        menuToggle = page.getByRole(LINK, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "menu")).setExact(true));
        tabBar = page.getByTestId("head_tabs");
        featuresTab = tabBar.getByRole(LINK, new Locator.GetByRoleOptions().setName(Texts.get(this.locale, "features")).setExact(true));
        table = page.getByRole(TABLE);
        searchButton = table.getByRole(BUTTON, new Locator.GetByRoleOptions().setName(Texts.get(this.locale, "backofficeSearch")));
        bulkActionsButton = page.getByRole(BUTTON, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "bulkActions")));
    }

    @Override
    public FeaturesPage verifyLoaded() {
        super.verifyLoaded();
        assertThat(heading).isVisible();
        return this;
    }

    public FeaturesPage checkStructure() {
        AllureArtifacts.screenshot(page, "Checking features page structure");
        assertThat(heading).isVisible();
        verifyToolbarActions();
        assertThat(featuresTab).containsClass("current");
        assertThat(table).isVisible();
        verifyColumn("id");
        verifyColumn("name");
        verifyColumn("values");
        verifyColumn("position");
        assertThat(table.getByRole(TEXTBOX)).not().hasCount(0);
        assertThat(searchButton).isVisible();
        assertThat(bulkActionsButton).isVisible();
        return this;
    }

    private void verifyToolbarActions() {
        if (page.viewportSize() == null || page.viewportSize().width >= BasePage.TABLET) {
            assertThat(addFeatureAction).isVisible();
            assertThat(addFeatureValueAction).isVisible();
        } else {
            AllureArtifacts.screenshot(page, "Opening Features toolbar Menu");
            menuToggle.click();
            assertThat(addFeatureAction).isVisible();
            assertThat(addFeatureValueAction).isVisible();
            AllureArtifacts.screenshot(page, "Closing Features toolbar Menu");
            menuToggle.click();
        }
    }

    private void verifyColumn(String textKey) {
        assertThat(table.getByRole(COLUMNHEADER, new Locator.GetByRoleOptions().setName(compile("^" + Texts.get(locale, textKey) + ".*")))).isVisible();
    }
}
