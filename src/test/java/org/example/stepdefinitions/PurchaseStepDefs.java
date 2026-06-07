package org.example.stepdefinitions;

import com.fasterxml.jackson.databind.ObjectMapper;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import org.example.models.ClientData;
import org.example.tasks.AddProductToCart;
import org.example.tasks.NavigateTo;
import org.example.tasks.PlaceOrderSequence;
import org.example.questions.PurchaseAlertDetails;

import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Paths;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorCalled;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class PurchaseStepDefs {

    @Before
    public void setTheStage() {
        OnStage.setTheStage(new OnlineCast());
    }

    @Given("the {word} is on the home page")
    public void customer_is_on_the_home_page(String actorName) {
        theActorCalled(actorName).attemptsTo(NavigateTo.homePage());
    }

    @When("the customer adds first product {string} to the cart")
    public void the_customer_adds_first_product_to_the_cart(String product) {
        theActorInTheSpotlight().attemptsTo(AddProductToCart.withName(product));
    }

    @When("returns to the home page")
    public void returns_to_the_home_page() {
        theActorInTheSpotlight().attemptsTo(NavigateTo.homePageAgain());
    }

    @When("adds second product {string} to the cart")
    public void adds_second_product_to_the_cart(String product) {
        theActorInTheSpotlight().attemptsTo(AddProductToCart.withName(product));
    }

    @When("navigates to the cart")
    public void navigates_to_the_cart() {
        theActorInTheSpotlight().attemptsTo(NavigateTo.cart());
    }

    @When("places the order using data from {string}")
    public void places_the_order_using_data_from(String jsonFileName) throws Exception {
        ClientData clientData = loadClientData(jsonFileName);
        theActorInTheSpotlight().attemptsTo(PlaceOrderSequence.withData(clientData));
    }

    @Then("the purchase success alert should display the correct details from {string}")
    public void the_purchase_success_alert_should_display_the_correct_details_from(String jsonFileName) throws Exception {
        ClientData clientData = loadClientData(jsonFileName);
        theActorInTheSpotlight().should(
                seeThat(PurchaseAlertDetails.matchesExpected(clientData))
        );
    }

    private ClientData loadClientData(String fileName) throws Exception {
        ObjectMapper mapper = new ObjectMapper();
        return mapper.readValue(
            Paths.get("src/test/resources/data/" + fileName).toFile(),
            ClientData.class
        );
    }
}

