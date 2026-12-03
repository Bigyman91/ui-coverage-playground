package ru.negorkin.playground.react.pages;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$x;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import ru.negorkin.uicoverage.selenide.annotation.Page;
import ru.negorkin.uicoverage.selenide.annotation.UiElement;

/** Reviews list: clicking a row opens the edit form in a persistent drawer on the same route (/reviews/{id}). */
@Page(url = "/reviews", aliases = {"/reviews/{id}"})
public class ReviewsPage {

    private final SelenideElement list = $(".RaList-main");

    @UiElement(name = "Search")
    public final SelenideElement search = list.$("input[name=q]");

    @UiElement(name = "Rows")
    public final ElementsCollection rows = list.$$("table tbody tr");

    @UiElement(name = "Status filter")
    public final SelenideElement statusFilter = $x("//button[contains(., 'Status') or contains(., 'status')]");

    @UiElement(name = "Add filter")
    public final SelenideElement addFilter = $("button[aria-label='Add filter']");

    @UiElement(name = "Save current query")
    public final SelenideElement saveQueryMenuItem = $x("//li[contains(., 'Save current query')]");


    @UiElement(name = "Save query dialog")
    public final SaveQueryDialog saveQueryDialog = new SaveQueryDialog();

    @UiElement(name = "Create")
    public final SelenideElement createButton = $("a[href='/reviews/create']");

    @UiElement(name = "Columns")
    public final SelenideElement columnsButton = $x("//button[normalize-space()='Columns']");

    @UiElement(name = "Export")
    public final SelenideElement exportButton = $("button[aria-label=Export]");

    @UiElement(name = "Drawer")
    public final SelenideElement drawer = $(".MuiDrawer-paperAnchorRight");

    @UiElement(name = "Drawer: close")
    public final SelenideElement drawerClose = drawer.$("button");

    @UiElement(name = "Drawer: comment")
    public final SelenideElement drawerComment = drawer.$("textarea[name=comment]");

    @UiElement(name = "Drawer: accept")
    public final SelenideElement drawerAccept = $x("//div[contains(@class,'MuiDrawer-paperAnchorRight')]//button[normalize-space()='Accept']");

    @UiElement(name = "Drawer: reject")
    public final SelenideElement drawerReject = $x("//div[contains(@class,'MuiDrawer-paperAnchorRight')]//button[normalize-space()='Reject']");

    @UiElement(name = "Bulk actions toolbar")
    public final SelenideElement bulkToolbar = $(".RaBulkActionsToolbar-toolbar");

    @UiElement(name = "Bulk accept")
    public final SelenideElement bulkAccept = bulkToolbar.$x(".//button[contains(., 'Accept')]");

    @UiElement(name = "Bulk reject")
    public final SelenideElement bulkReject = bulkToolbar.$x(".//button[contains(., 'Reject')]");

    @UiElement(name = "Bulk delete")
    public final SelenideElement bulkDelete = bulkToolbar.$x(".//button[contains(., 'Delete')]");
}
