package ru.negorkin.playground.conduit;

import org.testng.annotations.Test;
import ru.negorkin.playground.conduit.api.ConduitApi;
import ru.negorkin.playground.conduit.api.ConduitApi.Article;
import ru.negorkin.playground.conduit.api.ConduitApi.TestUser;
import ru.negorkin.playground.conduit.pages.ArticleList;
import ru.negorkin.playground.conduit.pages.ArticlePage;
import ru.negorkin.playground.conduit.pages.EditArticlePage;
import ru.negorkin.playground.conduit.pages.EditorPage;

import java.util.List;

import static com.codeborne.selenide.CollectionCondition.exactTexts;
import static com.codeborne.selenide.CollectionCondition.sizeGreaterThan;
import static com.codeborne.selenide.Condition.exist;
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

public class ArticleTest extends BaseUiTest {

    private final EditorPage editor = new EditorPage();
    private final ArticlePage article = new ArticlePage();

    @Test
    public void authorPublishesAnArticleWithTags() {
        TestUser author = ConduitApi.newUser();
        String title = ConduitApi.unique("Published ");
        String keep = ConduitApi.unique("keep");
        String drop = ConduitApi.unique("drop");

        openAs(author, "/");
        header.newArticleLink.click();
        editor.title.setValue(title);
        editor.description.setValue("What it is about");
        editor.body.setValue("## Hello\n\nThis is **markdown**.");
        editor.addTag(keep);
        editor.addTag(drop);
        editor.removeTag(drop);
        editor.tags.shouldHave(exactTexts(keep));
        editor.publish.click();

        article.title.shouldHave(text(title));
        article.body.$("h2").shouldHave(text("Hello"));
        article.tags.shouldHave(exactTexts(keep));
        article.author.shouldHave(text(author.username()));
    }

    @Test
    public void articleWithoutTitleIsNotPublished() {
        TestUser author = ConduitApi.newUser();
        openAs(author, "/editor");
        editor.description.setValue("no title");
        editor.body.setValue("body");
        editor.publish.click();

        editor.errors.shouldHave(sizeGreaterThan(0));
    }

    @Test
    public void authorEditsTheirArticle() {
        TestUser author = ConduitApi.newUser();
        Article a = ConduitApi.createArticle(author, ConduitApi.unique("Draft "), List.of());
        String newTitle = ConduitApi.unique("Edited ");

        openAs(author, "/article/" + a.slug());
        article.edit.click();
        EditArticlePage edit = new EditArticlePage();
        edit.title.shouldHave(com.codeborne.selenide.Condition.value(a.title()));
        edit.title.setValue(newTitle);
        edit.publish.click();

        article.title.shouldHave(text(newTitle));
    }

    @Test
    public void authorDeletesTheirArticle() {
        TestUser author = ConduitApi.newUser();
        Article a = ConduitApi.createArticle(author, ConduitApi.unique("Doomed "), List.of());

        openAs(author, "/article/" + a.slug());
        article.delete.click();

        com.codeborne.selenide.Selenide.webdriver().shouldHave(com.codeborne.selenide.WebDriverConditions.url(com.codeborne.selenide.Configuration.baseUrl + "/"));
        open("/profile/" + author.username());
        new ArticleList().emptyMessage.shouldHave(text("No articles are here"));
    }

    @Test
    public void readerSeesFollowAndFavoriteInsteadOfEdit() {
        TestUser author = ConduitApi.newUser();
        TestUser reader = ConduitApi.newUser();
        Article a = ConduitApi.createArticle(author, ConduitApi.unique("Someones "), List.of());

        openAs(reader, "/article/" + a.slug());
        article.follow.shouldHave(text("Follow " + author.username()));
        article.favorite.shouldBe(visible);
        article.edit.shouldNot(exist);
        article.delete.shouldNot(exist);
    }

    @Test
    public void readerFavoritesAnArticle() {
        TestUser author = ConduitApi.newUser();
        TestUser reader = ConduitApi.newUser();
        Article a = ConduitApi.createArticle(author, ConduitApi.unique("Likeable "), List.of());

        openAs(reader, "/article/" + a.slug());
        article.favoritesCount.shouldHave(text("(0)"));
        article.favorite.click();
        article.favoritesCount.shouldHave(text("(1)"));
        // quick check the team added later, straight in the test
        $(".banner app-favorite-button button").shouldHave(text("Unfavorite"));
    }
}
