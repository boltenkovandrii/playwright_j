package com.prestashop.test.pages.backoffice;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.prestashop.test.base.AllureArtifacts;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static com.microsoft.playwright.options.AriaRole.BUTTON;
import static com.microsoft.playwright.options.AriaRole.HEADING;
import static com.microsoft.playwright.options.WaitForSelectorState.VISIBLE;
import static java.util.regex.Pattern.compile;

public class ModuleManagerPage extends BaseBackofficePage {

    private final Locator heading;

    public ModuleManagerPage(Page page, String locale) {
        super(page, locale);
        heading = page.getByRole(HEADING, new Page.GetByRoleOptions().setName("Module manager").setLevel(1));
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
        assertThat(page.getByRole(HEADING, new Page.GetByRoleOptions().setName("Category").setExact(true).setLevel(3))).isVisible();
        assertThat(page.getByRole(HEADING, new Page.GetByRoleOptions().setName("Status").setExact(true).setLevel(3))).isVisible();
        return this;
    }

    public ModuleManagerPage search(String moduleName) {
        AllureArtifacts.screenshot(page, "Searching for module " + moduleName);
        Locator searchGroup = page.locator("#search-input-group");
        clearSearch(searchGroup);
        Locator textBox = searchGroup.getByRole(com.microsoft.playwright.options.AriaRole.TEXTBOX);
        if (!textBox.isVisible()) {
            page.locator("#module-search-button").click();
        }
        textBox.fill(moduleName);
        page.locator("#module-search-button").click();
        return this;
    }

    public Locator module(String moduleName) {
        return page.getByRole(HEADING, new Page.GetByRoleOptions().setName(moduleName).setLevel(3));
    }

    public boolean isEnabled(String moduleName) {
        Locator card = module(moduleName).locator("xpath=../..");
        return card.getByRole(BUTTON,
                new Locator.GetByRoleOptions().setName("Disable")).isVisible();
    }

    public ModuleManagerPage toggle(String moduleName) {
        Locator card = module(moduleName).locator("xpath=../..");
        String action = isEnabled(moduleName) ? "Disable" : "Enable";
        card.getByRole(BUTTON, new Locator.GetByRoleOptions().setName(action)).click();
        if ("Disable".equals(action)) {
            Locator dialog = page.locator("[role='dialog']:visible");
            dialog.waitFor(new Locator.WaitForOptions().setState(VISIBLE));
            Locator confirmationLink = dialog.locator("a");
            confirmationLink.waitFor(new Locator.WaitForOptions().setState(VISIBLE));
            dialog.locator("a[href*='/action/disable/']").click();
            page.waitForURL("**/action/disable/**");
        }
        assertThat(card.getByRole(BUTTON, new Locator.GetByRoleOptions().setName("Disable".equals(action) ? "Enable" : "Disable"))).isVisible();
        return this;
    }

    public ModuleManagerPage openConfiguration(String moduleName) {
        Locator card = module(moduleName).locator("xpath=../..");
        card.getByRole(com.microsoft.playwright.options.AriaRole.LINK, new Locator.GetByRoleOptions().setName("Configure")).click();
        return this;
    }

    public ModuleManagerPage openConfigurationByModuleId(String moduleId) {
        page.locator("a[href*='/action/configure/" + moduleId + "']").click();
        return this;
    }

    public ModuleManagerPage reopen() {
        page.getByTestId("tab-AdminDashboard").locator(":scope > a.link").click();
        page.waitForURL("**/admin-dev/index.php?controller=AdminDashboard*");
        menu.openModuleManager();
        Locator searchGroup = page.locator("#search-input-group");
        clearSearch(searchGroup);
        return verifyLoaded();
    }

    private void clearSearch(Locator searchGroup) {
        for (Locator chip : searchGroup.locator("a:visible").all()) {
            chip.click();
        }
    }
}
