# Selenium Automation Exercise

Java 17 + Maven + Selenium 4 + TestNG Page Object Model sample project.

## Requirements
- JDK 17 or newer
- Maven 3.8+
- Google Chrome (default), Microsoft Edge, or Firefox
- Internet access for Maven dependencies and Selenium Manager/browser driver setup

## Run
From this project folder:

```bash
mvn clean test
```

The browser defaults to Chrome. Set `headless=true` in
`src/test/resources/config.properties` to run Chrome without a visible window.
Change `browser` to `edge` or `firefox` to use another installed browser.

## Configuration
Edit `src/test/resources/config.properties`. The default target is
https://automationexercise.com because the page objects and test cases use
that site's UI.

## Reports
TestNG/Surefire reports are generated under `target/surefire-reports/`.
Failure screenshots are saved under `test-output/screenshots/`.
