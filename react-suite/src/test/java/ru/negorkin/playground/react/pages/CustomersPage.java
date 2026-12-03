package ru.negorkin.playground.react.pages;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;
import static com.codeborne.selenide.Selenide.$x;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import ru.negorkin.uicoverage.selenide.annotation.Page;
import ru.negorkin.uicoverage.selenide.annotation.UiElement;

/** Customers list: a data table with selectable rows, search, filters, saved queries. */
@Page(url = "/customers")
public class CustomersPage {

    private final SelenideElement list = $(".RaList-main");

    @UiElement(name = "Search")
    public final SelenideElement search = $("input[name=q]");

    @UiElement(name = "Rows")
    public final ElementsCollection rows = list.$$("table tbody tr");

    @UiElement(name = "Add filter")
    public final SelenideElement filterButton = $x("//button[contains(., 'Filters') or @aria-label='Add filter']");

    @UiElement(name = "Filter menu item")
    public final SelenideElement filterMenuItem = $("[role=menu] [role=menuitem]");

    @UiElement(name = "Save current query")
    public final SelenideElement saveQueryMenuItem = $x("//li[contains(., 'Save current query')]");

    @UiElement(name = "Remove saved query")
    public final SelenideElement removeQueryMenuItem = $x("//li[contains(., 'Remove saved query')]");

    @UiElement(name = "Create")
    public final SelenideElement createButton = $("a[href='/customers/create']");

    @UiElement(name = "Columns")
    public final SelenideElement columnsButton = $x("//button[normalize-space()='Columns']");

    @UiElement(name = "Export")
    public final SelenideElement exportButton = $("button[aria-label=Export]");

    @UiElement(name = "Pagination: page 2")
    public final SelenideElement page2 = $("button[aria-label='Go to page 2']");

    @UiElement(name = "Pagination: next page")
    public final SelenideElement nextPage = $("button[aria-label='Go to next page']");

    @UiElement(name = "Pagination: previous page")
    public final SelenideElement previousPage = $("button[aria-label='Go to previous page']");

    @UiElement(name = "Pagination page")
    public final ElementsCollection paginationPages = $$("button[aria-label^='Go to page ']");

    /** "Save current query as" — MUI Dialog rendered into a portal, absent from the DOM until opened. */
    @UiElement(name = "Save query dialog")
    public final SaveQueryDialog saveQueryDialog = new SaveQueryDialog();
}
