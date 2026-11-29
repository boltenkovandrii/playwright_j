### BO-CS-01 - Customer service threads and configuration

**Purpose**

Verify that the Customer Service page lists message threads and allows replying and configuring service options.

**Preconditions**

- Back office is available.
- The user is logged in.
- A message thread exists (or a test order with a customer message) for replying.

**Scenario**

1. Navigate to Sell > Customer Service.
2. Inspect the message thread list and the "No new messages" indicators.
3. Open a thread and reply to the customer.
4. Observe the reply is recorded.
5. Record the current default reply message.
6. Configure the default reply message and save; observe the confirmation.
7. Restore the default reply message to its original value and save.
8. Record the current customer service options (IMAP, etc.).
9. Adjust customer service options and save; observe the confirmation.
10. Restore the customer service options to their original values and save.

**Expected result**

- The "Customer Service" page is displayed.
- Threads are grouped by type (technical problem, customer service).
- A reply can be sent to the customer from a thread.
- The default message can be edited and saved and restored.
- Customer service options can be updated and saved and restored.
- The "Order Messages" sub-section manages predefined order messages.

**Notes**

- State change: sends a reply, changes the default message and customer service options.
- Cleanup: restore the default reply message and customer service options to their original values. Replies accumulate on the thread; whether they can be removed is not verified.
- Parallel execution: changing shared service options concurrently can conflict; run with exclusive access or restore carefully.