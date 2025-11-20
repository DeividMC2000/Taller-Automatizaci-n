package com.davidmejia.calidadautomatizacion.tasks;

import com.davidmejia.calidadautomatizacion.interactions.EnterCredentials;
import com.davidmejia.calidadautomatizacion.ui.LoginPage;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;

public class Login {

    public static Performable withCredentials(String user, String pass) {
        return Task.where(
                EnterCredentials.of(user, pass),
                Click.on(LoginPage.LOGIN_BUTTON)
        );
    }
}
