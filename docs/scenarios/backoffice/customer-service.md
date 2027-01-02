### BO-CS-01 - Customer service threads

**Purpose**

Verify that a storefront "Contact us" message creates a Customer Service thread in the back office and that the back-office user can reply to it.

**Profiles restrictions**

- `iPad Pro 11 landscape Chromium` is disabled for this scenario - layout is malformed. The legacy Customer Service page keeps the thread table at a fixed width, so at 1194x834 the emulated browser shrinks the page to fit and pointer clicks on the thread "View" action are intercepted by surrounding layout elements; the scenario cannot be completed on that profile.

**Preconditions**

- Storefront and back office are available.
- The user is logged in to the back office.
- The test creates a message thread through the storefront "Contact us" form with a unique `QA_SCENARIO_` email address and message.

**Scenario**

1. On the storefront, submit the "Contact us" form with subject "Customer service" and a unique message; observe the success confirmation.
2. Navigate to Sell > Customer Service.
3. Inspect the message thread list, the "No new messages" indicator for Webmaster, and the new-message indicator for Customer service.
4. Open the created thread and reply to the customer.
5. Observe the reply is recorded in the thread.

**Expected result**

- The contact form confirms that the message was sent.
- The "Customer Service" page is displayed.
- Threads are grouped by type (technical problem, customer service).
- The created thread is listed with type "Customer service" and a new-message indicator.
- A reply can be sent to the customer from a thread and is recorded in the thread.

**Notes**

- State change: creates a customer thread and adds a reply.
- Cleanup: the created thread and its replies are not removed; unique `QA_SCENARIO_` data prevents interference with later runs.
- Parallel execution: the scenario adds new thread records and does not modify shared configuration; unique `QA_SCENARIO_` data isolates runs.

---

### BO-CS-02 - Customer service default reply message configuration

**Purpose**

Verify that the default customer service reply message can be changed and restored.

**Preconditions**

- Back office is available.
- The user is logged in.

**Scenario**

1. Navigate to Sell > Customer Service.
2. Record the current default reply message.
3. Configure the default reply message and save; observe the confirmation.
4. Restore the default reply message to its original value and save.
5. Observe the confirmation and verify that the original value is displayed.

**Expected result**

- The "Customer Service" page is displayed.
- The default reply message can be edited and saved.
- A confirmation is shown after saving.
- The default reply message is restored to its original value.

**Notes**

- State change: changes the shared default reply message.
- Cleanup: restore the default reply message to its original value.
- Parallel execution: the default reply message is shared configuration; run with exclusive access.

---

### BO-CS-03 - Customer service options and order messages list

**Purpose**

Verify that customer service options can be changed and restored, and inspect the predefined Order Messages list.

**Profiles restrictions**

- `iPad Pro 11 landscape Chromium` is disabled for this scenario - layout is malformed. The legacy Customer Service page keeps the thread table at a fixed width, so at 1194x834 the emulated browser shrinks the page to fit and pointer clicks on the "Customer service options" save button are intercepted by surrounding layout elements; the scenario cannot be completed on that profile.

**Preconditions**

- Back office is available.
- The user is logged in.

**Scenario**

1. Navigate to Sell > Customer Service.
2. Record the current customer service options (IMAP, etc.).
3. Adjust customer service options and save; observe the confirmation.
4. Restore the customer service options to their original values and save.
5. Observe the confirmation and verify that the original options are restored.
6. Open Sell > Customer Service > Order Messages and inspect the predefined order messages list.

**Expected result**

- The "Customer Service" page is displayed.
- Customer service options can be updated and saved and restored.
- The "Order Messages" sub-section manages predefined order messages and its list is displayed.

**Notes**

- State change: changes the shared customer service options.
- Cleanup: restore the customer service options to their original values.
- Parallel execution: customer service options are shared configuration; run with exclusive access.
- Order Messages list inspection is read-only.
