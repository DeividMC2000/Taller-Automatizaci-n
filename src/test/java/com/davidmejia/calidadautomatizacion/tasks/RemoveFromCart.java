package com.davidmejia.calidadautomatizacion.tasks;

import com.davidmejia.calidadautomatizacion.ui.InventoryPage;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;

public class RemoveFromCart {
    public static Performable product(String name) {
        return Task.where("{0} removes " + name,
                Click.on(InventoryPage.REMOVE_BUTTON(name))
        );
    }
}



