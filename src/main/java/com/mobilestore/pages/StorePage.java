package com.mobilestore.pages;

import com.mobilestore.config.ConfigReader;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

/** The store's responsive header shared by every page: hamburger menu, search box, cart total, account links. */
public class StorePage extends BasePage {

    private static final By MENU_BUTTON = By.cssSelector("#menu .navbar-toggle");
    private static final By MENU_PANEL = By.cssSelector("#menu .navbar-collapse");
    private static final By MENU_CATEGORIES = By.cssSelector("#menu .navbar-collapse > ul > li > a");
    private static final By SEARCH_INPUT = By.cssSelector("#search input[name='search']");
    private static final By SEARCH_BUTTON = By.cssSelector("#search button");
    private static final By CART_TOTAL = By.id("cart-total");
    private static final By CONTENT_HEADING = By.cssSelector("#content h1, #content h2");
    private static final By CONTENT_MESSAGE = By.cssSelector("#content > p");
    private static final By SUCCESS_ALERT = By.cssSelector(".alert-success");
    private static final By WARNING_ALERT = By.cssSelector(".alert-danger");

    public StorePage(WebDriver driver) {
        super(driver);
    }

    public StorePage open() {
        driver.get(ConfigReader.baseUrl() + "/");
        waitForVisible(MENU_BUTTON);
        return this;
    }

    public long viewportWidth() {
        return (Long) ((JavascriptExecutor) driver).executeScript("return window.innerWidth;");
    }

    public boolean isMenuButtonVisible() {
        return driver.findElement(MENU_BUTTON).isDisplayed();
    }

    public boolean isMenuCollapsed() {
        return !driver.findElement(MENU_PANEL).isDisplayed();
    }

    public StorePage openMenu() {
        click(MENU_BUTTON);
        waitForVisible(MENU_PANEL);
        // Bootstrap animates the collapse; links report empty text until the panel has finished expanding.
        waitUntil(d -> {
            String cls = d.findElement(MENU_PANEL).getAttribute("class");
            return cls.contains("in") && !cls.contains("collapsing");
        });
        waitUntil(d -> d.findElements(MENU_CATEGORIES).stream().allMatch(e -> !categoryText(e).isEmpty()));
        return this;
    }

    /** Uses textContent rather than getText so links clipped by the collapse container still report their label. */
    private static String categoryText(WebElement e) {
        String t = e.getDomProperty("textContent");
        return t == null ? "" : t.trim();
    }

    public List<String> menuCategories() {
        return waitForAll(MENU_CATEGORIES).stream().map(StorePage::categoryText).filter(t -> !t.isEmpty()).toList();
    }

    public CategoryPage chooseCategory(String name) {
        click(By.xpath("//*[@id='menu']//ul/li/a[normalize-space()='" + name + "']"));
        return new CategoryPage(driver).waitForLoad();
    }

    public SearchPage search(String term) {
        type(SEARCH_INPUT, term);
        click(SEARCH_BUTTON);
        return new SearchPage(driver).waitForLoad();
    }

    public String headerCartTotal() {
        return text(CART_TOTAL);
    }

    /** First h1/h2 in the content area, e.g. "Your Account Has Been Created!" or "My Account". */
    public String pageHeading() {
        return text(CONTENT_HEADING);
    }

    public String contentMessage() {
        return text(CONTENT_MESSAGE);
    }

    /** True when any paragraph in the content area shows exactly this message. */
    public boolean hasContentMessage(String message) {
        return driver.findElements(CONTENT_MESSAGE).stream().anyMatch(e -> e.getText().trim().equals(message));
    }

    /** Content messages appear after AJAX reloads (e.g. emptying the cart), so wait for the expected text. */
    public void waitUntilMessage(String message) {
        waitUntil(d -> hasContentMessage(message));
    }

    /** Alert text without the dismiss "×". */
    public String successMessage() {
        return stripClose(text(SUCCESS_ALERT));
    }

    public String warningMessage() {
        return stripClose(text(WARNING_ALERT));
    }

    private static String stripClose(String alert) {
        return alert.replace("×", "").trim();
    }

    protected List<WebElement> productCards() {
        return driver.findElements(By.cssSelector(".product-thumb"));
    }

    public List<String> productNames() {
        return driver.findElements(By.cssSelector(".product-thumb h4 a")).stream().map(e -> e.getText().trim()).toList();
    }

    public ProductPage openProduct(String name) {
        click(By.xpath("//div[contains(@class,'product-thumb')]//h4/a[normalize-space()='" + name + "']"));
        return new ProductPage(driver).waitForLoad();
    }
}
