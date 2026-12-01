package com.mobilestore.bdd.context;

import com.mobilestore.pages.AccountPages;
import com.mobilestore.pages.CartPage;
import com.mobilestore.pages.ProductPage;
import com.mobilestore.pages.StorePage;
import org.openqa.selenium.WebDriver;

/**
 * State shared between step classes within one scenario. Cucumber's PicoContainer creates a fresh
 * instance per scenario and injects it into every step/hook class that declares it in its constructor.
 */
public class ScenarioContext {

    private WebDriver driver;
    private StorePage page;
    private ProductPage product;
    private CartPage cart;
    private AccountPages account;
    private String registeredEmail;
    private String registeredPassword;

    public WebDriver driver() {
        return driver;
    }

    public void setDriver(WebDriver driver) {
        this.driver = driver;
    }

    /** Whatever store page is current; every page object shares the header behaviour. */
    public StorePage page() {
        return require(page, "The store has not been opened in this scenario.");
    }

    public void setPage(StorePage page) {
        this.page = page;
    }

    public ProductPage product() {
        return require(product, "No product page is open.");
    }

    public void setProduct(ProductPage product) {
        this.product = product;
        this.page = product;
    }

    public CartPage cart() {
        return require(cart, "The cart page is not open.");
    }

    public void setCart(CartPage cart) {
        this.cart = cart;
        this.page = cart;
    }

    public AccountPages account() {
        return require(account, "No account page is open.");
    }

    public void setAccount(AccountPages account) {
        this.account = account;
        this.page = account;
    }

    public String registeredEmail() {
        return require(registeredEmail, "No account has been registered in this scenario.");
    }

    public String registeredPassword() {
        return registeredPassword;
    }

    public void rememberRegistration(String email, String password) {
        this.registeredEmail = email;
        this.registeredPassword = password;
    }

    private static <T> T require(T value, String message) {
        if (value == null) {
            throw new IllegalStateException(message);
        }
        return value;
    }
}
