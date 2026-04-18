package com.store.tests;

import com.store.pages.LoginPage;
import com.store.utils.BaseTest;
import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

@Epic("Acceso")
@Feature("Login")
public class LoginTest extends BaseTest {

    @BeforeMethod
    public void setup() {
        super.setup();
        homePage.goToLogin();
    }

    // Login correcto
    @Test(groups = {"Functional"})
    @Story("Inicio de sesión exitoso")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Usuario ingresa credenciales válidas y accede correctamente")
    public void TC_Login_01_success() {

        loginPage.login("rocke@gmail.com", ".Temporal6");

        Assert.assertTrue(
                loginPage.isLoginSuccessful(),
                "El usuario no pudo iniciar sesión"
        );
    }

    // Credenciales incorrectas
    @Test(groups = {"Functional", "Integration"})
    @Story("Credenciales incorrectas")
    @Severity(SeverityLevel.NORMAL)
    @Description("El sistema muestra error con credenciales inválidas")
    public void TC_Login_02_invalidCredentials() {

        loginPage.login("user@valid.com", "wrongpass");

        Assert.assertTrue(loginPage.isErrorMessageDisplayed());
    }

    // Campos vacíos
    @Test(groups = {"Functional", "Regression"})
    @Story("Campos vacíos")
    @Severity(SeverityLevel.NORMAL)
    @Description("No permite login sin datos")
    public void TC_Login_03_blankCredentials() {

        loginPage.login("", "");

        Assert.assertTrue(loginPage.isBlankFieldsErrorDisplayed());
    }

    // Usuario no registrado
    @Test(groups = {"Regression"})
    @Story("Correo no registrado")
    @Severity(SeverityLevel.NORMAL)
    @Description("Usuario intenta acceder con correo inexistente")
    public void TC_Login_04_unregisteredEmail() {

        loginPage.login("noexiste@correo.com", "123456");

        Assert.assertTrue(loginPage.isErrorMessageDisplayed());
    }

    // Recuperación de contraseña
    @Test(groups = {"Functional", "Integration"})
    @Story("Recuperación de contraseña")
    @Severity(SeverityLevel.MINOR)
    @Description("Usuario accede a recuperación de contraseña")
    public void TC_Login_05_forgotPassword() {

        loginPage.goToForgotPassword();

        Assert.assertTrue(loginPage.isForgotPasswordPageOpened());
    }
}