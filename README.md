# Web UI Test Automation

Automated functional tests for the product registration flow of the Lojinha Web application.

This project was built as a hands-on QA automation portfolio project using Java, Selenium WebDriver, JUnit 5, Maven, and the Page Object Model (POM).

## Test coverage

The current automated scenarios validate product registration and the allowed price boundaries:

- **Zero value (R$ 0.00):** verifies that a product cannot be registered with a price of zero.
- **Value above the maximum (R$ 7,001.00):** verifies that a product cannot be registered with a price greater than R$ 7,000.00.
- **Minimum allowed value (R$ 0.01):** verifies that a product can be registered with the minimum accepted price.
- **Maximum allowed value (R$ 7,000.00):** verifies that a product can be registered with the maximum accepted price.

The negative scenarios assert the validation message displayed by the application. The positive scenarios assert the success message after product registration.

## Tech stack

- Java 17
- Selenium WebDriver 4
- JUnit 5
- Maven
- Mozilla Firefox
- GitHub Actions

## Project structure

```text
src
└── test
    └── java
        ├── modulos
        │   └── produtos
        │       └── ProdutosTest.java
        └── paginas
            ├── LoginPage.java
            ├── ListaDeProdutosPage.java
            ├── FormularioDeAdicaoDeProdutoPage.java
            └── FormularioDeEdicaoDeProdutosPage.java
```

The test class contains the test scenarios and assertions. Page classes encapsulate browser interactions and page-specific behavior, keeping the test flow readable and maintainable.

## Prerequisites

Before running the tests, make sure you have:

- Java 17 or later
- Maven
- Mozilla Firefox

## Run the tests

Clone the repository:

```bash
git clone https://github.com/ranielschneider/web-ui-test-automation.git
cd web-ui-test-automation
```

Run the automated tests:

```bash
mvn test
```

Selenium WebDriver is used to control Firefox during test execution.

## Continuous integration

GitHub Actions runs the Maven test suite automatically on pushes and pull requests targeting the `main` branch. Firefox runs in headless mode in the CI environment.

The workflow uploads the Maven Surefire test reports as an artifact, including when a test run fails. Reports are retained for 14 days and can be downloaded from the workflow run page.

## Project scope

This repository demonstrates UI test automation, positive and negative test scenarios, boundary value analysis, explicit waits, JUnit assertions, and the Page Object Model design pattern.

The project is a personal learning and portfolio project. Its test coverage may be expanded with additional product registration and validation scenarios.

---

**Author:** Raniel Schneider
