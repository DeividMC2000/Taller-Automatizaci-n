package com.davidmejia.calidadautomatizacion.ui;

import org.openqa.selenium.By;

import net.serenitybdd.screenplay.targets.Target;

public class LoginPage {
    public static final String URL = "https://www.saucedemo.com/";

    public static final Target USERNAME =
            Target.the("campo usuario").located(By.id("user-name"));

    public static final Target PASSWORD =
            Target.the("campo contraseña").located(By.id("password"));

    public static final Target LOGIN_BUTTON =
            Target.the("botón login").located(By.id("login-button"));

    public static final Target ERROR_MESSAGE =
            Target.the("mensaje de error")
                    .located(By.cssSelector("h3[data-test='error']"));
}
