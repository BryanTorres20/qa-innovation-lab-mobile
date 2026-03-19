package com.nttdata.screens;

import io.appium.java_client.pagefactory.AndroidFindBy;
import net.serenitybdd.core.pages.PageObject;
import org.junit.Assert;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class SauceCarritoPage extends PageObject {
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/titleTV")
    private WebElement nombreProducto;

    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/noTV")
    private WebElement cantidadProducto;


    public void validarProducto(String nombreFinalProducto, int cantidadFinalProducto) {
        WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(nombreProducto));
        Assert.assertEquals("El producto no es igual al mostrado", nombreProducto.getText(), nombreFinalProducto);

        wait.until(ExpectedConditions.visibilityOf(cantidadProducto));
        Assert.assertEquals("El precio no es igual al mostrado",Integer.parseInt(cantidadProducto.getText()), cantidadFinalProducto);
    }
}
