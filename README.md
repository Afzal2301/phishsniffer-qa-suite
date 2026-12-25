# PhishSniffer QA Suite

Automated UI and API tests for [PhishSniffer](https://phishsniffer.onrender.com), a phishing analysis platform I built with a FastAPI backend and a JavaScript single-page frontend. Application code: [PhishSniffer](https://github.com/Afzal2301/PhishSniffer).

## What is covered

| Layer | Coverage |
|---|---|
| UI | Register, login, logout, `.eml` upload and report |
| API | Auth, scanning, history, export, delete |
| Contract | JSON schema checks for user, token and scan responses |
| Security | Invalid token, missing login, access to another user's scan |
| Known bugs | A separate suite for confirmed defects, listed in [BUG_LOG.md](BUG_LOG.md) |

Test cases are listed in [TEST_CASES.md](TEST_CASES.md).

## Tech stack

Java 17, Maven, Selenium WebDriver 4, TestNG, REST Assured, Log4j2, Extent Reports, Docker (Selenium Grid), GitHub Actions.

## Design

- Page Object Model with one class per screen and shared actions in `BasePage`.
- One API class per area, with shared request and response specs in `Specs`.
- One browser per thread using `ThreadLocal`, with test classes running in parallel.
- Environment selected with `-Denv`. The default is `local`.
- Setting priority: `-Dkey=value`, then `env/<name>.properties`, then `config.properties`.
- Tests create their own users, so they do not depend on existing accounts.

```
src/main/java/com/qa/framework
  api/        API calls and specs
  config/     ConfigReader
  driver/     DriverFactory
  listeners/  TestListener
  models/     request and test data records
  pages/      page objects
  reports/    ExtentManager, ExtentTestManager
  utils/      screenshots, JSON reader, test data, server wake-up
src/main/resources
  config.properties, log4j2.xml, env/
src/test/java/com/qa
  base/  dataproviders/  tests/
src/test/resources
  schemas/  testdata/
```

## Prerequisites

- JDK 17 or newer
- Maven
- Google Chrome (Microsoft Edge too for the cross-browser suite)
- Docker (only for Grid)

## How to run

Against the live app:

| What | Command |
|---|---|
| Full suite | `mvn clean test -Denv=prod` |
| Headless | `mvn clean test -Denv=prod -Dheadless=true` |
| Smoke | `mvn clean test -Denv=prod -DsuiteXmlFile=testng-smoke.xml` |
| Chrome and Edge | `mvn clean test -Denv=prod -DsuiteXmlFile=testng-crossbrowser.xml` |
| Known bugs (expected to fail) | `mvn clean test -Denv=prod -DsuiteXmlFile=testng-known-bugs.xml` |
| Screenshot demo (fails on purpose) | `mvn clean test -Denv=prod -DsuiteXmlFile=testng-failure-demo.xml` |

Against a local copy of the app running on `http://localhost:8000`:

```
mvn clean test
```

On Selenium Grid:

```
docker compose up -d
mvn clean test -Denv=prod -DuseGrid=true
docker compose down
```

## Reports

| Output | Location |
|---|---|
| Extent report | `reports/` |
| Screenshots of failed UI tests | `screenshots/` |
| Log file | `logs/automation.log` |

## Continuous integration

GitHub Actions runs the full suite headless against the live app on every push and uploads the reports.

## Notes

- The live app runs on a free plan that sleeps when idle, so the suite wakes it first.
- Test runs create accounts and scans on the target app.
- Scan results depend on external threat intelligence services, so tests check the structure and range of a report, not an exact score.

## Roadmap

1. Database checks with JDBC against a local SQLite database: password is stored hashed, each scan is linked to the right user, and delete removes the row.
2. UI tests for history, export and URL scan, which are covered at API level today.
3. Cucumber for a few business-readable scenarios (optional).