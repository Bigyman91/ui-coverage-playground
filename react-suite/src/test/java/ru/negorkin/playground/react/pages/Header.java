package ru.negorkin.playground.react.pages;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$x;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import ru.negorkin.uicoverage.selenide.annotation.Fragment;
import ru.negorkin.uicoverage.selenide.annotation.UiElement;

/** App bar and side menu: present on every page — a {@code @Fragment}, not a page. */
@Fragment(of = "header")
public class Header {

    @UiElement(name = "User menu")
    public final SelenideElement userMenu = $("button[aria-label=Profile]");

    @UiElement(name = "Refresh")
    public final SelenideElement refresh = $("button[aria-label=Refresh]");

    @UiElement(name = "Theme toggle")
    public final SelenideElement themeToggle = $("button[aria-label='Toggle light/dark mode']");

    @UiElement(name = "Logout")
    public final SelenideElement logout = $x("//li[normalize-space()='Logout']");

    @UiElement(name = "Sidebar toggle")
    public final SelenideElement sidebarToggle = $("button[aria-label='Close menu']");

    private final SelenideElement menu = $(".RaSidebar-paper");

    @UiElement(name = "Menu: Dashboard")
    public final SelenideElement dashboardLink = menu.$("a[href='/']");

    @UiElement(name = "Menu: Orders")
    public final SelenideElement ordersLink = menu.$("a[href='/orders']");

    @UiElement(name = "Menu: Products")
    public final SelenideElement productsLink = menu.$("a[href='/products']");

    @UiElement(name = "Menu: Customers")
    public final SelenideElement customersLink = menu.$("a[href='/customers']");

    @UiElement(name = "Menu: Segments")
    public final SelenideElement segmentsLink = menu.$("a[href='/segments']");

    @UiElement(name = "Menu: Reviews")
    public final SelenideElement reviewsLink = menu.$("a[href='/reviews']");

    @UiElement(name = "Menu links")
    public final ElementsCollection menuLinks = menu.$$("a[href]");
}
