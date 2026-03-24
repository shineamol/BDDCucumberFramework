# BDD Cucumber Framework (Selenium + Java + Maven)

This project is a Behavior-Driven Development (BDD) UI automation framework for OrangeHRM, built with:
- Java 11
- Maven
- Cucumber
- Selenium WebDriver
- JUnit
- Allure reporting
- Log4j2 logging

The framework follows a Page Object Model (POM) style with Cucumber feature files and step definitions.

## Project Structure

```text
BDDCucumberFramework/
|-- pom.xml
|-- src/
|   `-- test/
|       |-- java/
|       |   |-- PageObject/
|       |   |   |-- DemoLoginPage.java
|       |   |   `-- DashboardPage.java
|       |   |-- StepDefinition/
|       |   |   |-- Hooks.java
|       |   |   `-- DemoLoginPageStepDef.java
|       |   |-- testRunner/
|       |   |   `-- RunnerTest.java
|       |   `-- util/
|       |       |-- PropertiesClass.java
|       |       `-- ReusableHelper.java
|       `-- resources/
|           |-- config.properties
|           |-- log4j2.xml
|           `-- features/
|               |-- DemoLoginPage.feature
|               `-- DemoLPage.feature
|-- cucumber-reports/
|   `-- cucumber-reports.html
|-- allure-results/
|-- logs/
`-- target/
```

## Prerequisites

Install the following before running tests:
- Java JDK 11
- Maven 3.8+
- Google Chrome / Microsoft Edge / Firefox (based on `config.properties`)
- Corresponding browser driver available on PATH (chromedriver, msedgedriver, geckodriver)

Check versions:

```bash
java -version
mvn -version
```

## Setup and Installation

1. Clone the repository.
2. Open terminal in project root (`BDDCucumberFramework`).
3. Install dependencies:

```bash
mvn clean install -DskipTests
```

This downloads all required libraries from `pom.xml`.

## Configure Test Execution

Update test runtime settings in:
- `src/test/resources/config.properties`

Current keys:
- `browser=chrome`
- `url=https://opensource-demo.orangehrmlive.com/web/index.php/auth/login`

Valid `browser` values based on `Hooks.java`:
- `chrome`
- `edge`
- `firefox`

## Run Tests from Command Line

Run all Cucumber tests:

```bash
mvn clean test
```

Run only the runner class:

```bash
mvn -Dtest=testRunner.RunnerTest test
```

Run a specific feature file:

```bash
mvn test -Dcucumber.features=src/test/resources/features/DemoLoginPage.feature
```

Run scenarios by tag (after adding tags in `.feature` files):

```bash
mvn test -Dcucumber.filter.tags="@smoke"
```

## Reports and Logs

### Cucumber HTML report
- Generated at: `cucumber-reports/cucumber-reports.html`

### Allure report
Allure result files are generated in `allure-results/`.

If Allure CLI is installed:

```bash
allure serve allure-results
```

or

```bash
allure generate allure-results --clean -o allure-report
allure open allure-report
```

### Logs
- Log file path: `logs/Orange.log`
- Logging config: `src/test/resources/log4j2.xml`

## How to Add a New Test Scenario

1. Add scenario in a feature file under `src/test/resources/features/`.
2. Add matching step definitions in a class under `src/test/java/StepDefinition/`.
3. Reuse or extend page methods in `src/test/java/PageObject/`.
4. Run tests with `mvn test`.

Example scenario format:

```gherkin
Scenario: Verify something
  Given ...
  When ...
  Then ...
```

## How to Add a New Page Object

1. Create a new class in `src/test/java/PageObject/`, for example `AdminPage.java`.
2. Define locators (`By`) and page actions/assertions as methods.
3. If driver access is needed, follow current project pattern by extending `Hooks` (or refactor later to constructor-based driver injection).
4. Call these page methods from step definitions.

Recommended pattern:
- Keep locators private.
- Keep methods business-readable (for example: `createUser`, `searchEmployee`).
- Keep assertions in page methods or step definitions consistently.

## How to Add a New Step Definition File

1. Create class in `src/test/java/StepDefinition/`.
2. Add Cucumber annotations (`@Given`, `@When`, `@Then`) with step text matching feature lines exactly.
3. Ensure package is included by runner glue:
   - Current glue in `RunnerTest.java`: `glue={"StepDefinition"}`

## Add or Update Dependencies/Libraries

Dependencies are managed in `pom.xml`.

To add a new library:
1. Add a `<dependency>` block under `<dependencies>`.
2. Run:

```bash
mvn clean test
```

To check dependency tree:

```bash
mvn dependency:tree
```

## Contributing Guidelines

Before raising a PR or sharing changes:

1. Keep feature files readable and business-friendly.
2. Keep step definitions thin (delegate UI actions to Page Objects).
3. Reuse common utilities from `util/`.
4. Add logging for important actions.
5. Capture screenshots on failure or key validation points when useful.
6. Run tests locally:

```bash
mvn clean test
```

7. Verify generated reports and log output.

## Common Troubleshooting

- Browser does not launch:
  - Verify browser driver is installed and on PATH.
  - Confirm `browser` value in `config.properties`.

- `NoSuchElementException`:
  - Locator may have changed.
  - Add explicit waits (framework currently uses implicit wait of 10 seconds).

- Allure command not found:
  - Install Allure CLI and retry `allure serve allure-results`.

- Test failures not stopping build:
  - `testFailureIgnore` is currently `true` in Surefire plugin configuration.
  - Set it to `false` in `pom.xml` if you want build to fail on test failure.

## Notes

- The framework currently keeps test code under `src/test` only.
- Runner scans all features from classpath `features` and executes steps from `StepDefinition`.
- Screenshots are stored in `Screenshots/` when captured by `ReusableHelper`.
