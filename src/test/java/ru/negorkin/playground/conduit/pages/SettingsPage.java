package ru.negorkin.playground.conduit.pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import ru.negorkin.uicoverage.selenide.annotation.Page;
import ru.negorkin.uicoverage.selenide.annotation.UiElement;

import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;

@Page(url = "/settings")
public class SettingsPage {

    @UiElement(name = "Picture URL input")
    public SelenideElement image = $("[name=image]");

    @UiElement(name = "Username input")
    public SelenideElement username = $(".settings-page [name=username]");

    @UiElement(name = "Bio textarea")
    public SelenideElement bio = $("textarea[name=bio]");

    @UiElement(name = "Email input")
    public SelenideElement email = $(".settings-page input[type=email]");

    @UiElement(name = "New password input")
    public SelenideElement password = $("[placeholder='New Password']");

    @UiElement(name = "Update button")
    public SelenideElement update = $(byText("Update Settings"));

    @UiElement(name = "Logout button")
    public SelenideElement logout = $("button.btn-outline-danger");

    @UiElement(name = "Error messages")
    public ElementsCollection errors = $$(".error-messages li");
}
