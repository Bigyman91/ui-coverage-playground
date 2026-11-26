package ru.negorkin.playground.conduit.pages;

import com.codeborne.selenide.SelenideElement;
import ru.negorkin.uicoverage.selenide.annotation.Page;
import ru.negorkin.uicoverage.selenide.annotation.UiElement;

import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.$;

@Page(url = "/login")
public class LoginPage extends AuthForm {

    @UiElement(name = "Need an account link")
    public SelenideElement needAccount = $(byText("Need an account?"));

    public void login(String email, String password) {
        this.email.setValue(email);
        this.password.setValue(password);
        submit.click();
    }
}
