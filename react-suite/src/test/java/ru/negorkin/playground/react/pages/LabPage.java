package ru.negorkin.playground.react.pages;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$x;

import com.codeborne.selenide.SelenideElement;
import ru.negorkin.uicoverage.selenide.annotation.Page;
import ru.negorkin.uicoverage.selenide.annotation.UiElement;

/** Hand-written harness page: plain form, dialogs, frames, shadow DOM (apps/react-lab/lab.html). */
@Page(url = "/lab.html")
public class LabPage {

    private final SelenideElement form = $("#form-block");

    @UiElement(name = "Email")
    public final SelenideElement email = form.$("#lab-email");

    @UiElement(name = "Subscribe", states = {"disabled", "enabled"})
    public final SelenideElement subscribe = form.$("#subscribe");

    @UiElement(name = "Ping")
    public final SelenideElement ping = form.$("#ping");

    @UiElement(name = "Open help")
    public final SelenideElement openHelp = $("#open-always");

    /** Always in the DOM, just hidden: unlike the MUI dialogs, it is visible to the DOM scan from the start. */
    @UiElement(name = "Help dialog")
    public final SelenideElement help = $("#help-dialog");

    @UiElement(name = "Help: inner action")
    public final SelenideElement helpInner = help.$("#help-inner");

    @UiElement(name = "Help: close")
    public final SelenideElement helpClose = help.$("#help-close");

    @UiElement(name = "Open outer dialog")
    public final SelenideElement openOuter = $("#open-nested");

    @UiElement(name = "Shadow rating widget")
    public final SelenideElement rating = $("#rating");

    @UiElement(name = "Shadow: star 3")
    public final SelenideElement shadowStar3 = $(com.codeborne.selenide.Selectors.shadowCss("[data-testid=star-3]", "#rating"));

    @UiElement(name = "Rating value")
    public final SelenideElement shadowRatingValue = $(com.codeborne.selenide.Selectors.shadowCss("#rating-value", "#rating"));
}
