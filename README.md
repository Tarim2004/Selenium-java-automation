# Selenium Java Automation Framework

##  Project Overview

This project is a web automation testing framework developed using **Java, Selenium WebDriver, TestNG, and Maven**.

It automates important functionalities of the [Automation Exercise](https://automationexercise.com/) website and verifies application behavior through automated test cases.

The framework follows the **Page Object Model (POM)** design pattern for better code organization and reusability.

##  Technologies Used

- Java
- Selenium WebDriver
- TestNG
- Maven
- Eclipse IDE
- Git & GitHub

##  Key Features

- Page Object Model (POM) implementation
- Cross-browser testing (Chrome, Firefox, Edge)
- Reusable automation methods
- Explicit waits
- Configuration management
- Failure screenshot capture
- Headless browser execution

##  Test Scenarios

- Homepage validation
- Invalid login validation
- Product search functionality
- Add to cart functionality

## Project Structure

```text
Selenium-Automation/
├── src/
│   ├── main/
│   └── test/
│       ├── java/
│       │   └── com/tarim/
│       │       ├── base/
│       │       ├── config/
│       │       ├── pages/
│       │       ├── tests/
│       │       └── utils/
│       └── resources/
├── testng.xml
├── pom.xml
└── README.md
```

## 🚀 How to Run

**1. Clone the repository**

```bash
git clone https://github.com/Tarim2004/selenium-java-automation.git
```

**2. Open the project in Eclipse** as an Existing Maven Project.

**3. Run the test cases**

```bash
mvn clean test
```

##  Reports & Screenshots

- Test reports: `target/surefire-reports/`
- Failure screenshots: `test-output/screenshots/`

Application Under Test

https://automationexercise.com/

##  Author

**Tarim**

GitHub: [Tarim2004](https://github.com/Tarim2004)

---

**Project:** Selenium Java Automation Framework
