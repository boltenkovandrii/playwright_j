package com.prestashop.test.tests.backoffice;

import com.microsoft.playwright.Page;
import com.prestashop.test.base.BaseTest;
import com.prestashop.test.pages.backoffice.ModuleManagerPage;
import com.prestashop.test.pages.backoffice.ThemeLogoPage;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.parallel.Isolated;

import java.nio.file.Path;

import static com.prestashop.test.helpers.BackofficeSession.loginToBackoffice;

@Isolated("Mutates globally shared module and theme settings")
@Tag("regression")
@DisplayName("PrestaShop back office - Modules and design")
class ModulesDesignTest extends BaseTest {

    private static final String TOGGLE_MODULE = "Theme Customization";
    private static final Path INITIAL_LOGO = Path.of("src", "test", "resources", "logos", "initial-logo.png");
    private static final Path UPDATED_LOGO = Path.of("src", "test", "resources", "logos", "updated-logo.png");

    @Test
    @DisplayName("BO-MOD-01 - Module manager.")
    void moduleManager(Page page) {
        ModuleManagerPage modules = loginToBackoffice(page).openModuleManager();
        modules.checkStructure().search(TOGGLE_MODULE);
        modules.reopen().openConfigurationByModuleId("ps_brandlist");
        Assertions.assertTrue(page.url().contains("ps_brandlist"), "Configurable module should open its configuration page");
    }

    @Test
    @DisplayName("BO-DES-01 - Theme and logo management.")
    void themeAndLogo(Page page) {
        ThemeLogoPage theme = loginToBackoffice(page).openThemeLogo();
        theme.checkStructure();
        String originalLogoSource = theme.headerLogoSource();
        try {
            theme.uploadHeaderLogo(UPDATED_LOGO).saveLogo();
            Assertions.assertNotEquals(originalLogoSource, theme.headerLogoSource(), "Updated logo should be reflected after saving");
            theme.uploadHeaderLogo(INITIAL_LOGO).saveLogo();
            Assertions.assertNotEquals(theme.headerLogoSource(), originalLogoSource, "Restoration is saved as a new uploaded logo resource");
            theme.verifyLayoutConfiguration();
        } finally {
            theme.uploadHeaderLogo(INITIAL_LOGO).saveLogo();
        }
    }
}
