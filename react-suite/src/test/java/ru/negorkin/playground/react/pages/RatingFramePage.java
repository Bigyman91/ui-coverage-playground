package ru.negorkin.playground.react.pages;

import static com.codeborne.selenide.Selenide.$;

import com.codeborne.selenide.SelenideElement;
import ru.negorkin.uicoverage.selenide.annotation.Page;
import ru.negorkin.uicoverage.selenide.annotation.UiElement;

/** iframe with its own url — a page of its own for the coverage report. */
@Page(url = "/payment.html")
public class RatingFramePage {

    @UiElement(name = "Comment")
    public final SelenideElement comment = $("#comment");

    @UiElement(name = "Submit")
    public final SelenideElement submit = $("#submit");

    @UiElement(name = "Result")
    public final SelenideElement result = $("#result");
}
