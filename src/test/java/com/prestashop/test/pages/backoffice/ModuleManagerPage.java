package com.prestashop.test.pages.backoffice;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.prestashop.test.base.AllureArtifacts;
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
    private final Locator textBox;
    private final Locator searchButton;
    private final Locator notification;


    public ModuleManagerPage(Page page, String locale) {
        super(page, locale);
        heading = page.getByRole(HEADING, new Page.GetByRoleOptions().setName(Texts.get(locale, "moduleManagerHeading")).setLevel(1));
        searchGroup = page.locator("#search-input-group");
        textBox = searchGroup.getByRole(TEXTBOX);
        searchButton = page.locator("#module-search-button");
        notification = page.locator("#growls-default .growl-message");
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

    public ModuleManagerPage toggle(String moduleName) {
        return toggle(moduleName, null);
    }

    public ModuleManagerPage toggle(String moduleName, String expectedNotification) {
        AllureArtifacts.screenshot(page, "Toggling module " + moduleName);
        Locator card = module(moduleName).locator("xpath=../..");
        String action = isEnabled(moduleName) ? Texts.get(locale, "disable") : Texts.get(locale, "enable");
        String expectedAction = Texts.get(locale, "disable").equals(action) ? Texts.get(locale, "enable") : Texts.get(locale, "disable");
        AllureArtifacts.screenshot(card, "Setting module " + moduleName + " to state: " + action);
        Locator actionButton = card.getByRole(BUTTON, new Locator.GetByRoleOptions().setName(action));
        actionButton.click();
        // Disabling the module triggers a confirmation modal, so we need to handle it.
        // Note: enabling and then immediately disabling the module without re-opening the screen does not trigger opening the modal window for disable action,
        // so we need to re-open the module manager screen to restore the original state before the calling toggle() again.
        if (Texts.get(locale, "disable").equals(action)) {
            Locator dialog = page.locator("div[role='dialog'][aria-modal=true]");
            dialog.waitFor(new Locator.WaitForOptions().setState(VISIBLE));
            Locator confirmationLButton = dialog.locator("a.module_action_modal_disable");
            confirmationLButton.waitFor(new Locator.WaitForOptions().setState(VISIBLE));
            page.waitForResponse(response -> response.url().contains("/action/disable/"), confirmationLButton::click);
            verifyNotification(expectedNotification);
            // The AUT leaves the module confirmation modal mounted after the action. so refreshing the page as a workaround.
            page.reload();
        } else {
            verifyNotification(expectedNotification);
        }
        card.getByRole(BUTTON, new Locator.GetByRoleOptions().setName(expectedAction))
                .waitFor(new Locator.WaitForOptions().setState(VISIBLE));
        return verifyLoaded();
    }

    private void verifyNotification(String expectedNotification) {
        if (expectedNotification == null) {
            return;
        }
        Locator growl = notification.filter(new Locator.FilterOptions().setHasText(expectedNotification));
        assertThat(growl).containsText(expectedNotification);
    }

    public ModuleManagerPage search(String moduleName) {
        AllureArtifacts.screenshot(page, "Searching for module " + moduleName);
        clearSearch();
        textBox.fill(moduleName);
        searchButton.click();
        return this;
    }

    public ModuleManagerPage openConfiguration(String moduleName) {
        Locator card = module(moduleName).locator("xpath=../..");
        card.getByRole(LINK, new Locator.GetByRoleOptions().setName(Texts.get(locale, "configure"))).click();
        return this;
    }

    public boolean isEnabled(String moduleName) {
        Locator card = module(moduleName).locator("xpath=../..");
        return card.getByRole(BUTTON, new Locator.GetByRoleOptions().setName(Texts.get(locale, "disable"))).isVisible();
    }

    private Locator module(String moduleName) {
        return page.getByRole(HEADING, new Page.GetByRoleOptions().setName(moduleName).setLevel(3));
    }

    private void clearSearch() {
        AllureArtifacts.screenshot(page, "Clearing search");
        // If tags are present, click the first one to transform search to the text box, then clear the text box.
        // If no tags are present, the search is already in the text box.
        if (searchGroup.locator(".pstaggerTag").count() > 0) {
            searchGroup.locator(".pstaggerTag").first().click();
        }
        textBox.clear();
        AllureArtifacts.screenshot(page, "Search cleared");
    }
}
