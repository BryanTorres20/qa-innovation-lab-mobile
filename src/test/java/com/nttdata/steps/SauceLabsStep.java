package com.nttdata.steps;

import com.nttdata.screens.SauceCarritoPage;
import com.nttdata.screens.SauceCatalogoPage;
import com.nttdata.screens.SauceProductPage;
import org.junit.Assert;

public class SauceLabsStep{

    SauceCatalogoPage sauceCatalogoPage;
    SauceProductPage sauceProductPage;
    SauceCarritoPage sauceCarritoPage;

    private int cantidadFinalProducto;
    private String nombreFinalProducto;

    public void estoyEnLaAplicaciónDeSauceLabs() {
        Assert.assertTrue("No se encuentra en la app", sauceCatalogoPage.verificarPagina());
    }

    public void validoQueCarguenCorrectamenteLosProductosEnLaGaleria() {
        Assert.assertTrue("No se encuentra los productos seleccionados", sauceCatalogoPage.verificarGaleria());
    }

    public void agregoDelSiguienteProducto(String producto, int unidades) {
        sauceCatalogoPage.buscoProducto(producto);
        sauceProductPage.ingresarUnidades(unidades);
        nombreFinalProducto = producto;
        cantidadFinalProducto = unidades;
        sauceProductPage.clickEnAnadirCarrito();
    }

    public void validoElCarritoDeCompraActualiceCorrectamente() {
        sauceProductPage.clickEnCarrito();
        sauceCarritoPage.validarProducto(nombreFinalProducto, cantidadFinalProducto);
    }
}
