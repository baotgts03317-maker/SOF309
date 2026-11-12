# Snacky test cases

| ID | Feature | Test data / action | Expected result | Technique | Priority |
|---|---|---|---|---|---|
| TC-REG-01 | Register | Valid unique name/email/password/confirmation | Account stored; success message; form clears | Equivalence partition | High |
| TC-REG-02 | Name boundary | 1, 2, 30, 31 characters | Reject 1/31; accept 2/30 | Boundary values | High |
| TC-REG-03 | Email | Valid address, malformed address, >100 characters | Accept valid only | Equivalence + boundary | High |
| TC-REG-04 | Password boundary | Length 5, 6, 20, 21 | Reject 5/21; accept 6/20 | Boundary values | High |
| TC-REG-05 | Password confirmation | Matching and non-matching values | Accept match; reject mismatch | Equivalence partition | High |
| TC-REG-06 | Duplicate registration | Register the same email twice | Second registration rejected; one account remains | State transition | High |
| TC-LOG-01 | Login | Existing email and correct password | Success message and session created | Decision table | High |
| TC-LOG-02 | Login | Unknown email or wrong password | Error message; no session | Decision table | High |
| TC-PROD-01 | Create product | Name, positive price, supported category | Product appears in admin list and catalog | Positive path | High |
| TC-PROD-02 | Create product validation | Empty name, zero/negative price, no category | Product is not saved | Boundary/negative | High |
| TC-PROD-03 | Update product | Edit name, price, category of existing product | Updated values shown; ID unchanged | State transition | High |
| TC-PROD-04 | Delete product | Confirm deletion | Product absent from list and persisted data | State transition | High |
| TC-FLT-01 | Search/filter/sort | Search term + category + each sort order | Only matching category/name; prices ordered correctly | Decision table | Medium |
| TC-CART-01 | Cart add/increase | Add one item twice; increase once | Quantity 3; total equals price × 3 | State transition | High |
| TC-CART-02 | Cart decrease/remove | Decrease quantity to zero, then remove item | Item disappears; total/count update | Boundary/state transition | High |
| TC-CON-01 | Contact validation | Message lengths 9, 10, 500, 501 | Reject 9/501; accept 10/500 | Boundary values | Medium |
