package ru.negorkin.playground.react.pages;

import static com.codeborne.selenide.Selenide.$;

import com.codeborne.selenide.SelenideElement;
import ru.negorkin.uicoverage.selenide.annotation.Page;
import ru.negorkin.uicoverage.selenide.annotation.UiElement;

/** iframe without its own url (srcdoc): the report keys it as {@code parent::frame selector}. */
@Page(url = "/lab.html::#card-frame")
public class CardFramePage {

    @UiElement(name = "Card number")
    public final SelenideElement cardNumber = $("#card-number");

    @UiElement(name = "Pay")
    public final SelenideElement pay = $("#pay");

    @UiElement(name = "Pay result")
    public final SelenideElement payResult = $("#pay-result");
}
