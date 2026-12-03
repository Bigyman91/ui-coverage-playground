package ru.negorkin.playground.react.pages;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$x;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import ru.negorkin.uicoverage.selenide.annotation.Page;
import ru.negorkin.uicoverage.selenide.annotation.UiElement;

/** Customer card: a plain form, url carries the id (/customers/606). */
@Page(url = "/customers/{id}")
public class CustomerEditPage {

    private final SelenideElement form = $("form");

    @UiElement(name = "First name")
    public final SelenideElement firstName = form.$("input[name=first_name]");

    @UiElement(name = "Last name")
    public final SelenideElement lastName = form.$("input[name=last_name]");

    @UiElement(name = "Email")
    public final SelenideElement email = form.$("input[name=email]");

    @UiElement(name = "Birthday")
    public final SelenideElement birthday = form.$("input[name=birthday]");

    @UiElement(name = "City")
    public final SelenideElement city = form.$("input[name=city]");

    @UiElement(name = "Zipcode")
    public final SelenideElement zipcode = form.$("input[name=zipcode]");

    @UiElement(name = "Show password")
    public final SelenideElement showPassword = form.$("button[aria-label='Show password']");

    @UiElement(name = "Save", states = {"disabled", "enabled"})
    public final SelenideElement save = form.$("button[type=submit]");

    @UiElement(name = "Delete")
    public final SelenideElement delete = form.$("button.ra-delete-button");

    @UiElement(name = "Inputs")
    public final ElementsCollection inputs = form.$$("input");

    /** Undoable delete: react-admin does not ask for confirmation, it shows a snackbar with Undo. */
    @UiElement(name = "Undo notification")
    public final SelenideElement undoNotification = $(".MuiSnackbar-root");

    @UiElement(name = "Notification close")
    public final SelenideElement notificationClose = $x("//div[contains(@class,'MuiSnackbar-root')]//button");
}
