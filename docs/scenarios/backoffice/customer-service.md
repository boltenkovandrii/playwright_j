### BO-CS-01 - Customer service threads and configuration

**Purpose**

Verify that the Customer Service page lists message threads and allows replying and configuring service options.

**Profiles restrictions**

- `iPad Pro 11 landscape Chromium` is disabled for this scenario - layout is malformed. The legacy Customer Service page keeps the thread table at a fixed width, so at 1194x834 the emulated browser shrinks the page to fit and places the thread "View" action and the "Customer service options" save button outside the area where Playwright can dispatch pointer clicks; the scenario cannot be completed on that profile.

**Preconditions**

- Back office is available.
- The user is logged in.
- The test creates a message thread through the storefront "Contact us" form with a unique `QA_SCENARIO_` email address and message.

**Scenario**

1. On the storefront, submit the "Contact us" form with subject "Customer service" and a unique message; observe the success confirmation.
2. Navigate to Sell > Customer Service.
3. Inspect the message thread list, the "No new messages" indicator for Webmaster, and the new-message indicator for Customer service.
4. Open the created thread and reply to the customer.
5. Observe the reply is recorded in the thread.
6. Record the current default reply message.
7. Configure the default reply message and save; observe the confirmation.
8. Restore the default reply message to its original value and save.
9. Record the current customer service options (IMAP, etc.).
10. Adjust customer service options and save; observe the confirmation.
11. Restore the customer service options to their original values and save.
12. Open Sell > Customer Service > Order Messages and inspect the predefined order messages list.

**Expected result**

- The contact form confirms that the message was sent.
- The "Customer Service" page is displayed.
- Threads are grouped by type (technical problem, customer service).
- The created thread is listed with type "Customer service" and a new-message indicator.
- A reply can be sent to the customer from a thread.
- The default message can be edited and saved and restored.
- Customer service options can be updated and saved and restored.
- The "Order Messages" sub-section manages predefined order messages.

**Notes**

- State change: creates a customer thread, sends a reply, changes the default message and customer service options.
- Cleanup: restore the default reply message and customer service options to their original values. The created thread and its replies are not removed; unique `QA_SCENARIO_` data prevents interference with later runs.
- Parallel execution: changing shared service options concurrently can conflict; the test runs isolated and restores the options carefully.