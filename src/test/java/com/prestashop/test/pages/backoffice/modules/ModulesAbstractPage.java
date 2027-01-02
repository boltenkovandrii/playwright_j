package com.prestashop.test.pages.backoffice.modules;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.prestashop.test.base.AllureArtifacts;
import com.prestashop.test.data.Texts;
import com.prestashop.test.pages.BasePage;
import com.prestashop.test.pages.backoffice.BaseBackofficePage;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static com.microsoft.playwright.options.AriaRole.LINK;
import static com.microsoft.playwright.options.WaitForSelectorState.HIDDEN;

public abstract class ModulesAbstractPage extends BaseBackofficePage {

    private final Locator tabsBar;
    private final Locator modulesTab;
    private final Locator alertsTab;
    private final Locator updatesTab;
    private final Locator uploadHeaderAction;
    private final Locator helpHeaderAction;
    private final Locator floatingActionsButton;
    private final Locator floatingActionsMenu;
    private final Locator uploadFloatingAction;
    private final Locator helpFloatingAction;

    protected ModulesAbstractPage(Page page, String locale) {
        super(page, locale);
        tabsBar = page.getByTestId("head_tabs");
        modulesTab = tabsBar.locator("#subtab-AdminModulesManage");
        alertsTab = tabsBar.locator("#subtab-AdminModulesNotifications");
        updatesTab = tabsBar.locator("#subtab-AdminModulesUpdates");
        Locator headerActions = page.locator(".header-toolbar .toolbar-icons");
        uploadHeaderAction = headerActions.getByRole(LINK, new Locator.GetByRoleOptions().setName(Texts.get(this.locale, "uploadAModule")));
        helpHeaderAction = headerActions.getByRole(LINK, new Locator.GetByRoleOptions().setName(Texts.get(this.locale, "help")).setExact(true));
        floatingActionsButton = page.locator("div.btn-floating > button");
        floatingActionsMenu = page.locator("div.btn-floating-container");
        uploadFloatingAction = floatingActionsMenu.getByRole(LINK, new Locator.GetByRoleOptions().setName(Texts.get(this.locale, "uploadAModule")));
        helpFloatingAction = floatingActionsMenu.getByRole(LINK, new Locator.GetByRoleOptions().setName(Texts.get(this.locale, "help")).setExact(true));
    }

    protected enum ModuleTab {
        MODULES,
        ALERTS,
        UPDATES
    }

    protected void checkHeaderActions() {
        if (page.viewportSize() == null || page.viewportSize().width >= BasePage.BOOTSTRAP_MD) {
            assertThat(uploadHeaderAction).isVisible();
            assertThat(helpHeaderAction).isVisible();
        } else {
            AllureArtifacts.screenshot(page, "Opening floating module actions");
            floatingActionsButton.click();
            assertThat(floatingActionsMenu).containsClass("show");
            assertThat(uploadFloatingAction).isVisible();
            assertThat(helpFloatingAction).isVisible();
            AllureArtifacts.screenshot(page, "Closing floating module actions");
            floatingActionsButton.click();
            floatingActionsMenu.waitFor(new Locator.WaitForOptions().setState(HIDDEN));
        }
    }

    protected void checkTabs(ModuleTab selectedTab) {
        assertThat(modulesTab).isVisible();
        assertThat(modulesTab).containsText(Texts.get(locale, "modules"));
        assertThat(alertsTab).isVisible();
        assertThat(alertsTab).containsText(Texts.get(locale, "alerts"));
        assertThat(updatesTab).isVisible();
        assertThat(updatesTab).containsText(Texts.get(locale, "updates"));
        Locator selectedTabLocator = switch (selectedTab) {
            case MODULES -> modulesTab;
            case ALERTS -> alertsTab;
            case UPDATES -> updatesTab;
        };
        assertThat(selectedTabLocator).containsClass("current");
    }

    public ModuleAlertsPage openAlerts() {
        AllureArtifacts.screenshot(page, "Opening Alerts module tab");
        alertsTab.click();
        return new ModuleAlertsPage(page, locale).verifyLoaded();
    }

    public ModuleUpdatesPage openUpdates() {
        AllureArtifacts.screenshot(page, "Opening Updates module tab");
        updatesTab.click();
        return new ModuleUpdatesPage(page, locale).verifyLoaded();
    }
}
