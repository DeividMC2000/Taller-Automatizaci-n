package com.davidmejia.calidadautomatizacion.stepdefinitions;

import com.davidmejia.calidadautomatizacion.questions.CartCount;
import com.davidmejia.calidadautomatizacion.tasks.AddToCart;
import com.davidmejia.calidadautomatizacion.tasks.RemoveFromCart;
import com.davidmejia.calidadautomatizacion.ui.InventoryPage;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.ensure.Ensure;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.containsText;
import net.serenitybdd.screenplay.waits.WaitUntil;

public class CartStepDefinitions {

    @When("he adds the product {string} to the cart")
    public void addProduct(String product) {
        OnStage.theActorInTheSpotlight()
                .attemptsTo(AddToCart.product(product));
    }

    @When("he removes the product {string} from the cart")
    public void removeProduct(String product) {
        OnStage.theActorInTheSpotlight()
                .attemptsTo(RemoveFromCart.product(product));
    }

    @Then("the cart should show {int} items")
    public void shouldShowCartItems(int expectedCount) {
        OnStage.theActorInTheSpotlight()
                .attemptsTo(
                    WaitUntil.the(
                        InventoryPage.CART_BADGE,
                        containsText(String.valueOf(expectedCount))
                    ).forNoMoreThan(5).seconds(),
                        Ensure.that(CartCount.value()).isEqualTo(expectedCount)
                );
    }


}
