package com.prestashop.test.tests.backoffice;

import com.microsoft.playwright.Page;
import com.prestashop.test.base.AllureArtifacts;
import com.prestashop.test.base.BaseTest;
import com.prestashop.test.data.BackofficeModule;
import com.prestashop.test.data.Texts;
import com.prestashop.test.pages.backoffice.ModuleManagerPage;
import com.prestashop.test.pages.backoffice.ThemeLogoPage;
import com.prestashop.test.pages.storefront.HomePage;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.parallel.Isolated;

import java.nio.file.Path;

import static com.microsoft.playwright.options.AriaRole.LINK;
import static com.prestashop.test.helpers.BackofficeSession.loginToBackoffice;

// Catch Throwable and rethrow in finally to preserve the original failure after cleanup.
@SuppressWarnings({
        "PMD.AvoidCatchingGenericException",
        "PMD.DoNotThrowExceptionInFinally"
})
@Isolated("Mutates globally shared module and theme settings")
@Tag("regression")
@DisplayName("PrestaShop back office - Modules and design")
class ModulesDesignTest extends BaseTest {

    private static final BackofficeModule TOGGLE_MODULE = BackofficeModule.THEME_CUSTOMIZATION;
    private static final BackofficeModule CONFIGURABLE_MODULE = BackofficeModule.BRAND_LIST;
    private static final Path INITIAL_LOGO = Path.of("src", "test", "resources", "logos", "initial-logo.png");
    private static final Path UPDATED_LOGO = Path.of("src", "test", "resources", "logos", "updated-logo.png");

    @Test
    @DisplayName("BO-MOD-01 - Module manager.")
    void moduleManager(Page page) {
        ModuleManagerPage modules = loginToBackoffice(page).openModuleManager();
        modules.checkStructure().search(TOGGLE_MODULE);
        boolean originalState = modules.isEnabled(TOGGLE_MODULE);
        Throwable exception = null;
        try {
            modules.toggle(TOGGLE_MODULE);
            // Refresh clears the confirmation modal left mounted by the AUT - workaround.
            modules.search(TOGGLE_MODULE);
            Assertions.assertNotEquals(originalState, modules.isEnabled(TOGGLE_MODULE), "Module state should change after toggling");
        } catch (Throwable t) {
            exception = t;
        } finally {
            if (exception != null) {
                AllureArtifacts.attachStackTrace("Original test failure", exception);
            }
            // enabling and then immediately disabling the module without re-opening the screen does not trigger opening the modal window for disable action,
            // so we need to re-open the module manager to restore the original state.
            modules = modules.openModuleManager();

            modules.search(TOGGLE_MODULE);
            if (modules.isEnabled(TOGGLE_MODULE) != originalState) {
                modules.toggle(TOGGLE_MODULE);
                modules.search(TOGGLE_MODULE);
            }
            Assertions.assertEquals(originalState, modules.isEnabled(TOGGLE_MODULE), "Module state should be restored");
            if (exception != null) {
                throw new RuntimeException("Test failed with exception", exception);
            }
        }

        modules.search(CONFIGURABLE_MODULE).openConfiguration(CONFIGURABLE_MODULE);
        Assertions.assertTrue(page.url().contains(CONFIGURABLE_MODULE.technicalName()), "Configurable module should open its configuration page");
    }

    @Test
    @DisplayName("BO-DES-01 - Theme and logo management.")
    void themeAndLogo(Page page) {
        ThemeLogoPage theme = loginToBackoffice(page).openThemeLogo();
        theme.checkStructure();
        // Logo update is verified by comparing the image src returned by the AUT.
        String originalLogoSource = theme.headerLogoSource();
        Throwable exception = null;
        try {
            theme.uploadHeaderLogo(UPDATED_LOGO).saveLogo();
            String updatedLogoSource = theme.headerLogoSource();
            Assertions.assertNotEquals(originalLogoSource, updatedLogoSource, "Updated logo should be reflected after saving");
            try (Page storefront = page.waitForPopup(() -> page.getByRole(LINK, new Page.GetByRoleOptions().setName(Texts.get("en", "viewMyStore"))).click())) {
                new HomePage(storefront, "en").verifyLoaded().verifyHeaderLogoLoaded(updatedLogoSource);
            }
            theme.uploadHeaderLogo(INITIAL_LOGO).saveLogo();
            Assertions.assertNotEquals(updatedLogoSource, theme.headerLogoSource(), "Restoration should upload a new logo resource");
            theme.verifyLayoutConfiguration();
        } catch (Throwable t) {
            exception = t;
        } finally {
            if (exception != null) {
                AllureArtifacts.attachStackTrace("Original test failure", exception);
            }
            theme.uploadHeaderLogo(INITIAL_LOGO).saveLogo();
            if (exception != null) {
                throw new RuntimeException("Test failed with exception", exception);
            }
        }
    }
}
