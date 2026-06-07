package org.example.tasks;

import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Open;
import org.example.ui.DemoBlazeUI;

public class NavigateTo {

    public static Task homePage() {
        return Task.where("{0} opens the home page",
                Open.url("https://www.demoblaze.com/")
        );
    }

    public static Task homePageAgain() {
        return Task.where("{0} clicks the home link",
                Click.on(DemoBlazeUI.HOME_LINK)
        );
    }

    public static Task cart() {
        return Task.where("{0} navigates to cart",
                Click.on(DemoBlazeUI.CART_LINK)
        );
    }
}

