package stepDefinitions;

import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;
import driver.SeleniumWebDriver;
import net.thucydides.core.annotations.Steps;
import pegesObjects.GooglePages;
import steps.GoogleSteps;

public class GoogleStepDefinitions {
    @Steps
    GoogleSteps steps = new GoogleSteps();

    GooglePages pages = new GooglePages();
    
    @Given("^que necesito ingresar a dekosas$")
    public void queNecesitoIngresarADekosas() {
         SeleniumWebDriver.chrome("https://dekosas.com/co/");
    }
    @When("^me encuentro en el buscador de dekosas$")
    public void meEncuentroEnElBuscadorDeDekosas() {
         steps.busqueda();
    }
    @Then("^busco la palabra y doy enter$")
    public void buscoLaPalabraYDoyEnter() {
        SeleniumWebDriver.driver.quit();
    }
}
