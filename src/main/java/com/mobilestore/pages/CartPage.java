package com.mobilestore.pages;

import com.mobilestore.config.ConfigReader;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

/** Shopping cart (route=checkout/cart). Each product is a table row with a quantity input, update and remove buttons. */
public class CartPage extends StorePage {

    private static final By CONTENT = By.id("content");

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public CartPage open() {
        driver.get(ConfigReader.baseUrl() + "/index.php?route=checkout/cart");
        waitForVisible(CONTENT);
        return this;
    }

    private By row(String productName) {
        return By.xpath("//div[@id='content']//table//tr[td//a[normalize-space()='" + productName + "']]");
    }

    public boolean hasRow(String productName) {
        return !driver.findElements(row(productName)).isEmpty();
    }

    public String quantity(String productName) {
        return waitForVisible(row(productName)).findElement(By.cssSelector("input[name^='quantity']")).getAttribute("value");
    }

    /** Last cell of the row: the line total, e.g. "$122.00". */
    public String lineTotal(String productName) {
        WebElement r = waitForVisible(row(productName));
        return r.findElement(By.cssSelector("td:last-child")).getText().trim();
    }

    public CartPage setQuantity(String productName, int quantity) {
        WebElement r = waitForVisible(row(productName));
        WebElement input = r.findElement(By.cssSelector("input[name^='quantity']"));
        input.clear();
        input.sendKeys(String.valueOf(quantity));
        r.findElement(By.cssSelector("button[data-original-title='Update']")).click();
        waitUntil(d -> quantity(productName).equals(String.valueOf(quantity)));
        return this;
    }

    public CartPage remove(String productName) {
        waitForVisible(row(productName)).findElement(By.cssSelector("button[data-original-title='Remove']")).click();
        waitUntil(d -> !hasRow(productName));
        return this;
    }
}
