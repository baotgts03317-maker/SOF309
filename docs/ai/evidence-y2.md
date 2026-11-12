# AI evidence — Y2 Test Plan and Test Cases

## Tool and version

- Tool: OpenAI Codex
- Model label: GPT-6 (the session identifies the model family; no build or snapshot ID is exposed)
- Date: 2026-11-12
- Use: draft Test Plan and detailed Test Cases from retrieved business rules; the final content was reviewed and edited by the student.

## Retrieved context (RAG)

Knowledge source: `docs/knowledge/business-rules.md`, retrieved from the application's validation, product admin, product listing, and cart modules. Retrieved rule IDs: BR-01 through BR-11. The prompt below includes the retrieved rule content so generation is grounded in the project rules rather than generic assumptions.

## Prompt used

```text
You are helping prepare a concise test plan and detailed test cases for a student web application. Use only the retrieved rules below. Do not invent checkout, payment, server, database, or role behavior. Cover positive and negative paths, equivalence partitions, boundary values, decision tables, and state transitions. For each test case give ID, feature, data/action, expected result, technique, and priority. Keep the plan concise.

Retrieved business rules:
BR-01 name required, 2–30 trimmed characters.
BR-02 email required, basic local@domain.tld pattern, at most 100 characters.
BR-03 password required, 6–20 characters.
BR-04 confirmation exactly matches password.
BR-05 registration rejects duplicate stored email; success stores an account for later login.
BR-06 login succeeds only for a stored email/password pair; invalid credentials create no session.
BR-07 product requires name, positive price, and Snack/Bánh/Kẹo category; image/description optional.
BR-08 product CRUD persists in localStorage; edit preserves ID; delete removes item.
BR-09 cart add increments duplicate item; total is price × quantity; decrementing to zero removes it.
BR-10 case-insensitive product-name search; category and price sort can combine.
BR-11 contact name follows BR-01; message required, 10–500 characters.
```

## Version history

### AI-generated draft (v1)

Draft coverage included registration, login, product CRUD, catalog filtering, cart, and contact validation. Draft test cases were phrased as generic pass/fail scenarios and did not consistently identify the test design technique or the localStorage boundary.

### Edited version (v2)

The final `docs/test-plan.md` and `docs/test-cases.md` add stable IDs, boundary values at each numeric length edge, explicit state transitions, priorities, the localStorage test-data constraint, and a scope limit excluding payment/backend behavior. IDs and rules were checked against the source files and retrieved context. This edit was prepared on the student's behalf and should be reviewed before submission.
