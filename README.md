# SauceDemo SDET Technical Assessment (Selenium + Java + TestNG)

Target: https://www.saucedemo.com

Credentials:
- username: standard_user
- password: secret_sauce

## What this project includes
- Page Object Model (POM)
- Full coverage for the test cases in the assessment document (login, inventory, sorting, cart, checkout, logout, business rules)
- Screenshot automatically on failure -> `reports/screenshots/`
- Execution log -> `reports/execution.log`
- Auto-generated bug report (markdown) -> `reports/bug-report.md`

## Requirements
- Java 11+
- Maven 3.8+
- Chrome (recommended)

## How to run
```bash
mvn test
```

## Notes about "Business Rules"
Some business rules in the assessment (e.g., alphabet-only or max length validation) may not be enforced by SauceDemo itself because it is a demo app.
In that case, the corresponding tests will fail and will be recorded as potential defects inside `reports/bug-report.md`.
