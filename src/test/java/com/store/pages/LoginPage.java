package com.store.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class LoginPage {

    private WebDriver driver;
    private WebDriverWait wait;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // elementos
    private By signInButton = By.cssSelector("[data-test='nav-sign-in']");
    private By emailInput = By.id("email");
    private By passwordInput = By.id("password");
    private By loginButton = By.cssSelector("input[data-test='login-submit']");
    private By errorMessage = By.cssSelector(".alert-danger, .toast-error");
    private By successIndicator = By.xpath("//a[contains(text(),'Logout') or contains(text(),'Mi cuenta')]");
    private By forgotPasswordLink = By.cssSelector("[data-test='forgot-password-link']");
    private By registerLink = By.cssSelector("[data-test='register-link']");

    // ------------------------

    @Step("Abrir pantalla de login")
    public void openLogin() {
        wait.until(ExpectedConditions.elementToBeClickable(signInButton)).click();
    }

    @Step("Iniciar sesión con email: {0}")
    public void login(String email, String password) {

        try {
            wait.until(ExpectedConditions.elementToBeClickable(signInButton)).click();
        } catch (Exception ignored) {}

        wait.until(ExpectedConditions.visibilityOfElementLocated(emailInput))
                .sendKeys(email);

        wait.until(ExpectedConditions.visibilityOfElementLocated(passwordInput))
                .sendKeys(password);

        wait.until(ExpectedConditions.elementToBeClickable(loginButton)).click();
    }

    @Step("Validar que el login fue exitoso")
    public boolean isLoginSuccessful() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(successIndicator)
        ).isDisplayed();
    }

    @Step("Validar que se muestra mensaje de error")
    public boolean isErrorMessageDisplayed() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(errorMessage)
        ).isDisplayed();
    }

    @Step("Validar error por campos vacíos")
    public boolean isBlankFieldsErrorDisplayed() {
        return isErrorMessageDisplayed();
    }

    @Step("Ir a recuperación de contraseña")
    public void goToForgotPassword() {
        wait.until(ExpectedConditions.elementToBeClickable(forgotPasswordLink)).click();
    }

    @Step("Validar que la página de recuperación está abierta")
    public boolean isForgotPasswordPageOpened() {
        return wait.until(ExpectedConditions.urlContains("forgot-password"));
    }

    @Step("Ir a registro de usuario")
    public void goToRegister() {
        driver.findElement(registerLink).click();

        wait.until(
                ExpectedConditions.presenceOfElementLocated(By.id("first_name"))
        );
    }

    @Step("Validar que la página de login está cargada")
    public boolean isLoginPageLoaded() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(emailInput)
        ).isDisplayed();
    }
}