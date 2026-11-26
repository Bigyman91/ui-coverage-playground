package ru.negorkin.playground.conduit.pages;

import com.codeborne.selenide.SelenideElement;
import ru.negorkin.uicoverage.selenide.annotation.Page;
import ru.negorkin.uicoverage.selenide.annotation.UiElement;

import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.$;

@Page(url = "/register")
public class RegisterPage extends AuthForm {

    @UiElement(name = "Username input")
    public SelenideElement username = $("input[formcontrolname=username]");

    @UiElement(name = "Have an account link")
    public SelenideElement haveAccount = $(byText("Have an account?"));

    public void register(String username, String email, String password) {
        this.username.setValue(username);
        this.email.setValue(email);
        this.password.setValue(password);
        submit.click();
    }
}
