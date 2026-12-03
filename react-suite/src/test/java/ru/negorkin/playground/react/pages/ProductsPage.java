package ru.negorkin.playground.react.pages;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;
import static com.codeborne.selenide.Selenide.$x;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import ru.negorkin.uicoverage.selenide.annotation.Page;
import ru.negorkin.uicoverage.selenide.annotation.UiElement;

/** Products list: a grid of posters (not a table), with the filter aside on the left. */
@Page(url = "/products")
public class ProductsPage {

    private final SelenideElement list = $(".RaList-main");

    @UiElement(name = "Create")
    public final SelenideElement createButton = $("a[href='/products/create']");

    @UiElement(name = "Posters")
    public final ElementsCollection posters = $$posters();

    private static ElementsCollection $$posters() {
        return com.codeborne.selenide.Selenide.$$("main a[href^='/products/'][href*='/products/']");
    }

    @UiElement(name = "Sort")
    public final SelenideElement sort = $x("//button[contains(., 'Sort by')]");

    @UiElement(name = "Export")
    public final SelenideElement exportButton = $("button[aria-label=Export]");

    @UiElement(name = "Filter: Best sellers")
    public final SelenideElement bestSellers = $x("//li[normalize-space()='Best sellers']");

    @UiElement(name = "Filter: Out of stock")
    public final SelenideElement outOfStock = $x("//li[normalize-space()='Out of stock']");

    @UiElement(name = "Filter: category Flowers")
    public final SelenideElement flowers = $x("//li[normalize-space()='Flowers']");

    @UiElement(name = "Pagination")
    public final ElementsCollection paginationPages = $$("button[aria-label^='Go to page ']");
}
