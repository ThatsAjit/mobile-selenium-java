package com.mobilestore.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/** Search results (route=product/search). */
public class SearchPage extends StorePage {

    private static final By HEADING = By.cssSelector("#content h1");

    public SearchPage(WebDriver driver) {
        super(driver);
    }

    public SearchPage waitForLoad() {
        waitForVisible(HEADING);
        return this;
    }

    public String heading() {
        return text(HEADING);
    }
}
