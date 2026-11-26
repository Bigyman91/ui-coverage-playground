package ru.negorkin.playground.conduit.pages;

import com.codeborne.selenide.SelenideElement;
import ru.negorkin.uicoverage.selenide.annotation.Page;
import ru.negorkin.uicoverage.selenide.annotation.UiElement;

import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.$;

@Page(url = "/profile/{username}")
public class ProfilePage {

    @UiElement(name = "Avatar")
    public SelenideElement avatar = $(".user-info .user-img");

    @UiElement(name = "Username")
    public SelenideElement username = $(".user-info h4");

    @UiElement(name = "Bio")
    public SelenideElement bio = $(".user-info p");

    @UiElement(name = "Follow button")
    public SelenideElement follow = $(".user-info app-follow-button button");

    @UiElement(name = "Edit profile settings")
    public SelenideElement editSettings = $(".user-info a[href='/settings']");

    @UiElement(name = "My Posts tab")
    public SelenideElement myPostsTab = $(".articles-toggle").$(byText("My Posts"));

    @UiElement(name = "Favorited Posts tab")
    public SelenideElement favoritedTab = $(".articles-toggle a[href$='/favorites']");
}
