package ru.negorkin.playground.conduit;

import org.testng.annotations.Test;
import ru.negorkin.playground.conduit.api.ConduitApi;
import ru.negorkin.playground.conduit.api.ConduitApi.Article;
import ru.negorkin.playground.conduit.api.ConduitApi.TestUser;
import ru.negorkin.playground.conduit.pages.ArticleList;
import ru.negorkin.playground.conduit.pages.ProfilePage;
import ru.negorkin.playground.conduit.pages.SettingsPage;

import java.util.List;

import static com.codeborne.selenide.CollectionCondition.exactTexts;
import static com.codeborne.selenide.Condition.exist;
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.value;
import static com.codeborne.selenide.Condition.visible;

public class ProfileTest extends BaseUiTest {

    private final ProfilePage profile = new ProfilePage();
    private final ArticleList list = new ArticleList();

    @Test
    public void favoritedPostsTabListsFavorites() {
        TestUser author = ConduitApi.newUser();
        TestUser reader = ConduitApi.newUser();
        Article liked = ConduitApi.createArticle(author, ConduitApi.unique("Liked "), List.of());
        ConduitApi.createArticle(author, ConduitApi.unique("Ignored "), List.of());
        ConduitApi.favorite(reader, liked);

        openAs(reader, "/profile/" + reader.username());
        profile.username.shouldHave(text(reader.username()));
        profile.favoritedTab.click();
        list.titles.shouldHave(exactTexts(liked.title()));
        profile.myPostsTab.click();
        list.emptyMessage.shouldBe(visible);
    }

    @Test
    public void followAnotherUserFromTheirProfile() {
        TestUser author = ConduitApi.newUser();
        TestUser reader = ConduitApi.newUser();

        openAs(reader, "/profile/" + author.username());
        profile.editSettings.shouldNot(exist);
        profile.follow.shouldHave(text("Follow " + author.username())).click();
        profile.follow.shouldHave(text("Unfollow " + author.username()));
    }

    @Test
    public void ownProfileLinksToSettings() {
        TestUser user = ConduitApi.newUser();
        openAs(user, "/");
        header.profileLink.click();
        profile.editSettings.click();
        new SettingsPage().username.shouldHave(value(user.username()));
    }
}
