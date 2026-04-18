package com.store.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {

    private By signInBtn = By.cssSelector("[data-test='nav-sign-in']");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public void goToLogin() {
        sleep();
        click(signInBtn);
        sleep();
    }
}