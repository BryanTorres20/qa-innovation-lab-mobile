package com.nttdata.stepsdefinitions;

import com.nttdata.steps.SauceLabsStep;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.annotations.Steps;

public class SauceLabsStepDef {

    @Steps
    SauceLabsStep sauceLabsStep;

    @Given("estoy en la aplicación de SauceLabs")
    public void estoyEnLaAplicaciónDeSauceLabs() {
        sauceLabsStep.estoyEnLaAplicaciónDeSauceLabs();
    }

    @And("valido que carguen correctamente los productos en la galeria")
    public void validoQueCarguenCorrectamenteLosProductosEnLaGaleria() {
        sauceLabsStep.validoQueCarguenCorrectamenteLosProductosEnLaGaleria();
    }

    @When("agrego {int} del siguiente producto {string}")
    public void agregoDelSiguienteProducto(int unidades, String producto) {
        sauceLabsStep.agregoDelSiguienteProducto(producto, unidades);
    }

    @Then("valido el carrito de compra actualice correctamente")
    public void validoElCarritoDeCompraActualiceCorrectamente() {
        sauceLabsStep.validoElCarritoDeCompraActualiceCorrectamente();
    }
}
