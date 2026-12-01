package com.mobilestore.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/** Product details (route=product/product). */
public class ProductPage extends StorePage {

    private static final By NAME = By.cssSelector("#content h1");
    private static final By PRICE = By.cssSelector("#content .list-unstyled h2");
    private static final By ADD_TO_CART = By.id("button-cart");
    private static final By SUCCESS_ALERT = By.cssSelector(".alert-success");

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
