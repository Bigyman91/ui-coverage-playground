package ru.negorkin.playground.conduit.pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import ru.negorkin.uicoverage.selenide.annotation.Page;
import ru.negorkin.uicoverage.selenide.annotation.UiElement;

import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;
import static com.codeborne.selenide.Selenide.$x;

/** The same component renders "/" and "/tag/{tag}". */
@Page(url = "/", aliases = {"/tag/{tag}"})
public class HomePage {

    @UiElement(name = "Banner")
    public SelenideElement banner = $(".home-page .banner");

    @UiElement(name = "Your Feed tab")
    public SelenideElement yourFeedTab = $x("//div[@class='feed-toggle']//a[contains(.,'Your Feed')]");

    @UiElement(name = "Global Feed tab")
    public SelenideElement globalFeedTab = $(".feed-toggle").$(byText("Global Feed"));

    @UiElement(name = "Active tag tab")
    public SelenideElement tagTab = $x("//div[@class='feed-toggle']//a[i[contains(@class,'ion-pound')]]");

    @UiElement(name = "Popular tags")
    public ElementsCollection popularTags = $$(".sidebar .tag-list a");

    @UiElement(name = "No tags message")
    public SelenideElement noTags = $(".sidebar").$(byText("No tags are here... yet."));
}
