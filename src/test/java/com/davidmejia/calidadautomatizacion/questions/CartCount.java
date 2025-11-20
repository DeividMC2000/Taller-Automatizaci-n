package com.davidmejia.calidadautomatizacion.questions;

import com.davidmejia.calidadautomatizacion.ui.InventoryPage;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

public class CartCount implements Question<Integer> {

    @Override
    public Integer answeredBy(Actor actor) {
        if (!InventoryPage.CART_BADGE.resolveFor(actor).isVisible()) {
            return 0;
        }
        return Integer.valueOf(InventoryPage.CART_BADGE.resolveFor(actor).getText());
    }

    public static CartCount value() {
        return new CartCount();
    }
}
