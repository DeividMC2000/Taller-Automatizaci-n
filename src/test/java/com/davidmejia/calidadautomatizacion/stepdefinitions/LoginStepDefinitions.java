package com.davidmejia.calidadautomatizacion.stepdefinitions;

import com.davidmejia.calidadautomatizacion.questions.HomePage;
import com.davidmejia.calidadautomatizacion.questions.LoginError;
import com.davidmejia.calidadautomatizacion.tasks.Login;
import com.davidmejia.calidadautomatizacion.ui.LoginPage;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import net.serenitybdd.screenplay.ensure.Ensure;

public class LoginStepDefinitions {

    @Before
    public void setTheStage() {
        OnStage.setTheStage(new OnlineCast());
    }

    @Given("{word} opens the web app")
    public void openApp(String actorName) {
        OnStage.theActorCalled(actorName)
                .wasAbleTo(Open.url(LoginPage.URL));
    }

    @When("he logs in with username {string} and password {string}")
    public void login(String user, String pass) {
        OnStage.theActorInTheSpotlight()
                .attemptsTo(Login.withCredentials(user, pass));
    }

    @Then("he should see the products inventory")
    public void shouldSeeInventory() {
        OnStage.theActorInTheSpotlight()
                .attemptsTo(Ensure.that(HomePage.titleIsVisible()).isTrue());
    }

    @Then("the error message {string} should be displayed")
    public void shouldSeeError(String expected) {
        OnStage.theActorInTheSpotlight()
                .attemptsTo(
                        Ensure.that(LoginError.message()).contains(expected)
                );
    }
}
