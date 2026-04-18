package com.store.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class RegisterPage extends BasePage {

    private WebDriverWait wait;

    public RegisterPage(WebDriver driver) {
        super(driver);
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }


    // LOCALIZADORES


    private By firstName = By.id("first_name");
    private By lastName = By.id("last_name");
    private By dob = By.id("dob");
    private By street = By.id("street");
    private By postalCode = By.id("postal_code");

    // Campo número (puede variar en la página)
    private By number = By.xpath("//input[@id='number' or @name='number' or contains(@id,'num')]");

    private By city = By.id("city");
    private By state = By.id("state");
    private By phone = By.id("phone");
    private By email = By.id("email");
    private By password = By.id("password");
    private By country = By.id("country");

    private By submitBtn = By.cssSelector("button[type='submit']");

    private By successMsg = By.cssSelector(".alert-success");
    private By errorMsg = By.cssSelector(".alert-danger");
    private By validationMsg = By.cssSelector(".help-block");


    // UTILIDAD


    private WebElement waitElement(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }


    // ACCIONES

    // Llenar formulario de registro
    @Step("Llenar formulario de registro")
    public void fillForm(
            String name,
            String last,
            String birth,
            String addr,
            String zip,
            String numberVal,
            String cityVal,
            String stateVal,
            String phoneVal,
            String mail,
            String pass
    ) {
        type(firstName, name);
        type(lastName, last);
        type(dob, birth);
        type(street, addr);
        type(postalCode, zip);

        // Espera campo número
        waitElement(number).sendKeys(numberVal);

        type(city, cityVal);
        type(state, stateVal);
        type(phone, phoneVal);
        type(email, mail);
        type(password, pass);
    }

    // Seleccionar país
    @Step("Seleccionar país: {0}")
    public void selectCountry(String countryName) {
        WebElement dropdown = waitElement(country);
        new Select(dropdown).selectByVisibleText(countryName);
    }

    // Enviar formulario
    @Step("Enviar formulario de registro")
    public void submit() {
        waitElement(submitBtn).click();
    }


    // VALIDACIONES


    // Registro correcto
    @Step("Validar registro exitoso")
    public boolean isRegistrationSuccessful() {
        return driver.findElements(successMsg).size() > 0;
    }

    // Errores o validaciones
    @Step("Validar mensajes de error")
    public boolean isValidationDisplayed() {
        return driver.findElements(validationMsg).size() > 0
                || driver.findElements(errorMsg).size() > 0;
    }

    // Mensaje de error general
    @Step("Validar mensaje de error")
    public boolean isErrorMessageDisplayed() {
        return driver.findElements(errorMsg).size() > 0;
    }
}