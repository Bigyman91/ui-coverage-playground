package ru.negorkin.playground.conduit.pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import ru.negorkin.uicoverage.selenide.annotation.UiElement;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;

/** Shared by sign in and sign up: one Angular component, two routes. */
public abstract class AuthForm {

    @UiElement(name = "Form title")
    public SelenideElement title = $(".auth-page h1");

    @UiElement(name = "Email input")
    public SelenideElement email = $("input[name=email]");

    @UiElement(name = "Password input")
    public SelenideElement password = $("[name=password]");

    @UiElement(name = "Submit button", states = {"disabled", "enabled"})
    public SelenideElement submit = $(".auth-page button[type=submit]");

    @UiElement(name = "Error messages")
    public ElementsCollection errors = $$(".error-messages li");
}
