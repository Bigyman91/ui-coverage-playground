package ru.negorkin.playground.conduit;

import org.testng.annotations.Test;
import ru.negorkin.playground.conduit.api.ConduitApi;
import ru.negorkin.playground.conduit.api.ConduitApi.Article;
import ru.negorkin.playground.conduit.api.ConduitApi.TestUser;
import ru.negorkin.playground.conduit.pages.ArticleList;
import ru.negorkin.playground.conduit.pages.ArticlePage;
import ru.negorkin.playground.conduit.pages.HomePage;

import java.util.List;

import static com.codeborne.selenide.CollectionCondition.exactTexts;
import static com.codeborne.selenide.CollectionCondition.size;
import static com.codeborne.selenide.CollectionCondition.sizeGreaterThan;
import static com.codeborne.selenide.Condition.cssClass;
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$$;
import static com.codeborne.selenide.Selenide.open;

public class FeedTest extends BaseUiTest {

    private final HomePage home = new HomePage();
    private final ArticleList list = new ArticleList();

    @Test
    public void globalFeedShowsANewArticle() {
        TestUser author = ConduitApi.newUser();
        Article a = ConduitApi.createArticle(author, ConduitApi.unique("Fresh "), List.of());

        open("/");
        home.banner.shouldBe(visible);
        home.globalFeedTab.shouldHave(cssClass("active"));
        list.preview(a.title()).shouldBe(visible);
        list.titles.first().shouldHave(text(a.title()));
    }

    @Test
    public void popularTagFiltersTheFeed() {
        TestUser author = ConduitApi.newUser();
        String tag = ConduitApi.unique("tag");
        Article tagged = ConduitApi.createArticle(author, ConduitApi.unique("Tagged "), List.of(tag));
        ConduitApi.createArticle(author, ConduitApi.unique("Untagged "), List.of());

        open("/");
        home.popularTags.findBy(text(tag)).click();

        home.tagTab.shouldHave(text(tag));
        list.titles.shouldHave(exactTexts(tagged.title()));
    }

    @Test
    public void yourFeedShowsFollowedAuthors() {
        TestUser author = ConduitApi.newUser();
        TestUser reader = ConduitApi.newUser();
        Article a = ConduitApi.createArticle(author, ConduitApi.unique("Followed "), List.of());

        openAs(reader, "/?feed=following");
        list.emptyMessage.shouldHave(text("Your feed is empty"));

        open("/article/" + a.slug());
        new ArticlePage().follow.click();
        new ArticlePage().follow.shouldHave(text("Unfollow"));

        header.homeLink.click();
        home.yourFeedTab.click();
        list.titles.shouldHave(exactTexts(a.title()));
    }

    @Test
    public void favoriteFromThePreview() {
        TestUser author = ConduitApi.newUser();
        TestUser reader = ConduitApi.newUser();
        Article a = ConduitApi.createArticle(author, ConduitApi.unique("Preview "), List.of());

        openAs(reader, "/profile/" + author.username());
        list.favoriteButtons.first().shouldHave(text("0")).click();
        list.favoriteButtons.first().shouldHave(text("1"));
    }

    @Test
    public void profileListIsPaginated() {
        TestUser author = ConduitApi.newUser();
        for (int i = 0; i < 12; i++) {
            ConduitApi.createArticle(author, ConduitApi.unique("Paged " + i + " "), List.of());
        }

        open("/profile/" + author.username());
        list.previews.shouldHave(size(10));
        list.pageLinks.shouldHave(size(2));
        list.pageLinks.get(1).click();

        list.previews.shouldHave(size(2));
        // written straight in the test, never made it into a PageObject
        $$(".pagination .page-item.active").shouldHave(exactTexts("2"));
    }

    @Test
    public void previewOpensTheArticle() {
        TestUser author = ConduitApi.newUser();
        Article a = ConduitApi.createArticle(author, ConduitApi.unique("Clickable "), List.of());

        open("/profile/" + author.username());
        list.readMore.shouldHave(sizeGreaterThan(0)).first().click();
        new ArticlePage().title.shouldHave(text(a.title()));
    }
}
