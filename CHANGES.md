# Changes

## Compile error (the reason the project did not run)
`src/test/java/com/tarim/pages/ProductsPage.java`, lines 4, 8 and 49 contained the
two typed characters `\n` instead of a real new line. Java reported
`illegal character: '\'`. They are now real line breaks.

## Reliability fixes (to prevent likely failures when tests run)
- `ProductsPage.searchFor`: waits until the heading says "Searched".
- `ProductsPage.addFirstProductToCart`: clicks with JavaScript and waits for the
  "Added!" popup before the test opens the cart.
- `BaseTest`: blocks common ad servers in Chrome and Edge.

# How to run
1. Install JDK 17 or newer, Maven 3.8+ and Google Chrome.
2. Check in a new terminal: `java -version` and `mvn -version`.
3. Unzip, then `cd` into the folder that contains `pom.xml`.
4. Run `mvn clean test` (internet is required).

Eclipse: File > Import > Maven > Existing Maven Projects, then right-click the
project > Maven > Update Project, then Run As > Maven test.

Reports: `target/surefire-reports/`. Failure screenshots: `test-output/screenshots/`.
