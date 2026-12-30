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

public class CategoriesPage extends BaseBackofficePage {

    private final Locator heading;
    private final Locator addCategoryLink;
    private final Locator floatingActionsButton;
    private final Locator floatingAddCategoryLink;
    private final Locator setCategoriesBlock;
    private final Locator learnMoreLink;
    private final Locator homeCategory;
    private final Locator homeEditAction;
    private final Locator averageProductsPerCategory;
    private final Locator categoriesListHeading;
    private final Locator settingsButton;
    private final Locator bulkActionsButton;
    private final Locator table;
    private final Locator searchButton;

    public CategoriesPage(Page page, String locale) {
        super(page, locale);
        heading = page.getByRole(HEADING, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "categories")).setLevel(1));
        addCategoryLink = page.locator("#page-header-desc-configuration-add");
        floatingActionsButton = page.locator("div.btn-floating > button");
        floatingAddCategoryLink = page.locator("#page-header-desc-floating-configuration-add");
        setCategoriesBlock = page.getByText(Texts.get(this.locale, "setCategories"), new Page.GetByTextOptions().setExact(true));
        learnMoreLink = page.getByRole(LINK, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "learnMore")).setExact(true));
        homeCategory = page.getByText(Texts.get(this.locale, "home"), new Page.GetByTextOptions().setExact(true));
        homeEditAction = homeCategory.locator("xpath=..").getByRole(LINK,
                new Locator.GetByRoleOptions().setName(Texts.get(this.locale, "edit")));
        averageProductsPerCategory = page.getByText(Texts.get(this.locale, "averageProductsPerCategory"), new Page.GetByTextOptions().setExact(true));
        categoriesListHeading = page.getByRole(HEADING, new Page.GetByRoleOptions()
                .setName(compile(".*" + Texts.get(this.locale, "categories") + " \\(.*")).setLevel(3));
        settingsButton = page.getByRole(BUTTON, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "settings")));
        bulkActionsButton = page.getByRole(BUTTON, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "bulkActions")));
        table = page.getByRole(TABLE);
        searchButton = table.getByRole(BUTTON, new Locator.GetByRoleOptions().setName(Texts.get(this.locale, "backofficeSearch")));
    }

    @Override
    public CategoriesPage verifyLoaded() {
        super.verifyLoaded();
        assertThat(page).hasURL(compile(".*/sell/catalog/categories(?:\\?.*)?"));
        assertThat(heading).isVisible();
        return this;
    }

    public CategoriesPage checkStructure() {
        AllureArtifacts.screenshot(page, "Checking categories page structure");
        assertThat(heading).isVisible();
        verifyAddCategoryAction();
        assertThat(setCategoriesBlock).isVisible();
        assertThat(learnMoreLink).isVisible();
        assertThat(homeCategory).isVisible();
        assertThat(homeEditAction).isVisible();
        assertThat(averageProductsPerCategory).isVisible();
        assertThat(categoriesListHeading).isVisible();
        assertThat(settingsButton).isVisible();
        assertThat(bulkActionsButton).isVisible();
        assertThat(table).isVisible();
        verifyColumn("id");
        verifyColumn("name");
        verifyColumn("description");
        verifyColumn("products");
        verifyColumn("position");
        verifyColumn("displayed");
        verifyColumn("actions");
        assertThat(table.getByRole(TEXTBOX)).not().hasCount(0);
        assertThat(searchButton).isVisible();
        return this;
    }

    private void verifyAddCategoryAction() {
        if (page.viewportSize() == null || page.viewportSize().width >= BasePage.BOOTSTRAP_MD) {
            assertThat(addCategoryLink).isVisible();
        } else {
            AllureArtifacts.screenshot(page, "Opening floating Categories action");
            floatingActionsButton.click();
            assertThat(floatingAddCategoryLink).isVisible();
            AllureArtifacts.screenshot(page, "Closing floating Categories action");
            floatingActionsButton.click();
        }
    }

    private void verifyColumn(String textKey) {
        assertThat(table.getByRole(COLUMNHEADER,
                new Locator.GetByRoleOptions().setName(Texts.get(locale, textKey)).setExact(true))).isVisible();
    }
}
