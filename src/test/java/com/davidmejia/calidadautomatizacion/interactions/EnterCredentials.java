package com.davidmejia.calidadautomatizacion.interactions;

import com.davidmejia.calidadautomatizacion.ui.LoginPage;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.actions.Enter;

public class EnterCredentials implements Interaction {

    private final String username;
    private final String password;

    private EnterCredentials(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public static Performable of(String user, String pass) {
        return new EnterCredentials(user, pass);
    }

    @Override @Step("{0} escribe sus credenciales")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Enter.theValue(username).into(LoginPage.USERNAME),
                Enter.theValue(password).into(LoginPage.PASSWORD)
        );
    }
}
