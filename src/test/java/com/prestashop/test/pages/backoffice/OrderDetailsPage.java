package com.prestashop.test.pages.backoffice;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Response;
import com.microsoft.playwright.options.SelectOption;
import com.prestashop.test.base.AllureArtifacts;
import com.prestashop.test.data.Texts;

import java.util.regex.Pattern;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static com.microsoft.playwright.options.AriaRole.BUTTON;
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
    private final Locator statusHistoryRows;
    private final Locator historyUpdateButton;
    private final Locator messagesHeading;
    private final Locator messageInput;
    private final Locator displayToCustomerControl;
    private final Locator sendMessageButton;
    private final Locator allMessagesList;
    private final Locator orderNoteAddButton;
    private final Locator orderNoteInput;
    private final Locator orderNoteSaveButton;
    private final Locator printButton;

    public OrderDetailsPage(Page page, String locale) {
        super(page, locale);
        statusWrapper = page.locator("#update_order_status_action_input_wrapper");
        statusHistoryPanel = page.getByRole(TABPANEL).filter(new Locator.FilterOptions().setHasText(Texts.get(this.locale, "orderNote")));
        statusSelect = statusHistoryPanel.locator("select");
        statusHistoryRows = statusHistoryPanel.getByRole(TABLE).getByRole(ROW);
        historyUpdateButton = statusHistoryPanel
                .getByRole(BUTTON, new Locator.GetByRoleOptions().setName(Texts.get(this.locale, "updateStatus")).setExact(true));
        messagesHeading = page.getByRole(HEADING).filter(new Locator.FilterOptions().setHasText(Texts.get(this.locale, "messages")));
        messageInput = page.getByRole(TEXTBOX, new Page.GetByRoleOptions().setName("* Message"));
        displayToCustomerControl = page.locator(".form-group.row.type-checkbox");
        sendMessageButton = page.getByRole(BUTTON, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "sendMessage")));
        allMessagesList = page.getByTestId("all-messages-list");
        orderNoteAddButton = page.locator("a.js-order-notes-toggle-btn");
        orderNoteInput = page.getByRole(TEXTBOX, new Page.GetByRoleOptions().setName(Texts.get(locale, "orderNoteInput")));
        orderNoteSaveButton = orderNoteInput
                .locator("..").getByRole(BUTTON, new Locator.GetByRoleOptions().setName(Texts.get(locale, "save")).setExact(true));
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
        assertThat(page.getByTestId("orderProductsPanel").getByRole(STRONG)
                .filter(new Locator.FilterOptions().setHasText(Texts.get(locale, "total")))).isVisible();
        assertThat(statusSelect).hasCount(1);
        assertThat(printButton).isVisible();
        return this;
    }

    public String currentStatus() {
        return statusSelect.locator("option:checked").innerText().trim();
    }

    public OrderDetailsPage updateStatus(String status) {
        AllureArtifacts.screenshot(page, "Updating order status to: " + status);
        statusSelect.selectOption(new SelectOption().setLabel(status));
        page.waitForResponse(this::isOrderViewDocument, historyUpdateButton::click);
        page.waitForLoadState();
        return verifyLoaded();
    }

    private boolean isOrderViewDocument(Response response) {
        return "document".equals(response.request().resourceType()) && response.url().matches(".*/sell/orders/\\d+/view.*");
    }

    public int statusHistoryEntryCount() {
        return statusHistoryRows.count();
    }

    public int messageCount() {
        String headingText = messagesHeading.innerText();
        return Integer.parseInt(headingText.replaceAll(".*\\((\\d+)\\).*", "$1"));
    }

    public OrderDetailsPage sendMessage(String message) {
        AllureArtifacts.screenshot(page, "Sending order message");
        messageInput.fill(message);
        // Always select the "Display to customer" checkbox
        displayToCustomerControl.click();
        sendMessageButton.click();
        return this;
    }

    public OrderDetailsPage verifyMessageSent(String message, int expectedCount) {
        assertThat(messagesHeading).containsText("(" + expectedCount + ")");
        assertThat(allMessagesList).containsText(message);
        return this;
    }

    public OrderDetailsPage addInternalNote(String note) {
        AllureArtifacts.screenshot(page, "Adding internal order note");
        if (!orderNoteInput.isVisible()) {
            orderNoteAddButton.click();
        }
        orderNoteInput.fill(note);
        orderNoteSaveButton.click();
        return this;
    }

    public OrderDetailsPage verifyInternalNote(String note) {
        assertThat(page.getByText(note, new Page.GetByTextOptions().setExact(true))).isVisible();
        return this;
    }

    public OrderDetailsPage verifyPrintButton() {
        assertThat(printButton).isVisible();
        assertThat(printButton).isEnabled();
        return this;
    }

}
