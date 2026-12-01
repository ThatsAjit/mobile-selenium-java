package com.mobilestore.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/** Category listing (route=product/category), e.g. Phones & PDAs. */
public class CategoryPage extends StorePage {

    private static final By HEADING = By.cssSelector("#content h2");

    public CategoryPage(WebDriver driver) {
        super(driver);
    }

    public CategoryPage waitForLoad() {
        waitForVisible(HEADING);
        return this;
    }

    public String heading() {
        return text(HEADING);
    }
}
