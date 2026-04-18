package com.store.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class BasePage {

    protected WebDriver driver;

    public BasePage(WebDriver driver) {
        this.driver = driver;
    }

    public void click(By locator) {
        driver.findElement(locator).click();
    }

    public void type(By locator, String text) {
        driver.findElement(locator).clear();
        driver.findElement(locator).sendKeys(text);
    }

    public boolean isDisplayed(By locator) {
        return driver.findElements(locator).size() > 0;
    }

    protected void sleep() {
        try { Thread.sleep(2000); } catch (Exception e) {}
    }
}