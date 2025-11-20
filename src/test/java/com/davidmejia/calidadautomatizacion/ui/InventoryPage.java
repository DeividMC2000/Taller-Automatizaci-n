package com.davidmejia.calidadautomatizacion.ui;

import org.openqa.selenium.By;

import net.serenitybdd.screenplay.targets.Target;

public class InventoryPage {

    public static Target REMOVE_BUTTON(String productName) {
        String id = productName.toLowerCase().replace(" ", "-");
        return Target.the("Remove button for " + productName)
                .located(By.cssSelector("[data-test='remove-" + id + "']"));
    }

    public static Target ADD_BUTTON(String productName) {
        String id = productName.toLowerCase().replace(" ", "-");
        return Target.the("Add button for " + productName)
                .located(By.cssSelector("[data-test='add-to-cart-" + id + "']"));
    }

    public static final Target CART_BADGE =
            Target.the("cart badge")
                    .located(By.className("shopping_cart_badge"));

    public static final Target TITLE =
            Target.the("título Inventario")
                    .located(By.cssSelector(".title"));

}
