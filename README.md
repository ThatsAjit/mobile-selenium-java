# Mobile Web Store UI Automation (Selenium + Java, Cucumber BDD, phone emulation)

Selenium 4 / Cucumber-JVM / TestNG framework that drives the responsive OpenCart demo store
[tutorialsninja.com/demo](https://tutorialsninja.com/demo/) **as a phone**: Chromium's mobile
emulation gives the browser a 390x844 viewport, a device pixel ratio of 3, touch and a mobile
user agent, so the store serves its mobile layout (hamburger menu, stacked header). Covers the
mobile navigation, search, the Phones & PDAs catalog, product and cart, and customer registration
and login.

Scenarios are written in Gherkin under `src/test/resources/features`. Step definitions drive Page
Objects that share a `StorePage` base for the responsive header, and a per-scenario
`ScenarioContext` (injected by PicoContainer) carries state. Every scenario starts a fresh browser.

A matching Playwright + C# (Reqnroll BDD) framework lives in the separate `mobile-playwright-dotnet` repository.

Notes:

- `DriverFactory` applies Chrome's `mobileEmulation` option (the same mechanism as the DevTools
  device toolbar) for Chrome and Edge. Firefox has no equivalent, so it only gets a phone-sized window.
- The demo is a shared store: registration uses a unique e-mail per run, and the suite never relies
  on a wrong-password login because the demo locks accounts after repeated failures.
- The "no products" message is not the first paragraph of the content area, so message checks look
  through all content paragraphs.

## Features and scenarios (16)

| Feature (tag) | Scenario |
|---|---|
| navigation (`@navigation`) | The store opens in a phone viewport with a collapsed menu |
| navigation | Opening the menu shows the categories |
| navigation | Navigating to Phones & PDAs lists the phones |
| search (`@search`) | Searching finds matching products |
| search | Searching for an unknown term finds nothing |
| product (`@product`) | Product page shows the name and price |
| product | Adding the product shows a success message and updates the cart total |
| product | Cart page shows the item and updates the total when the quantity changes |
| product | Removing the item empties the cart |
| account (`@account`) | Registering a new account, logging out and logging back in |
| account | Registration requires the mandatory fields and the privacy policy |
| compare (`@compare`) | Adding a phone to the comparison shows a success message |
| compare | Two phones are compared side by side with their prices |
| compare | Switching the currency to Euro converts the price and the cart total |
| compare | A review needs a rating |
| compare | A review needs at least 25 characters |

## Running

Requirements: JDK 17 or newer, Maven 3.9, Chrome (default), Edge or Firefox.
Selenium Manager downloads the matching driver automatically.

```powershell
mvn test
```

Run one feature by tag:

```powershell
mvn test "-Dcucumber.filter.tags=@product"
```

| Property | Env var | Default |
|---|---|---|
| `browser` | `BROWSER` | `chrome` (`edge`, `firefox`) |
| `headless` | `HEADLESS` | `true` |
| `base.url` | `BASE_URL` | `https://tutorialsninja.com/demo` |
| `mobile.emulation` | `MOBILE_EMULATION` | `true` |
| `mobile.width` / `mobile.height` / `mobile.pixel.ratio` | `MOBILE_WIDTH` ... | `390` / `844` / `3` |
| `mobile.user.agent` | `MOBILE_USER_AGENT` | an iPhone Safari user agent |
| `cucumber.filter.tags` | | all scenarios |

Reports: `target/cucumber-reports/cucumber.html` (failed scenarios include a phone-sized screenshot)
and `target/cucumber-reports/cucumber.json`.

## Continuous integration

`.github/workflows/ui-tests.yml` runs the suite headless on Chrome with phone emulation for every push and pull request to `main` and uploads the Cucumber report.

## Layout

```
pom.xml
src/main/java/com/mobilestore/
  config/ConfigReader.java          settings with property/env overrides
  driver/DriverFactory.java         WebDriver per scenario with Chromium mobile emulation
  pages/                            BasePage, StorePage (responsive header), CategoryPage, SearchPage,
                                    ProductPage, CartPage, ComparePage, AccountPages
src/test/java/com/mobilestore/bdd/
  runners/TestRunner.java           Cucumber + TestNG entry point, report plugins
  hooks/Hooks.java                  browser per scenario, screenshot on failure
  context/ScenarioContext.java      state shared between steps
  steps/                            NavigationSteps, CartSteps, AccountSteps, CompareSteps
src/test/resources/
  features/                         navigation, search, product, account, compare
  config.properties
```
