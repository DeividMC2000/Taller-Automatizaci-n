package com.davidmejia.calidadautomatizacion.questions;

import com.davidmejia.calidadautomatizacion.ui.InventoryPage;

import net.serenitybdd.screenplay.Question;

public class HomePage {
    public static Question<Boolean> titleIsVisible() {
        return actor -> InventoryPage.TITLE.resolveFor(actor).isVisible();
    }
}
