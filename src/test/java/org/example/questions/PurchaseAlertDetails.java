package org.example.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.example.models.ClientData;
import org.example.ui.DemoBlazeUI;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class PurchaseAlertDetails implements Question<Boolean> {

    private final ClientData expectedData;

    public PurchaseAlertDetails(ClientData expectedData) {
        this.expectedData = expectedData;
    }

    public static PurchaseAlertDetails matchesExpected(ClientData expectedData) {
        return new PurchaseAlertDetails(expectedData);
    }

    @Override
    public Boolean answeredBy(Actor actor) {
        actor.attemptsTo(
                WaitUntil.the(DemoBlazeUI.SUCCESS_MESSAGE_P, isVisible()).forNoMoreThan(10).seconds()
        );
        String successText = Text.of(DemoBlazeUI.SUCCESS_MESSAGE_P).answeredBy(actor);

        return successText.contains("Name: " + expectedData.getName()) &&
               successText.contains("Card Number: " + expectedData.getCard());
    }
}

