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
import static java.util.regex.Pattern.compile;

public class FilesPage extends BaseBackofficePage {

    private final Locator heading;
    private final Locator addFileAction;
    private final Locator floatingActionsButton;
    private final Locator floatingAddFileAction;
    private final Locator filesListHeading;
    private final Locator settingsButton;
    private final Locator table;
    private final Locator learnMoreLink;
    private final Locator emptyStateAddFileLink;

    public FilesPage(Page page, String locale) {
        super(page, locale);
        heading = page.getByRole(HEADING, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "files")).setLevel(1));
        addFileAction = page.locator("#page-header-desc-configuration-add");
        floatingActionsButton = page.locator("div.btn-floating > button");
        floatingAddFileAction = page.locator("#page-header-desc-floating-configuration-add");
        filesListHeading = page.getByRole(HEADING, new Page.GetByRoleOptions().setName(compile(".*" + Texts.get(this.locale, "files") + " \\(.*"))
                .setLevel(3));
        settingsButton = page.getByRole(BUTTON, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "settings")));
        table = page.getByRole(TABLE);
        learnMoreLink = table.getByRole(LINK, new Locator.GetByRoleOptions().setName(Texts.get(this.locale, "learnMore")).setExact(true));
        emptyStateAddFileLink = table.getByRole(LINK, new Locator.GetByRoleOptions().setName(Texts.get(this.locale, "addNewFile")));
    }

    @Override
    public FilesPage verifyLoaded() {
        super.verifyLoaded();
        assertThat(heading).isVisible();
        return this;
    }

    public FilesPage checkStructure() {
        AllureArtifacts.screenshot(page, "Checking files page structure");
        assertThat(heading).isVisible();
        verifyAddFileAction();
        assertThat(filesListHeading).isVisible();
        assertThat(settingsButton).isVisible();
        if (table.isVisible() && table.getByRole(COLUMNHEADER).count() > 0) {
            assertThat(table.getByRole(COLUMNHEADER)).not().hasCount(0);
        } else {
            assertThat(learnMoreLink).isVisible();
            assertThat(emptyStateAddFileLink).isVisible();
        }
        return this;
    }

    private void verifyAddFileAction() {
        if (page.viewportSize() == null || page.viewportSize().width >= BasePage.BOOTSTRAP_MD) {
            assertThat(addFileAction).isVisible();
        } else {
            AllureArtifacts.screenshot(page, "Opening floating Files action");
            floatingActionsButton.click();
            assertThat(floatingAddFileAction).isVisible();
            AllureArtifacts.screenshot(page, "Closing floating Files action");
            floatingActionsButton.click();
        }
    }
}
