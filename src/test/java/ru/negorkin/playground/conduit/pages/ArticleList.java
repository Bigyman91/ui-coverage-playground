package ru.negorkin.playground.conduit.pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import ru.negorkin.uicoverage.selenide.annotation.Fragment;
import ru.negorkin.uicoverage.selenide.annotation.UiElement;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;

/** List of article previews with pagination: home feeds and profile tabs. */
@Fragment(of = "article-list")
public class ArticleList {

    @UiElement(name = "Article previews")
    public ElementsCollection previews = $$("app-article-preview");

    @UiElement(name = "Preview titles")
    public ElementsCollection titles = $$(".article-preview .preview-link h1");

    @UiElement(name = "Preview authors")
    public ElementsCollection authors = $$(".article-preview .author");

    @UiElement(name = "Favorite button")
    public ElementsCollection favoriteButtons = $$("app-article-preview app-favorite-button button");

    @UiElement(name = "Read more links")
    public ElementsCollection readMore = $$(".preview-link");

    @UiElement(name = "Page links")
    public ElementsCollection pageLinks = $$(".pagination .page-link");

    @UiElement(name = "Empty feed message")
    public SelenideElement emptyMessage = $(".empty-feed-message");

    public SelenideElement preview(String title) {
        return previews.findBy(text(title));
    }
}
