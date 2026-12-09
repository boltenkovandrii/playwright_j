package com.prestashop.test.pages.backoffice;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.SelectOption;
import com.prestashop.test.base.AllureArtifacts;
import com.prestashop.test.data.Texts;
import org.assertj.core.api.Assertions;

import java.util.List;
import java.util.regex.Pattern;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static com.microsoft.playwright.options.AriaRole.BUTTON;
import static com.microsoft.playwright.options.AriaRole.CHECKBOX;
import static com.microsoft.playwright.options.AriaRole.HEADING;
import static com.microsoft.playwright.options.AriaRole.ROW;
import static com.microsoft.playwright.options.AriaRole.STRONG;
import static com.microsoft.playwright.options.AriaRole.TAB;
import static com.microsoft.playwright.options.AriaRole.TABPANEL;
import static com.microsoft.playwright.options.AriaRole.TABLE;
import static com.microsoft.playwright.options.AriaRole.TEXTBOX;

public class OrderDetailsPage extends BaseBackofficePage {

    private static final Pattern ORDER_URL = Pattern.compile(".*/sell/orders/\\d+/view.*");
    private final Locator statusWrapper;
    private final Locator statusSelect;
    private final Locator statusHistoryPanel;
    private final Locator messagesHeading;
    private final Locator printButton;

    public OrderDetailsPage(Page page, String locale) {
        super(page, locale);
        statusWrapper = page.locator("#update_order_status_action_input_wrapper");
        statusHistoryPanel = page.getByRole(TABPANEL).filter(new Locator.FilterOptions().setHasText(Texts.get(this.locale, "orderNote")));
        statusSelect = statusHistoryPanel.locator("select");
        messagesHeading = page.getByRole(HEADING).filter(new Locator.FilterOptions().setHasText(Texts.get(this.locale, "messages")));
        printButton = page.getByRole(BUTTON, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "printOrder")).setExact(true));
    }

    @Override
    public OrderDetailsPage verifyLoaded() {
        super.verifyLoaded();
        assertThat(page).hasURL(ORDER_URL);
        assertThat(statusWrapper).isVisible();
        return this;
    }

    public OrderDetailsPage checkStructure() {
        AllureArtifacts.screenshot(page, "Checking order details structure");
        assertThat(page.getByRole(HEADING, new Page.GetByRoleOptions().setName(Texts.get(locale, "customer")).setLevel(3))).isVisible();
        assertThat(messagesHeading).isVisible();
        assertThat(page.getByRole(HEADING).filter(new Locator.FilterOptions().setHasText(Texts.get(locale, "products")))).isVisible();
        assertThat(page.getByRole(HEADING).filter(new Locator.FilterOptions().setHasText(Texts.get(locale, "payment")))).isVisible();
        assertThat(page.getByRole(TAB, new Page.GetByRoleOptions().setName(Pattern.compile(".*" + Texts.get(locale, "carriers") + ".*")))).isVisible();
        assertThat(page.getByTestId("orderProductsPanel").getByRole(STRONG).filter(new Locator.FilterOptions().setHasText(Texts.get(locale, "total")))).isVisible();
        assertThat(statusSelect).hasCount(1);
        assertThat(printButton).isVisible();
        return this;
    }

    public String currentStatus() {
        return statusSelect.locator("option:checked").innerText().trim();
    }

    public List<String> availableStatuses() {
        return statusSelect.locator("option").allTextContents().stream()
                .map(String::trim)
                .filter(status -> !status.isEmpty())
                .toList();
    }

    public OrderDetailsPage updateStatus(String status) {
        AllureArtifacts.screenshot(page, "Updating order status to: " + status);
        statusSelect.selectOption(new SelectOption().setLabel(status));
        historyUpdateButton().click();
        Assertions.assertThat(currentStatus()).isEqualTo(status);
        return this;
    }

    public int statusHistoryEntryCount() {
        return statusHistoryPanel.getByRole(TABLE).getByRole(ROW).count();
    }

    public OrderDetailsPage verifyStatusHistoryContains(String status) {
        Locator matchingRows = statusHistoryPanel.getByRole(TABLE).getByRole(ROW).filter(new Locator.FilterOptions().setHasText(status));
        Assertions.assertThat(matchingRows.count()).isGreaterThan(0);
        return this;
    }

    public int messageCount() {
        String headingText = messagesHeading.innerText();
        return Integer.parseInt(headingText.replaceAll(".*\\((\\d+)\\).*", "$1"));
    }

    public OrderDetailsPage sendMessage(String message, boolean displayToCustomer) {
        AllureArtifacts.screenshot(page, "Sending order message");
        page.getByRole(TEXTBOX, new Page.GetByRoleOptions().setName("* Message")).fill(message);
        Locator displayControl = page.locator(".form-group.row.type-checkbox").filter(new Locator.FilterOptions().setHasText(Texts.get(locale, "displayToCustomer")));
        Locator checkbox = displayControl.getByRole(CHECKBOX);
        if (checkbox.count() > 0) {
            if (displayToCustomer) {
                checkbox.check();
            } else {
                checkbox.uncheck();
            }
        } else {
            displayControl.click();
        }
        int previousCount = messageCount();
        page.getByRole(BUTTON, new Page.GetByRoleOptions().setName(Texts.get(locale, "sendMessage"))).click();
        assertThat(messagesHeading).containsText("(" + (previousCount + 1) + ")");
        assertThat(page.getByTestId("all-messages-list")).containsText(message);
        return this;
    }

    public OrderDetailsPage addInternalNote(String note) {
        AllureArtifacts.screenshot(page, "Adding internal order note");
        Locator noteInput = page.getByRole(TEXTBOX, new Page.GetByRoleOptions().setName(Texts.get(locale, "orderNoteInput")));
        if (!noteInput.isVisible()) {
            Locator addControl = statusHistoryPanel.locator("a, button").filter(new Locator.FilterOptions().setHasText(Texts.get(locale, "add")));
            if (addControl.count() > 0) {
                addControl.click();
            } else {
                statusHistoryPanel.getByText(Texts.get(locale, "add"), new Locator.GetByTextOptions().setExact(true)).click();
            }
        }
        noteInput.fill(note);
        noteInput.locator("..").getByRole(BUTTON, new Locator.GetByRoleOptions().setName(Texts.get(locale, "save")).setExact(true)).click();
        assertThat(page.getByText(note, new Page.GetByTextOptions().setExact(true))).isVisible();
        return this;
    }

    public OrderDetailsPage verifyPrintButton() {
        assertThat(printButton).isVisible();
        assertThat(printButton).isEnabled();
        return this;
    }

    private Locator historyUpdateButton() {
        return statusHistoryPanel.getByRole(BUTTON, new Locator.GetByRoleOptions().setName(Texts.get(locale, "updateStatus")).setExact(true));
    }
}
