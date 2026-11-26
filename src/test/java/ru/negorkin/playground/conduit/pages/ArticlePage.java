package ru.negorkin.playground.conduit.pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import ru.negorkin.uicoverage.selenide.annotation.Page;
import ru.negorkin.uicoverage.selenide.annotation.UiElement;

import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;

@Page(url = "/article/{slug}")
public class ArticlePage {

    @UiElement(name = "Article title")
    public SelenideElement title = $(".article-page .banner h1");

    @UiElement(name = "Author link")
    public SelenideElement author = $(".banner .article-meta .author");

    @UiElement(name = "Article body")
    public SelenideElement body = $(".article-content .col-md-12 > div");

    @UiElement(name = "Article tags")
    public ElementsCollection tags = $$(".article-content .tag-list li");

    @UiElement(name = "Edit article button")
    public SelenideElement edit = $(".banner a[href^='/editor/']");

    @UiElement(name = "Delete article button")
    public SelenideElement delete = $(".banner .btn-outline-danger");

    @UiElement(name = "Follow button")
    public SelenideElement follow = $(".banner app-follow-button button");

    @UiElement(name = "Favorite button")
    public SelenideElement favorite = $(".banner app-favorite-button button");

    @UiElement(name = "Favorites counter")
    public SelenideElement favoritesCount = $(".banner .counter");

    // the same actions repeated under the article body
    @UiElement(name = "Bottom favorite button")
    public SelenideElement bottomFavorite = $(".article-actions app-favorite-button button");

    @UiElement(name = "Bottom follow button")
    public SelenideElement bottomFollow = $(".article-actions app-follow-button button");

    @UiElement(name = "Comment input")
    public SelenideElement commentInput = $("textarea[placeholder='Write a comment...']");

    @UiElement(name = "Post comment button")
    public SelenideElement postComment = $(".comment-form button[type=submit]");

    @UiElement(name = "Comments")
    public ElementsCollection comments = $$(".card .card-text");

    @UiElement(name = "Comment authors")
    public ElementsCollection commentAuthors = $$(".card-footer a.comment-author:not(:has(img))");

    @UiElement(name = "Delete comment icons")
    public ElementsCollection deleteComment = $$(".mod-options .ion-trash-a");

    @UiElement(name = "Sign in to comment link")
    public SelenideElement signInToComment = $(".article-page").$(byText("Sign in"));
}
