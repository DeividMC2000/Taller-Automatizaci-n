package com.davidmejia.calidadautomatizacion.questions;

import com.davidmejia.calidadautomatizacion.ui.LoginPage;

import net.serenitybdd.screenplay.Question;

public class LoginError {
    public static Question<String> message() {
        return actor -> LoginPage.ERROR_MESSAGE.resolveFor(actor).getText();
    }
}