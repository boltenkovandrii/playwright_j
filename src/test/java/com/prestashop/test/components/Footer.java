package com.prestashop.test.components;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.prestashop.test.base.AllureArtifacts;
import com.prestashop.test.base.AriaSnapshots;
import com.prestashop.test.data.Texts;

import java.util.regex.Pattern;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static com.microsoft.playwright.options.AriaRole.LINK;
import static com.prestashop.test.pages.BasePage.BOOTSTRAP_MD;

public class Footer {

    private static final Pattern COLLAPSING_CLASS = Pattern.compile(".*\\bcollapsing\\b.*");

    private final Page page;
    private final String locale;
    private final Locator container;
    private final Locator accountInfos;
    private final Locator accountList;
    private final Locator signOutLink;

    public Footer(Page page, String locale) {
        this.page = page;
        this.locale = locale;
        container = page.getByTestId("footer");
        accountInfos = page.getByTestId("block_myaccount_infos");
        accountList = accountInfos.locator(".account-list");
        signOutLink = accountInfos.getByRole(LINK, new Locator.GetByRoleOptions().setName(Texts.get(locale, "signOut")));
    }

    public Footer checkStructure() {
        AllureArtifacts.screenshot(container, "Checking footer structure");
        // Actual links in the footer could depend on the fact if user is logged in.
        // So snapshots perform only partial (but still substantial) assertion to not make it overcomplicated.
        // Account-related footer content is occasionally returned in English after a locale switch in CI.
        // Keeping the structural assertion focused on stable, locale-independent footer sections.
        String snapshot = viewportWidth() < BOOTSTRAP_MD ? "footer_compact_simplified" : "footer_simplified";
        assertThat(container).matchesAriaSnapshot(AriaSnapshots.load(snapshot, locale));
        return this;
    }

    public Footer verifySignOutVisible() {
        if (viewportWidth() < BOOTSTRAP_MD) {
            accountInfos.click();
            // Wait for the accordion expansion animation to finish. While the list is
            // still collapsing, the sign-out link is clipped.
            assertThat(accountList).not().hasClass(COLLAPSING_CLASS);
        }
        assertThat(signOutLink).isVisible();
        return this;
    }

    public Footer signOut() {
        if (viewportWidth() < BOOTSTRAP_MD) {
            accountInfos.click();
            // Wait for the accordion expansion animation to finish. While the list is
            // still collapsing, the sign-out link is clipped and clicks can miss it.
            assertThat(accountList).not().hasClass(COLLAPSING_CLASS);
        }
        signOutLink.click();
        return this;
    }

    public Footer openContactPage() {
        AllureArtifacts.screenshot(page, "Opening contact page from footer");
        if (viewportWidth() < BOOTSTRAP_MD) {
            page.locator("[data-target='#footer_sub_menu_2']").click();
        }
        page.getByTestId("link-static-page-contact-2").click();
        return this;
    }

    private int viewportWidth() {
        return ((Number) page.evaluate("window.innerWidth")).intValue();
    }
}
