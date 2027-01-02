package com.prestashop.test.tests.backoffice.structure;

import com.microsoft.playwright.Page;
import com.prestashop.test.base.BaseTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static com.prestashop.test.helpers.BackofficeSession.loginToBackoffice;

@Tag("regression")
@DisplayName("PrestaShop back office - Improve structure")
class ImproveStructureTest extends BaseTest {

    @Test
    @DisplayName("BO-STRUCT-MOD-01 - Improve > Modules menu pages structure.")
    void modulesMenuPagesStructure(Page page) {
        loginToBackoffice(page)
                .expandModulesMenu()
                .checkModulesSubmenu()
                .openModuleManager()
                .checkStructure()
                .openAlerts()
                .checkStructure()
                .openUpdates()
                .checkStructure();
    }
}
