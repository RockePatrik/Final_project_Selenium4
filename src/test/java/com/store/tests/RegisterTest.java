package com.store.tests;

import com.store.utils.BaseTest;
import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

@Epic("Registro")
@Feature("Registro de usuarios")
public class RegisterTest extends BaseTest {

    @BeforeMethod
    public void setupRegister() {
        homePage.goToLogin();
        loginPage.goToRegister();
    }

    // Registro correcto
    @Test(groups = {"Functional"})
    @Story("Registro exitoso")
    @Severity(SeverityLevel.CRITICAL)
    public void TC_Register_01_success() {

        String email = "test" + System.currentTimeMillis() + "@mail.com";

        registerPage.fillForm(
                "Juan",
                "Perez",
                "1995-01-01",
                "Street 123",
                "12345",
                "42",
                "CDMX",
                "CDMX",
                "5551234567",
                email,
                "Password123!"
        );

        registerPage.selectCountry("Mexico");
        registerPage.submit();

        Assert.assertTrue(
                registerPage.isRegistrationSuccessful(),
                "El usuario debería registrarse correctamente"
        );
    }

    // Campos vacíos
    @Test(groups = {"Functional", "Integration"})
    @Story("Validación de campos vacíos")
    @Severity(SeverityLevel.CRITICAL)
    public void TC_Register_02_empty_fields() {

        registerPage.submit();

        Assert.assertTrue(
                registerPage.isValidationDisplayed(),
                "Debe mostrar validaciones de campos vacíos"
        );
    }

    // Email inválido
    @Test(groups = {"Functional", "Regression"})
    @Story("Validación de email inválido")
    @Severity(SeverityLevel.NORMAL)
    public void TC_Register_03_invalid_email() {

        registerPage.fillForm(
                "Juan",
                "Perez",
                "1995-01-01",
                "Street 123",
                "12345",
                "42",
                "CDMX",
                "CDMX",
                "5551234567",
                "correo-invalido",
                "Password123!"
        );

        registerPage.selectCountry("Mexico");
        registerPage.submit();

        Assert.assertTrue(
                registerPage.isValidationDisplayed(),
                "Debe detectar email inválido"
        );
    }

    // Password débil
    @Test(groups = {"Regression"})
    @Story("Validación de contraseña débil")
    @Severity(SeverityLevel.NORMAL)
    public void TC_Register_04_weak_password() {

        String email = "test" + System.currentTimeMillis() + "@mail.com";

        registerPage.fillForm(
                "Juan",
                "Perez",
                "1995-01-01",
                "Street 123",
                "12345",
                "42",
                "CDMX",
                "CDMX",
                "5551234567",
                email,
                "123"
        );

        registerPage.selectCountry("Mexico");
        registerPage.submit();

        Assert.assertTrue(
                registerPage.isValidationDisplayed(),
                "Debe marcar la contraseña como débil"
        );
    }

    // Email duplicado
    @Test(groups = {"Integration"})
    @Story("Validación de email duplicado")
    @Severity(SeverityLevel.CRITICAL)
    public void TC_Register_05_duplicate_email() {

        registerPage.fillForm(
                "Juan",
                "Perez",
                "1995-01-01",
                "Street 123",
                "12345",
                "42",
                "CDMX",
                "CDMX",
                "5551234567",
                "test@mail.com",
                "Password123!"
        );

        registerPage.selectCountry("Mexico");
        registerPage.submit();

        Assert.assertTrue(
                registerPage.isErrorMessageDisplayed(),
                "Debe detectar que el email ya está registrado"
        );
    }
}