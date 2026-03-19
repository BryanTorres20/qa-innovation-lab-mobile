package com.nttdata.screens;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.pagefactory.AndroidFindBy;
import net.serenitybdd.core.pages.PageObject;
import org.junit.Assert;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class SauceProductPage extends PageObject {
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/noTV")
    private WebElement cantidadProduct;

    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/plusIV")
    private WebElement incrementarButton;

    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/cartBt")
    private WebElement anadirCarritoButton;

    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/cartIV")
    private WebElement carritoButton;

    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/productTV")
    private WebElement nombreProduct;


    public void ingresarUnidades(int unidades) {
        WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(10));

        getDriver().findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector().scrollable(true))"
                + ".scrollIntoView(new UiSelector().resourceId("
                + "\"com.saucelabs.mydemoapp.android:id/cartBt\"))"));

        wait.until(ExpectedConditions.visibilityOf(cantidadProduct));

        if(!(Integer.parseInt(cantidadProduct.getText()) == unidades)) {
            wait.until(ExpectedConditions.visibilityOf(incrementarButton));
            for (int i = 1; i < unidades; i++) {
                incrementarButton.click();
            }
        }

        Assert.assertEquals("La cantidad no es correcta", unidades, Integer.parseInt(cantidadProduct.getText()));
    }

    public void clickEnAnadirCarrito(){
        WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(anadirCarritoButton));
        anadirCarritoButton.click();
    }

    public void clickEnCarrito() {
        WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(carritoButton));
        carritoButton.click();
    }

}
