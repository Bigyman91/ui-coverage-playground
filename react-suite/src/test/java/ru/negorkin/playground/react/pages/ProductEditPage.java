package ru.negorkin.playground.react.pages;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$x;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import ru.negorkin.uicoverage.selenide.annotation.Page;
import ru.negorkin.uicoverage.selenide.annotation.UiElement;

/** Tabbed product form: tabs are links (/products/create/details), so the url changes with the tab. */
@Page(url = "/products/create")
public class ProductEditPage {

    private final SelenideElement form = $("form");

    @UiElement(name = "Tab: Image")
    public final SelenideElement imageTab = $x("//a[@role='tab' and normalize-space()='Image']");

    @UiElement(name = "Tab: Details")
    public final SelenideElement detailsTab = $x("//a[@role='tab' and normalize-space()='Details']");

    @UiElement(name = "Tab: Description")
    public final SelenideElement descriptionTab = $x("//a[@role='tab' and normalize-space()='Description']");

    @UiElement(name = "Tab: Reviews")
    public final SelenideElement reviewsTab = $x("//a[@role='tab' and normalize-space()='Reviews']");

    @UiElement(name = "Image url")
    public final SelenideElement image = form.$("input[name=image]");

    @UiElement(name = "Thumbnail url")
    public final SelenideElement thumbnail = form.$("input[name=thumbnail]");

    @UiElement(name = "Reference")
    public final SelenideElement reference = form.$("input[name=reference]");

    @UiElement(name = "Width")
    public final SelenideElement width = form.$("input[name=width]");

    @UiElement(name = "Price")
    public final SelenideElement price = form.$("input[name=price]");

    @UiElement(name = "Stock")
    public final SelenideElement stock = form.$("input[name=stock]");

    @UiElement(name = "Save", states = {"disabled", "enabled"})
    public final SelenideElement save = form.$("button[type=submit]");

    @UiElement(name = "Tabs")
    public final ElementsCollection tabs = $$tabs();

    private static ElementsCollection $$tabs() {
        return com.codeborne.selenide.Selenide.$$("a[role=tab]");
    }
}
