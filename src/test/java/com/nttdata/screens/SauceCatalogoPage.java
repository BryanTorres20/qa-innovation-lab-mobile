package com.nttdata.screens;

import io.appium.java_client.pagefactory.AndroidFindBy;
import net.serenitybdd.core.pages.PageObject;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class SauceCatalogoPage extends PageObject {

    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/mTvTitle")
    private WebElement logoApp;

    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/productRV")
    private WebElement catalogoViewGroup;

    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/productTV")
    private WebElement productoTitle;

    public boolean verificarPagina() {
        WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(logoApp));
        return logoApp.isDisplayed();
    }

    public boolean verificarGaleria() {
        WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(catalogoViewGroup));
        List<WebElement> productos = catalogoViewGroup.findElements(By.className("android.view.ViewGroup"));
        return catalogoViewGroup.isDisplayed() && !productos.isEmpty();
    }

    public void buscoProducto(String producto) {
        List<WebElement> productos = catalogoViewGroup.findElements(By.className("android.view.ViewGroup"));
        boolean productoEncontrado = false;

        for (WebElement productoUni : productos) {
            List<WebElement> nombres = productoUni.findElements(By.id("com.saucelabs.mydemoapp.android:id/titleTV"));

            if(!nombres.isEmpty()){
                String nombreProducto = nombres.get(0).getText();
                if(nombreProducto.equals(producto)){
                    productoUni.click();
                    productoEncontrado = true;
                    break;
                }
            }
        }
        Assert.assertTrue("El producto no se encuentra en la galeria", productoEncontrado);

        try {
            WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(10));
            wait.until(ExpectedConditions.visibilityOf(productoTitle));
        } catch (Exception e) {
            Assert.fail("La app se cerró al seleccionar el producto");
        }
    }
}
