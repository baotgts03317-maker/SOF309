# Snacky — SOF309 Assignment

Snacky is the supplied static HTML/CSS/JavaScript snack storefront, extended with local demo registration/login and product update so the assignment can exercise registration, login, and product CRUD. The browser stores its demo data in localStorage; this is not real account security or a production backend.

## Run the website

Use a local web server so browser modules load correctly. From this folder, run:

```powershell
py -m http.server 8000
```

Then open `http://localhost:8000/index.html`.

## Run tests

Requirements: Java 21+, Maven 3.9+, and Google Chrome. Selenium Manager resolves the matching driver.

```powershell
mvn test
mvn -Psmoke test
```

The full suite covers Java business-rule tests, browser registration/login/product CRUD, and cart behavior. The smoke profile runs the tagged registration/login/product CRUD scenario. HTML and Surefire XML reports are written under `target/`.

## Project limitation

The supplied `ASM.rar` contains a static HTML/CSS/JavaScript app and has no Java controller or backend. The Java/JUnit module tests the same business-rule reference contract; Selenium tests the actual browser app. This keeps the original app architecture and makes the mismatch visible for the assignment defense.
