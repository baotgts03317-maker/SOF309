# Test execution record

Environment: Windows 11, Java 25.0.1, Maven 3.10.0, JUnit 6.1.3, Selenium 4.52.0, Chrome.

| Run | Result |
|---|---|
| Full suite (`mvn test`) | 17 tests, 0 failures, 0 errors: 15 JUnit rule checks and 2 Selenium browser scenarios. |
| Smoke (`mvn -Psmoke test`) | 2 tests, 0 failures, 0 errors: valid rule set and registration/login/product CRUD. |

Selenium reported a non-fatal CDP compatibility warning: browser CDP 157, closest supported CDP 156. The suite uses standard WebDriver APIs and passed. The GitHub Actions workflow uploads Extent HTML and Surefire XML reports for each CI run.
