package org.example.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.example.models.ClientData;
import org.example.ui.DemoBlazeUI;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isClickable;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class PlaceOrderSequence implements Task {

    private final ClientData clientData;

    public PlaceOrderSequence(ClientData clientData) {
        this.clientData = clientData;
    }

    public static PlaceOrderSequence withData(ClientData clientData) {
        return instrumented(PlaceOrderSequence.class, clientData);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(DemoBlazeUI.PLACE_ORDER_BUTTON, isClickable()).forNoMoreThan(10).seconds(),
                Click.on(DemoBlazeUI.PLACE_ORDER_BUTTON),
                WaitUntil.the(DemoBlazeUI.NAME_INPUT, isVisible()).forNoMoreThan(10).seconds(),
                Enter.theValue(clientData.getName()).into(DemoBlazeUI.NAME_INPUT),
                Enter.theValue(clientData.getCountry()).into(DemoBlazeUI.COUNTRY_INPUT),
                Enter.theValue(clientData.getCity()).into(DemoBlazeUI.CITY_INPUT),
                Enter.theValue(clientData.getCard()).into(DemoBlazeUI.CREDIT_CARD_INPUT),
                Enter.theValue(clientData.getMonth()).into(DemoBlazeUI.MONTH_INPUT),
                Enter.theValue(clientData.getYear()).into(DemoBlazeUI.YEAR_INPUT),
                Click.on(DemoBlazeUI.PURCHASE_BUTTON)
        );
    }
}

