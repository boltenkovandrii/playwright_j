package com.prestashop.test.pages.backoffice.modules;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.prestashop.test.base.AllureArtifacts;
import com.prestashop.test.data.Texts;
import java.util.List;
import java.util.regex.Pattern;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static com.microsoft.playwright.options.AriaRole.BUTTON;
import static com.microsoft.playwright.options.AriaRole.HEADING;
import static com.microsoft.playwright.options.AriaRole.LINK;
import static java.util.regex.Pattern.compile;
import static org.junit.jupiter.api.Assertions.assertFalse;

public class ModuleUpdatesPage extends ModulesAbstractPage {

    private static final Pattern UPDATE_VERSIONS_PATTERN = compile("v\\d+(?:\\.\\d+)*[\\s\\S]+v\\d+(?:\\.\\d+)*");

    private final Locator heading;
    private final Locator updateSummary;
    private final Locator upgradeAllAction;
    private final Locator updateCards;

    public ModuleUpdatesPage(Page page, String locale) {
        super(page, locale);
        heading = page.getByRole(HEADING, new Page.GetByRoleOptions()
                .setName(Texts.get(this.locale, "moduleNotificationsHeading"))
                .setLevel(1));
        updateSummary = page.locator("#module-short-list-update .module-search-result-wording");
        upgradeAllAction = page.getByRole(LINK, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "upgradeAll")));
        updateCards = page.locator("#modules-list-container-update div.module-item:visible");
    }

    @Override
    public ModuleUpdatesPage verifyLoaded() {
        super.verifyLoaded();
        assertThat(page).hasURL(compile(".*/improve/modules/updates.*"));
        assertThat(heading).isVisible();
        return this;
    }

    public ModuleUpdatesPage checkStructure() {
        AllureArtifacts.screenshot(page, "Checking module updates structure");
        assertThat(heading).isVisible();
        checkHeaderActions();
        checkTabs(ModuleTab.UPDATES);
        assertThat(updateSummary).isVisible();
        assertThat(updateSummary).containsText(Texts.get(locale, "modulesToUpdate"));
        assertThat(upgradeAllAction).isVisible();
        List<Locator> cards = updateCards.all();
        assertFalse(cards.isEmpty(), "Module update list should display module cards");
        for (Locator card : cards) {
            verifyUpdateCard(card);
        }
        return this;
    }

    private void verifyUpdateCard(Locator card) {
        assertThat(card.getByRole(HEADING, new Locator.GetByRoleOptions().setLevel(3))).isVisible();
        Locator versions = card.locator(".small-text");
        assertThat(versions).isVisible();
        assertThat(versions).containsText(UPDATE_VERSIONS_PATTERN);
        assertThat(card.locator(".badge").filter(new Locator.FilterOptions().setHasText(Texts.get(locale, "upgradeAvailable")))).isVisible();
        assertThat(card.getByRole(BUTTON, new Locator.GetByRoleOptions().setName(Texts.get(locale, "upgrade")).setExact(true))).isVisible();
    }
}
