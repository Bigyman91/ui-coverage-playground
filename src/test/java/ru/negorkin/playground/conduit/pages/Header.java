package ru.negorkin.playground.conduit.pages;

import com.codeborne.selenide.SelenideElement;
import ru.negorkin.uicoverage.selenide.annotation.Fragment;
import ru.negorkin.uicoverage.selenide.annotation.UiElement;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$x;

/** Top navigation bar, on every page. */
@Fragment(of = "header")
public class Header {

    @UiElement(name = "Logo")
    public SelenideElement logo = $("a.navbar-brand");

    @UiElement(name = "Home link")
    public SelenideElement homeLink = $x("//nav//a[contains(@class,'nav-link') and normalize-space()='Home']");

    @UiElement(name = "Sign in link")
    public SelenideElement signInLink = $(".navbar").$("a[href='/login']");

    @UiElement(name = "Sign up link")
    public SelenideElement signUpLink = $(".nav-signup");

    @UiElement(name = "New article link")
    public SelenideElement newArticleLink = $(".navbar a[href='/editor']");

    @UiElement(name = "Settings link")
    public SelenideElement settingsLink = $(".navbar a[href='/settings']");

    @UiElement(name = "Profile link")
    public SelenideElement profileLink = $(".navbar a[href^='/profile/']");
}
