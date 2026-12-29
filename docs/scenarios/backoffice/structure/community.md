### BO-STRUCT-WOF-01 - `Community > Wall of Fame` page structure

**Purpose**

Verify that the `Community > Wall of Fame` page is reachable and exposes its main sections and controls.

**Profiles restrictions**

None. Viewport-specific action placement is listed in the Viewport differences section.

**Preconditions**

- Back office is available.
- The user is logged in with the demo back-office account used by BO-STRUCT-DASH-01.

**Scenario**

1. Verify that the Community section of the sidebar lists the **Wall of Fame** item. On narrow viewports, open the **menu** drawer first.
2. Open the **Wall of Fame** item.
3. Verify the Wall of Fame page structure:
   - Page heading "Wall of Fame" is displayed, with **Help**.
   - "MEET our community Heroes" banner is displayed with its introduction and the Total Contributions, Contributions by PrestaShop and Contributions by Community statistics.
   - "PrestaShop Project’s top contributors" section is displayed.
   - "🚀 Top companies" region is displayed with its description and table columns: Rank, Logo, Name, Contributions and Actions.
   - "🔥 Top contributors" region is displayed with its description, **View all** link and table columns: Rank, Avatar, Name, Contributions and Actions.
   - "👋 Say hello to our new contributors" section is displayed with the "Gallery" contributor cards (avatar, name, username and contributions count) and the previous and next slide controls with the item counter.
   - "✨ How to contribute?" section is displayed with the **Contribute** and **Join Slack** controls.
   - No add or **Save** action is displayed.

**Expected result**

- The Community section of the sidebar lists Wall of Fame.
- The Wall of Fame page displays its heading, Help, community banner statistics, top companies table, top contributors table, new contributors gallery and How to contribute section.
- Every table displays its rows with the view profile control, or its empty state when no rows are returned.
- Navigation to the page completes without an error.

**Viewport differences**

| Element | Desktop (1280px) | Tablet (768px) | Mobile (375px) |
|---|---|---|---|
| **Help** | Displayed in the header | Displayed in the header | Inside the floating **add** menu |

**Notes**

- Structure check only: the scenario does not assert contributor names, company names, contribution counts or percentages. Contributor data is loaded from external PrestaShop contributor services and changes independently of the shop.
- Risk: when the external contributor services are unavailable or return no data, tables may remain on placeholder values or show empty content. The empty-state clause in the Expected result is unverified and may be unreliable in network-restricted CI runs.
- The external links (**Help**, **View all**, view profile, **Contribute** and **Join Slack**) are displayed but not opened.
- The gallery previous and next slide controls are displayed but not used.
- No form is submitted and no data is created or modified.
- State change: none.
- Cleanup: none required.
- Parallel execution: read-only; can run in parallel with other non-mutating scenarios.
