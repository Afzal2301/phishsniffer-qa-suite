# PhishSniffer QA Suite

Automated UI tests for [PhishSniffer](https://phishsniffer.onrender.com), my full-stack phishing analysis platform
(FastAPI backend, JavaScript single-page frontend). This project tests the live app end to end like a user would:
register, login, logout and scanning an `.eml` file.

**Status:** in progress. Core flows are automated; more cases are planned (see `TEST_CASES.md`).

## Tech stack
- Java 11+, Maven
- Selenium WebDriver 4 (Chrome)
- TestNG
- Page Object Model
- GitHub Actions (headless run on every push)
- REST Assured (server wake-up and test user setup)
## Project structure
```
src/test/java/com/phishsniffer/qa
  base/   BaseTest      browser start/stop, wakes the free-tier server, screenshot on failure
  pages/  *Page         one class per screen (Login, Register, Dashboard, Scan, Results, Home)
  utils/  ApiClient     creates test users through the API; TestData for unique names and file paths
  tests/  *Test         LoginTest, RegisterTest, ScanTest
src/test/resources/testdata   sample .eml files and a wrong-type file
testng.xml                    suite definition
TEST_CASES.md                 the full test case list and what is automated
BUG_LOG.md                    bugs found in PhishSniffer while testing
```

## How to run
1. Install JDK 11 or newer and Google Chrome.
2. Open the folder in IntelliJ (open `pom.xml` as a project) and let Maven download the dependencies.
3. Right-click `testng.xml` and choose Run, or from a terminal:
   ```
   mvn test
   mvn test -Dheadless=true                      (no browser window)
   mvn test -DbaseUrl=http://localhost:8000      (test a local copy instead of the live site)
   ```
4. Reports: `target/surefire-reports`. Screenshots of failed tests: `target/screenshots`.

## Notes
- The live app runs on a free Render plan that sleeps when idle, so the suite wakes it up before the first test.
- Tests that need an existing user create one through the API first, so they stay fast and independent.
- Every run uses fresh usernames, so tests can be re-run any number of times.
