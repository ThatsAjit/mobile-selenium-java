package com.mobilestore.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;

/** Product details (route=product/product). */
public class ProductPage extends StorePage {

    private static final By NAME = By.cssSelector("#content h1");
    private static final By PRICE = By.cssSelector("#content .list-unstyled h2");
    private static final By ADD_TO_CART = By.id("button-cart");
    private static final By SUCCESS_ALERT = By.cssSelector(".alert-success");
    private static final By ADD_TO_COMPARE = By.cssSelector("button[onclick^='compare.add']");
    private static final By CURRENCY_TOGGLE = By.cssSelector("#form-currency .dropdown-toggle");
    private static final By CURRENCY_SYMBOL = By.cssSelector("#form-currency .dropdown-toggle strong");
    private static final By REVIEW_TAB = By.cssSelector("a[href='#tab-review']");
    private static final By REVIEW_NAME = By.id("input-name");
    private static final By REVIEW_TEXT = By.id("input-review");
    private static final By REVIEW_SUBMIT = By.id("button-review");
    private static final By REVIEW_ALERT = By.cssSelector("#tab-review .alert, #form-review ~ .alert");

    /** Adds the product to the comparison; the store confirms with an AJAX alert. */
    public ProductPage addToCompare() {
        click(ADD_TO_COMPARE);
        waitForVisible(SUCCESS_ALERT);
        return this;
    }

    /** Switches the store currency (EUR, GBP, USD) through the header dropdown; the page reloads with converted prices. */
    public ProductPage switchCurrency(String code) {
        String before = text(CURRENCY_SYMBOL);
        click(CURRENCY_TOGGLE);
        click(By.cssSelector("#form-currency button[name='" + code + "']"));
        waitUntil(d -> !text(CURRENCY_SYMBOL).equals(before));
        return waitForLoad();
    }

    /** Submits the review form on the Reviews tab; a rating of 0 leaves the stars unselected. Returns the store's reply. */
    public String writeReview(String name, int rating, String text) {
        click(REVIEW_TAB);
        type(REVIEW_NAME, name);
        type(REVIEW_TEXT, text);
        if (rating > 0) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();",
                    driver.findElement(By.cssSelector("input[name='rating'][value='" + rating + "']")));
        }
        click(REVIEW_SUBMIT);
        return waitForVisible(REVIEW_ALERT).getText().replace("×", "").trim();
    }

    public ProductPage(WebDriver driver) {
        super(driver);
    }

    public ProductPage waitForLoad() {
        waitForVisible(ADD_TO_CART);
        return this;
    }

    public String name() {
        return text(NAME);
    }

    public String price() {
        return text(PRICE);
    }

    /** Adds one unit; the store confirms with an AJAX alert and updates the header cart total. */
    public ProductPage addToCart() {
        click(ADD_TO_CART);
        waitForVisible(SUCCESS_ALERT);
        waitUntil(d -> !headerCartTotal().startsWith("0 item"));
        return this;
    }
}
