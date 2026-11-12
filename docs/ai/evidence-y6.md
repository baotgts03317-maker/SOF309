# AI evidence — Y6 implementation stages

## Page Object and Selenium script

- Tool/model: OpenAI Codex, GPT-6 (build ID unavailable in the session UI), 2026-11-12.
- Prompt: “Using the retrieved Snacky business rules and the supplied HTML/JavaScript pages, create Java Selenium Page Objects for registration, login, product administration, and cart. Add JUnit browser scenarios for successful registration/login, product CRUD, and cart quantity/total. Keep selectors tied to existing IDs or data attributes, clear localStorage between tests, and do not invent checkout or server behavior.”
- AI draft: one Selenium test class drove the pages directly and had no explicit Page Object boundary.
- Edited version: `src/test/java/edu/sof309/snacky/pages/` separates RegisterPage, LoginPage, AdminPage, and CartPage. `SnackyUiTest` now composes those pages, uses generated test emails, clears browser state, and tests only present features. `data-action` selectors were added to the existing product row buttons.

## Error analysis and debugging

- Failed run: `mvn -Psmoke test` in the restricted shell failed during Selenium test setup.
- Stack trace excerpt: `java.nio.file.AccessDeniedException: ...\\ASM-source\\ASM` at `WindowsPath.toRealPath` and `SnackyUiTest.startStaticServer(SnackyUiTest.java:40)`.
- AI diagnosis: the failure happened before a browser scenario began, while resolving the test web root. The same full suite had already passed with workspace file access; this was an execution permission issue, not a Snacky behavior defect.
- Action and result: reran the smoke suite with permission to read the workspace. Both smoke tests passed. No application code change was made for this environment-only failure.
- Separate Selenium warning: Chrome exposes CDP 157 while Selenium 4.52.0 includes CDP 156; tests use standard WebDriver APIs and passed. This is recorded as a compatibility warning, not a test failure.

## GitHub Actions workflow

- Prompt: “Create a GitHub Actions workflow that runs the full Maven/JUnit/Selenium suite on push and pull request, supports a manually selected smoke group, and uploads the Extent HTML and Surefire XML reports even when a test fails.”
- AI draft: one workflow job running the suite and uploading reports.
- Edited version: `.github/workflows/ci.yml` selects the `smoke` Maven profile only for a manual `group=smoke` run; push, pull request, and manual full runs use the full suite. Report upload uses `always()` so failures remain inspectable. Actions and dependency versions were checked against primary project documentation when available.

## Code review decisions

| AI proposal | Decision | Reason |
|---|---|---|
| Convert the supplied site into a Spring Boot application with database-backed accounts | Deferred | The supplied archive is a static site with no backend; a rewrite would exceed the assignment's testing focus and change the prior project substantially. The limitation is documented for the defense. |
| Add product update behavior so the chosen page has full CRUD | Accepted | Admin had create/read/delete only; update is needed for Y4 CRUD coverage. |
| Keep registration/login data in localStorage for the browser test demo | Accepted with limitation | Matches the static application architecture and permits local test flows. It is not secure authentication and is explicitly documented. |
| Use stable IDs/data attributes in browser selectors | Accepted | Reduces test coupling to visible text layout and supports Page Object scripts. |
