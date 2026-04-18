package com.store.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class OrderPage extends BasePage {

    public OrderPage(WebDriver driver) {
        super(driver);
    }


    // LOCATORS


    private By addToCartButton = By.xpath("//button[contains(text(),'Add to cart') or contains(text(),'Agregar')]");
    private By cartButton = By.xpath("//a[contains(@href,'cart') or contains(text(),'Cart')]");
    private By checkoutButton = By.xpath("//button[contains(text(),'Checkout') or contains(text(),'Pagar')]");
    private By placeOrderButton = By.xpath("//button[contains(text(),'Place Order') or contains(text(),'Confirm')]");
    private By successMessage = By.xpath("//*[contains(text(),'Thank you') or contains(text(),'Orden completada')]");
    private By emptyCartMessage = By.xpath("//*[contains(text(),'cart is empty') or contains(text(),'carrito vacío')]");


    // ACTIONS


    @Step("Agregar producto al carrito")
    public void addProductToCart() {
        click(addToCartButton);
    }

    @Step("Ir al carrito de compras")
    public void goToCart() {
        click(cartButton);
    }

    @Step("Proceder al checkout")
    public void goToCheckout() {
        click(checkoutButton);
    }

    @Step("Confirmar y finalizar la orden")
    public void completeOrder() {
        click(placeOrderButton);
    }


    // VALIDATIONS


    @Step("Validar que la orden fue completada exitosamente")
    public boolean isOrderSuccessful() {
        return isDisplayed(successMessage);
    }

    @Step("Validar que el carrito está vacío")
    public boolean isCartEmpty() {
        return isDisplayed(emptyCartMessage);
    }
}