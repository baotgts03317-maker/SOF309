# Snacky test plan

## Scope

Validate registration, login, product administration (create/read/update/delete), product search/filter/sort, and cart quantity/total behavior in the supplied Snacky web application.

## Test approach

- Use equivalence partitioning and boundary-value analysis for form input limits.
- Use decision-table coverage for login credentials, product category, and combined product filters.
- Use state-transition checks for registration/login and cart quantity changes.
- Use JUnit 6 for Java business-rule tests and Selenium WebDriver for browser flows.
- Run the smoke-tagged successful registration/login and product CRUD flow on demand; run the full suite on pushes and pull requests.

## Test data and environment

Use unique `@example.test` email addresses and synthetic product names. The application runs as a static site and persists state in browser localStorage. Tests clear their own localStorage before each browser scenario. No production account or payment flow is present.

## Entry and exit criteria

Entry: application files and Java 17+ available. Exit: all required tests pass; any failure is recorded with its test ID and report. Browser coverage is limited to Chrome.

## Limits

The supplied ASM archive contains HTML/CSS/JavaScript only; it has no Java controller, server, or database. The JUnit module therefore exercises a Java business-rule reference implementation of the same published rules; Selenium exercises the actual web pages. localStorage credentials are suitable only for this local educational demo, not real authentication.
