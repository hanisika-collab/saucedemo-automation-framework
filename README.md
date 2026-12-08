# SauceDemo Automation Framework

A web UI test automation framework built using **Java, Selenium WebDriver, TestNG, and Maven**, with cloud browser execution through **BrowserStack** and CI integration using **GitHub Actions**.

## Project Overview

This project automates essential user workflows on the [SauceDemo](https://www.saucedemo.com/) web application.

The framework follows the **Page Object Model (POM)** design pattern to improve code reusability, maintainability, and test organization.

It supports local browser execution and remote cross-browser testing through BrowserStack.

## Tech Stack

| Technology | Purpose |
|---|---|
| Java 21 | Programming language |
| Selenium WebDriver 4.27.0 | Browser automation |
| TestNG 7.10.2 | Test execution and assertions |
| Maven | Build and dependency management |
| Eclipse IDE | Development environment |
| BrowserStack | Cloud-based browser testing |
| Git & GitHub | Version control |
| GitHub Actions | Continuous Integration |

## Framework Architecture

The project follows a modular structure using the Page Object Model.

```text
saucedemo-automation-framework/
│
├── .github/
│   └── workflows/
│       └── maven.yml
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/hanisika/
│   │   │       ├── factory/
│   │   │       │   ├── BrowserStackDriver.java
│   │   │       │   ├── DriverFactory.java
│   │   │       │   └── ConfigReader.java
│   │   │       │
│   │   │       └── pages/
│   │   │           ├── BasePage.java
│   │   │           ├── LoginPage.java
│   │   │           └── ProductsPage.java
│   │   │
│   │   └── resources/
│   │       └── config.properties
│   │
│   └── test/
│       ├── java/
│       │   └── com/hanisika/
│       │       ├── listeners/
│       │       │   └── TestListener.java
│       │       └── tests/
│       │           ├── LoginTest.java
│       │           ├── ProductsTest.java
│       │           └── LoginDataProvider.java
│       │
│       └── resources/
│
├── screenshots/
├── test-evidence/
├── browserstack.xml
├── testng.xml
├── pom.xml
└── README.md
```

*Note: The structure above represents the intended project organization. Adjust folder names if your actual repository differs.*

## Key Features

- **Page Object Model:** Separates page elements and actions from test logic.
- **Reusable Base Page:** Provides common explicit wait methods.
- **Data-Driven Testing:** Uses TestNG DataProvider to test multiple login scenarios.
- **Cross-Browser Support:** Supports local Chrome and Firefox through DriverFactory.
- **BrowserStack Integration:** Executes tests on remote cloud browsers.
- **Screenshot Capture:** Captures screenshots when test cases fail.
- **TestNG Listeners:** Tracks test execution results and updates BrowserStack session status.
- **Maven Integration:** Manages dependencies and test execution.
- **GitHub Actions CI:** Provides manually triggered automated test execution.

## Test Scenarios

### Login Module

| Test Scenario | Expected Result |
|---|---|
| Login with valid credentials | User successfully navigates to the Products page |
| Login with invalid credentials | Error message is displayed |
| Login with locked-out user | Login is rejected with an error message |

### Products Module

| Test Scenario | Expected Result |
|---|---|
| Verify Products page | Products page is displayed |
| Add product to cart | Product is added successfully |
| Verify shopping cart badge | Cart displays the correct item count |
| Logout | User returns to the login page |

## Installation and Setup

### Prerequisites

- Java Development Kit 21
- Eclipse IDE or another Java IDE
- Apache Maven
- Git
- BrowserStack account (for cloud execution)

### 1. Clone the Repository

```bash
git clone https://github.com/hanisika-collab/saucedemo-automation-framework.git
```

### 2. Navigate to the Project

```bash
cd saucedemo-automation-framework
```

### 3. Install Maven Dependencies

```bash
mvn clean install
```

## Test Execution

### Local Browser Execution

Run the local TestNG suite:

```bash
mvn clean test -Dsurefire.suiteXmlFiles=testng.xml
```

### BrowserStack Cloud Execution

Configure the following environment variables before running cloud tests:

```text
BROWSERSTACK_USERNAME=your_username
BROWSERSTACK_ACCESS_KEY=your_access_key
```

Never commit actual credentials or access keys to GitHub.

Execute the BrowserStack TestNG suite:

```bash
mvn clean test -Dsurefire.suiteXmlFiles=browserstack.xml
```

## Continuous Integration

This project uses GitHub Actions to execute automated tests on BrowserStack.

**Workflow:** `Selenium BrowserStack CI`

**Workflow file:** `.github/workflows/maven.yml`

The workflow performs the following steps:

1. Checks out the GitHub repository.
2. Sets up Java 21.
3. Configures Maven dependency caching.
4. Retrieves BrowserStack credentials from GitHub Secrets.
5. Executes the BrowserStack TestNG suite.
6. Reports the workflow execution status.

The workflow is currently configured for manual execution using `workflow_dispatch`.

## Test Reports and Screenshots

The framework generates test execution reports using Maven Surefire and TestNG.

**Report locations:**

```text
target/surefire-reports/
```

The Surefire HTML report can be generated using:

```bash
mvn surefire-report:report
```

Generated HTML report:

```text
target/site/surefire-report.html
```

Failure screenshots are stored in:

```text
screenshots/
```

Additional execution evidence is maintained in:

```text
test-evidence/
```

## Learning Outcomes

Through this project, I gained practical experience in:

- Building a Selenium automation framework using Java.
- Implementing the Page Object Model.
- Designing data-driven test cases using TestNG.
- Implementing explicit waits.
- Managing dependencies using Maven.
- Integrating automated tests with BrowserStack.
- Capturing screenshots using TestNG listeners.
- Configuring GitHub Actions for CI execution.
- Debugging automation and CI pipeline failures.

## Future Enhancements

- API automation using REST Assured.
- Integration with advanced test reporting tools.
- Parallel test execution.
- Expanded browser and device coverage.
- Additional end-to-end test scenarios.

## Author

**Hanisika S.**

B.Tech Information Technology

GitHub: [hanisika-collab](https://github.com/hanisika-collab)

---

*This project was developed as part of my hands-on learning in software testing and test automation.*