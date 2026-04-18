package com.store.tests;

import com.store.pages.LoginPage;
import com.store.pages.OrderPage;
import com.store.utils.BaseTest;
import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

@Epic("Compra")
@Feature("Order")
public class OrderTest extends BaseTest {

    LoginPage loginPage;
    OrderPage orderPage;

    @BeforeMethod
    public void setup() {
        loginPage = new LoginPage(driver);
        orderPage = new OrderPage(driver);
    }

    // Orden completa correcta
    @Test
    @Story("Orden exitosa")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Usuario completa una compra correctamente")
    public void TC_Order_01_success() {

        loginPage.openLogin();
        loginPage.login("rocke@gmail.com", ".Temporal6");

        orderPage.addProductToCart();
        orderPage.goToCart();
        orderPage.goToCheckout();
        orderPage.completeOrder();

        Assert.assertTrue(
                orderPage.isOrderSuccessful(),
                "La orden debería completarse"
        );
    }

    // Carrito vacío
    @Test
    @Story("Intento de compra sin productos")
    @Severity(SeverityLevel.NORMAL)
    @Description("Muestra mensaje cuando el carrito está vacío")
    public void TC_Order_02_emptyCart() {

        orderPage.goToCart();

        Assert.assertTrue(
                orderPage.isCartEmpty(),
                "El carrito debería estar vacío"
        );
    }

    // Checkout sin login
    @Test
    @Story("Checkout sin sesión")
    @Severity(SeverityLevel.NORMAL)
    @Description("Redirige a login si no hay sesión")
    public void TC_Order_03_checkoutWithoutLogin() {

        orderPage.addProductToCart();
        orderPage.goToCart();
        orderPage.goToCheckout();

        Assert.assertTrue(
                loginPage.isLoginPageLoaded(),
                "Debe pedir iniciar sesión"
        );
    }

    // Orden sin datos
    @Test
    @Story("Campos faltantes")
    @Severity(SeverityLevel.NORMAL)
    @Description("No permite completar la orden sin datos")
    public void TC_Order_04_missingData() {

        loginPage.openLogin();
        loginPage.login("rocke@gmail.com", ".Temporal6");

        orderPage.addProductToCart();
        orderPage.goToCart();
        orderPage.goToCheckout();

        orderPage.completeOrder();

        Assert.assertFalse(
                orderPage.isOrderSuccessful(),
                "No debería completar la orden"
        );
    }
}