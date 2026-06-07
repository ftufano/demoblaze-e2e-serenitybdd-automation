package org.example.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Scroll;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.example.ui.DemoBlazeUI;
import org.openqa.selenium.support.ui.ExpectedConditions;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isClickable;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class AddProductToCart implements Task {
    private final String productName;

    public AddProductToCart(String productName) {
        this.productName = productName;
    }

    public static AddProductToCart withName(String productName) {
        return instrumented(AddProductToCart.class, productName);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(DemoBlazeUI.productLink(productName), isVisible()).forNoMoreThan(10).seconds(),
                Scroll.to(DemoBlazeUI.productLink(productName)),
                Click.on(DemoBlazeUI.productLink(productName)),
                WaitUntil.the(DemoBlazeUI.ADD_TO_CART_BUTTON, isClickable()).forNoMoreThan(10).seconds(),
                Click.on(DemoBlazeUI.ADD_TO_CART_BUTTON),
                AcceptAlert.now()
        );
    }
}

