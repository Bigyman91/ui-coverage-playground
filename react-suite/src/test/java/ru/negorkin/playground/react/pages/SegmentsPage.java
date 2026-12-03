package ru.negorkin.playground.react.pages;

import static com.codeborne.selenide.Selenide.$$;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import ru.negorkin.uicoverage.selenide.annotation.Page;
import ru.negorkin.uicoverage.selenide.annotation.UiElement;

/** Segments: a custom page (not a react-admin List) — a plain MUI table of segments. */
@Page(url = "/segments")
public class SegmentsPage {

    private final ElementsCollection rows = $$("table tbody tr");

    @UiElement(name = "Segments")
    public final ElementsCollection segments = rows;

    @UiElement(name = "Segment name")
    public final SelenideElement firstName = rows.first().$("td");

    @UiElement(name = "Customer links")
    public final ElementsCollection customerLinks = $$("a[href*='/customers?filter']");
}
