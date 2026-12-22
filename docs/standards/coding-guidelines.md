# Coding guidelines

## General

- Follow the existing project structure and conventions.
- Prefer simple, readable solutions.
- Make focused changes.
- Do not add abstractions without a clear benefit.
- Avoid duplicate code when a shared solution is appropriate.
- Do not introduce dependencies without user approval.
- Do not suppress Checkstyle or PMD rules without a clear reason.

## Page Object Model

- Keep browser interactions in Page Objects or reusable components.
- Keep test classes focused on business scenarios and assertions.
- Define stable page elements as `private final Locator` fields.
- Initialise locator fields in the Page Object constructor.
- Use local locators inside methods when the locator is dynamic or
  depends on method input.
- Follow existing `verifyLoaded()` and `checkStructure()` patterns
  when they provide useful page validation.
- Do not add empty or redundant verification methods.
- Keep page-specific locators in their owning Page Object.
- Put genuinely shared UI fragments in `components/`.

## Components

- Reuse existing components when appropriate.
- Do not create a new component without direct user approval.
- A component should represent a reusable UI fragment or behaviour.
- Do not create a component for a single trivial locator or action.
- Do not place reusable component logic inside a page-specific Page Object.

## Methods and abstractions

- Keep related operations together when this improves readability.
- Do not split a short method into several one-line methods without
  a clear benefit.
- Create helper methods when they remove meaningful duplication,
  hide complex behaviour, or clarify an important operation.
- Avoid deep chains of method calls that make the actual UI workflow
  difficult to follow.
- Do not create methods that only return a locator unless they provide
  a clear abstraction or are reused.

## Locators and interaction

- Prefer `getByTestId()` and `getByRole()` where appropriate.
- Keep locators close to the Page Object or component that owns them.
- Avoid brittle selectors when a stable semantic locator is available.
- Avoid `.first()`, `.last()`, and `.nth()` when they only hide
  a strict-mode problem.
- Prefer Playwright interaction replicating user actions.
- Do not use JavaScript execution to bypass the UI.
- Do not use direct navigation to bypass a user workflow.
- Do not use `Thread.sleep()` or `waitForTimeout()`.

## Localisation

- Avoid hard-coded UI text when the application supports multiple languages.
- Use the `Texts` helper and `src/test/resources/texts/*.properties`
  when text-based locators are necessary.
- Do not add duplicate translation values.

## Java and framework

- Java version: 25.
- Use the Gradle Wrapper.
- Use JUnit Jupiter and Playwright for Java.
- Use AssertJ for assertions.
- Preserve the existing Playwright JUnit integration.
- Preserve retry behaviour and Allure diagnostics.

## Quality

- Follow Checkstyle and PMD.
- Prefer clear names and small, cohesive classes.
- Avoid unnecessary comments that repeat the code.
- Add comments when they explain a non-obvious reason or constraint.
- Avoid unnecessary line breaks that reduce readability - refer to max line length defined in Checkstyle.
Using line breaks to represent page interactions is preferable, though. Here is the sample:
  ```java
  // Good
  configurationInformation = page.getByRole(HEADING, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "configurationInformation")).setLevel(3));
  // Bad
  configurationInformation = page.getByRole(HEADING, new Page.GetByRoleOptions()
      .setName(Texts.get(this.locale, "configurationInformation")).setLevel(3));
  
  // Good
  customers = customers
          .openNewCustomer()
          .submitEmptyExpectingBlocked()
          .fillRequiredFields(FIRST_NAME, LAST_NAME, INVALID_EMAIL, PASSWORD)
          .submitInvalidEmailExpectingBlocked()
          .setEmail(email)
          .selectSocialTitle("Mrs.")
          .save();
  // Bad
  customers = customers.openNewCustomer().submitEmptyExpectingBlocked()
          .fillRequiredFields(FIRST_NAME, LAST_NAME, INVALID_EMAIL, PASSWORD)
          .submitInvalidEmailExpectingBlocked().setEmail(email)
          .selectSocialTitle("Mrs.").save();
  
  ```