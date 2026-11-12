# Snacky business rules (RAG reference)

These rules were retrieved from `js/modules/form-validation.js`, `js/modules/admin.js`, `js/modules/cart-page.js`, `js/modules/cart.js`, and the page forms before generating the test plan.

| ID | Rule |
|---|---|
| BR-01 | Name is required and contains 2–30 characters after trimming. |
| BR-02 | Email is required, must match a basic `local@domain.tld` pattern, and is at most 100 characters. |
| BR-03 | Password is required and contains 6–20 characters. |
| BR-04 | Registration confirmation must exactly match the password. |
| BR-05 | Registration rejects an email already stored in the browser. Successful registration stores the account and allows a later login. |
| BR-06 | Login succeeds only for a stored email/password pair; invalid credentials show an error and do not create a session. |
| BR-07 | A product requires a non-empty name, a positive price, and one supported category (Snack, Bánh, Kẹo). Image and description are optional. |
| BR-08 | Product CRUD changes persist in localStorage; editing preserves the product ID; deleting removes the product. |
| BR-09 | Adding the same product to cart increments quantity. Cart total is the sum of price × quantity. Decreasing quantity to zero removes the item. |
| BR-10 | Product search matches name case-insensitively; category and ascending/descending price filters may be combined. |
| BR-11 | Contact name follows BR-01; message is required and contains 10–500 characters. |

## Retrieval note

The rules above are the retrieved context supplied to the generative prompt in `../ai/evidence-y2.md`. Where the original implementation had no account/session behavior, BR-05 and BR-06 describe the Y1 implementation added for this assignment.
