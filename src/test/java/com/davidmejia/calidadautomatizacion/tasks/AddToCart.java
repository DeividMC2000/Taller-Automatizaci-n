package com.davidmejia.calidadautomatizacion.tasks;

import com.davidmejia.calidadautomatizacion.ui.InventoryPage;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;

public class AddToCart {
    public static Performable product(String name) {
        return Task.where("{0} adds " + name,
                Click.on(InventoryPage.ADD_BUTTON(name))
        );
    }
}
