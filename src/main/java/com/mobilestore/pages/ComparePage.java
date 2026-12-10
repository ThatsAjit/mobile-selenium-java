package com.mobilestore.pages;

import com.mobilestore.config.ConfigReader;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

/** Product comparison (route=product/compare): one column per product, one row per attribute. */
public class ComparePage extends StorePage {

    private static final By HEADING = By.cssSelector("#content h1");
    private static final By PRODUCT_NAMES = By.xpath("//div[@id='content']//table//tr[td[1][normalize-space()='Product']]/td[position()>1]//strong");
    private static final By PRICES = By.xpath("//div[@id='content']//table//tr[td[1][normalize-space()='Price']]/td[position()>1]");

    public ComparePage(WebDriver driver) {
        super(driver);
    }

    public ComparePage open() {
        driver.get(ConfigReader.baseUrl() + "/index.php?route=product/compare");
        waitForVisible(HEADING);
        return this;
    }

    public List<String> productNamesCompared() {
        return driver.findElements(PRODUCT_NAMES).stream().map(WebElement::getText).map(String::trim).toList();
    }

    public List<String> prices() {
        return driver.findElements(PRICES).stream().map(WebElement::getText).map(String::trim).toList();
    }
}
