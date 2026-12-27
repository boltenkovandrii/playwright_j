package com.prestashop.test.pages.backoffice;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.prestashop.test.base.AllureArtifacts;
import com.prestashop.test.data.BackofficeModule;
import com.prestashop.test.data.Texts;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static com.microsoft.playwright.options.AriaRole.BUTTON;
import static com.microsoft.playwright.options.AriaRole.HEADING;
import static com.microsoft.playwright.options.AriaRole.LINK;
import static com.microsoft.playwright.options.AriaRole.TEXTBOX;
import static com.microsoft.playwright.options.WaitForSelectorState.VISIBLE;
import static java.util.regex.Pattern.compile;

public class ModuleManagerPage extends BaseBackofficePage {

    private final Locator heading;
    private final Locator searchGroup;
    private final Locator pstaggerWrapper;
    private final Locator textBox;
    private final Locator searchButton;
    private final Locator growlNotifications;
    private final Locator confirmationDialog;
    private final Locator confirmDisableButton;

    public ModuleManagerPage(Page page, String locale) {
        super(page, locale);
        heading = page.getByRole(HEADING, new Page.GetByRoleOptions().setName(Texts.get(locale, "moduleManagerHeading")).setLevel(1));
        searchGroup = page.locator("#search-input-group");
        pstaggerWrapper = searchGroup.locator(".pstaggerWrapper");
        textBox = searchGroup.getByRole(TEXTBOX);
        searchButton = page.locator("#module-search-button");
        growlNotifications = page.locator("#growls-default .growl-message");
        confirmationDialog = page.locator("div[role='dialog'][aria-modal=true]");
        confirmDisableButton = confirmationDialog.locator("a.module_action_modal_disable");
    }

    @Override
    public ModuleManagerPage verifyLoaded() {
        super.verifyLoaded();
        assertThat(page).hasURL(compile(".*/improve/modules/manage.*"));
        assertThat(heading).isVisible();
        return this;
    }

    public ModuleManagerPage checkStructure() {
        AllureArtifacts.screenshot(page, "Checking Module manager structure");
        assertThat(heading).isVisible();
        assertThat(page.getByRole(HEADING, new Page.GetByRoleOptions().setName(Texts.get(locale, "category")).setExact(true).setLevel(3))).isVisible();
        assertThat(page.getByRole(HEADING, new Page.GetByRoleOptions().setName(Texts.get(locale, "status")).setExact(true).setLevel(3))).isVisible();
        return this;
    }

    public ModuleManagerPage toggle(BackofficeModule module) {
        return toggle(module, null);
    }

    /**
     * Toggles the module and verifies the success notification for the action that was performed.
     */
    public ModuleManagerPage toggleAndVerifyNotification(BackofficeModule module) {
        String performedAction = isEnabled(module) ? Texts.get(locale, "disable") : Texts.get(locale, "enable");
        return toggle(module, Texts.get(locale, "moduleActionSucceeded").formatted(performedAction, module.technicalName()));
    }

    public ModuleManagerPage search(BackofficeModule module) {
        AllureArtifacts.screenshot(page, "Searching for module " + module.localizedName(locale));
        clearSearch();
        textBox.fill(module.localizedName(locale));
        searchButton.click();
        return this;
    }

    public ModuleManagerPage openConfiguration(BackofficeModule module) {
        card(module).getByRole(LINK, new Locator.GetByRoleOptions().setName(Texts.get(locale, "configure"))).click();
        return this;
    }

    public boolean isEnabled(BackofficeModule module) {
        return card(module).getByRole(BUTTON, new Locator.GetByRoleOptions().setName(Texts.get(locale, "disable"))).isVisible();
    }

    /**
     * Cleanup helper: searches for the module and enables it through the card action when it is disabled.
     */
    public ModuleManagerPage ensureEnabled(BackofficeModule module) {
        search(module);
        if (!isEnabled(module)) {
            toggle(module);
            search(module);
        }
        return this;
    }

    /**
     * Cleanup helper: reloads the page when the AUT left the module confirmation dialog mounted after an action.
     */
    public ModuleManagerPage refreshIfConfirmationRemains() {
        if (confirmationDialog.isVisible()) {
            AllureArtifacts.screenshot(page, "Refreshing Module manager with a leftover confirmation dialog");
            page.reload();
        }
        return this;
    }

    private ModuleManagerPage toggle(BackofficeModule module, String expectedNotification) {
        AllureArtifacts.screenshot(page, "Toggling module " + module.localizedName(locale));
        Locator moduleCard = card(module);
        String action = isEnabled(module) ? Texts.get(locale, "disable") : Texts.get(locale, "enable");
        String expectedAction = Texts.get(locale, "disable").equals(action) ? Texts.get(locale, "enable") : Texts.get(locale, "disable");
        AllureArtifacts.screenshot(moduleCard, "Setting module " + module.localizedName(locale) + " to state: " + action);
        moduleCard.getByRole(BUTTON, new Locator.GetByRoleOptions().setName(action)).click();
        // Disabling the module triggers a confirmation modal, so we need to handle it.
        // Note: enabling and then immediately disabling the module without re-opening the screen does not trigger opening the modal window for disable action,
        // so we need to re-open the module manager screen to restore the original state before the calling toggle() again.
        if (Texts.get(locale, "disable").equals(action)) {
            confirmationDialog.waitFor(new Locator.WaitForOptions().setState(VISIBLE));
            confirmDisableButton.waitFor(new Locator.WaitForOptions().setState(VISIBLE));
            page.waitForResponse(response -> response.url().contains("/action/disable/"), confirmDisableButton::click);
            verifyNotification(expectedNotification);
            // The AUT leaves the module confirmation modal mounted after the action, so refreshing the page as a workaround.
            page.reload();
        } else {
            verifyNotification(expectedNotification);
        }
        moduleCard.getByRole(BUTTON, new Locator.GetByRoleOptions().setName(expectedAction)).waitFor(new Locator.WaitForOptions().setState(VISIBLE));
        return verifyLoaded();
    }

    private void verifyNotification(String expectedNotification) {
        if (expectedNotification == null) {
            return;
        }
        Locator notification = growlNotifications.filter(new Locator.FilterOptions().setHasText(expectedNotification));
        assertThat(notification).containsText(expectedNotification);
    }

    /**
     * The module card is identified by the technical name, so the lookup does not depend on the back office language.
     */
    private Locator card(BackofficeModule module) {
        return page.locator("div.module-item[data-tech-name='" + module.technicalName() + "']");
    }

    private void clearSearch() {
        AllureArtifacts.screenshot(page, "Clearing search");
        // The pstagger plugin asynchronously replaces the original search input with a wrapped text box.
        // Wait for it before resolving the text box, otherwise the locator can resolve to the original input just before it is hidden.
        pstaggerWrapper.waitFor(new Locator.WaitForOptions().setState(VISIBLE));
        // If tags are present, click the first one to transform search to the text box, then clear the text box.
        // If no tags are present, the search is already in the text box.
        if (searchGroup.locator(".pstaggerTag").count() > 0) {
            searchGroup.locator(".pstaggerTag").first().click();
        }
        textBox.clear();
        AllureArtifacts.screenshot(page, "Search cleared");
    }
}
