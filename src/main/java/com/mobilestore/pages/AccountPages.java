package com.mobilestore.pages;

import com.mobilestore.config.ConfigReader;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.util.List;

/** Register, login and logout pages (route=account/...). */
public class AccountPages extends StorePage {

    private static final By FIRST_NAME = By.id("input-firstname");
    private static final By LAST_NAME = By.id("input-lastname");
    private static final By EMAIL = By.id("input-email");
    private static final By TELEPHONE = By.id("input-telephone");
    private static final By PASSWORD = By.id("input-password");
    private static final By CONFIRM = By.id("input-confirm");
    private static final By AGREE = By.cssSelector("input[name='agree']");
    private static final By SUBMIT = By.cssSelector("#content form input[type='submit']");
    private static final By FIELD_ERRORS = By.cssSelector("#content .text-danger");

    public AccountPages(WebDriver driver) {
        super(driver);
    }

    public AccountPages openRegister() {
        driver.get(ConfigReader.baseUrl() + "/index.php?route=account/register");
        waitForVisible(FIRST_NAME);
        return this;
    }

    public AccountPages openLogin() {
        driver.get(ConfigReader.baseUrl() + "/index.php?route=account/login");
        waitForVisible(EMAIL);
        return this;
    }

    public AccountPages logout() {
        driver.get(ConfigReader.baseUrl() + "/index.php?route=account/logout");
        waitForVisible(By.cssSelector("#content h1"));
        return this;
    }

    public AccountPages register(String firstName, String lastName, String email, String telephone, String password) {
        type(FIRST_NAME, firstName);
        type(LAST_NAME, lastName);
        type(EMAIL, email);
        type(TELEPHONE, telephone);
        type(PASSWORD, password);
        type(CONFIRM, password);
        // The checkbox is styled; a JavaScript click toggles it reliably on the phone layout.
        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].click();", driver.findElement(AGREE));
        submit();
        return this;
    }

    public AccountPages login(String email, String password) {
        type(EMAIL, email);
        type(PASSWORD, password);
        submit();
        return this;
    }

    public AccountPages submit() {
        click(SUBMIT);
        waitForVisible(By.cssSelector("#content h1, #content h2"));
        return this;
    }

    public List<String> fieldErrors() {
        return driver.findElements(FIELD_ERRORS).stream().map(e -> e.getText().trim()).filter(t -> !t.isEmpty()).toList();
    }
}
