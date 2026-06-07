package org.example.ui;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class DemoBlazeUI {
    public static final Target HOME_LINK = Target.the("Home link")
            .locatedBy("//a[contains(text(),'Home')]");

    public static final Target CART_LINK = Target.the("Cart link")
            .located(By.id("cartur"));

    public static Target productLink(String productName) {
        return Target.the("Product link for " + productName)
                .locatedBy("//a[text()='{0}']").of(productName);
    }

    public static final Target ADD_TO_CART_BUTTON = Target.the("Add to cart button")
            .locatedBy("//a[text()='Add to cart']");

    public static final Target PLACE_ORDER_BUTTON = Target.the("Place Order button")
            .locatedBy("//button[text()='Place Order']");

    // Checkout Form
    public static final Target NAME_INPUT = Target.the("Name input").located(By.id("name"));
    public static final Target COUNTRY_INPUT = Target.the("Country input").located(By.id("country"));
    public static final Target CITY_INPUT = Target.the("City input").located(By.id("city"));
    public static final Target CREDIT_CARD_INPUT = Target.the("Credit card input").located(By.id("card"));
    public static final Target MONTH_INPUT = Target.the("Month input").located(By.id("month"));
    public static final Target YEAR_INPUT = Target.the("Year input").located(By.id("year"));
    public static final Target PURCHASE_BUTTON = Target.the("Purchase button").locatedBy("//button[text()='Purchase']");

    // Success Alert
    public static final Target SUCCESS_MESSAGE_P = Target.the("Success alert message")
            .locatedBy("//p[contains(@class, 'lead text-muted')]");
    public static final Target OK_BUTTON = Target.the("OK button")
            .locatedBy("//button[text()='OK']");
}

