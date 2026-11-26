package ru.negorkin.playground.conduit;

import org.testng.annotations.Test;
import ru.negorkin.playground.conduit.api.ConduitApi;
import ru.negorkin.playground.conduit.api.ConduitApi.Article;
import ru.negorkin.playground.conduit.api.ConduitApi.TestUser;
import ru.negorkin.playground.conduit.pages.ArticlePage;

import java.util.List;

import static com.codeborne.selenide.CollectionCondition.exactTexts;
import static com.codeborne.selenide.CollectionCondition.size;
import static com.codeborne.selenide.Condition.exist;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.open;

public class CommentTest extends BaseUiTest {

    private final ArticlePage article = new ArticlePage();

    @Test
    public void readerCommentsAndDeletesTheirComment() {
        TestUser author = ConduitApi.newUser();
        TestUser reader = ConduitApi.newUser();
        Article a = ConduitApi.createArticle(author, ConduitApi.unique("Discussed "), List.of());

        openAs(reader, "/article/" + a.slug());
        article.commentInput.setValue("Great post!");
        article.postComment.click();
        article.comments.shouldHave(exactTexts("Great post!"));
        article.commentAuthors.shouldHave(exactTexts(reader.username()));

        article.deleteComment.first().click();
        article.comments.shouldHave(size(0));
    }

    @Test
    public void readerCannotDeleteOthersComments() {
        TestUser author = ConduitApi.newUser();
        TestUser reader = ConduitApi.newUser();
        Article a = ConduitApi.createArticle(author, ConduitApi.unique("Commented "), List.of());
        ConduitApi.comment(author, a, "Author's own note");

        openAs(reader, "/article/" + a.slug());
        article.comments.shouldHave(exactTexts("Author's own note"));
        article.deleteComment.shouldHave(size(0));
    }

    @Test
    public void anonymousSeesSignInInsteadOfCommentForm() {
        TestUser author = ConduitApi.newUser();
        Article a = ConduitApi.createArticle(author, ConduitApi.unique("Public "), List.of());

        open("/article/" + a.slug());
        article.commentInput.shouldNot(exist);
        article.signInToComment.shouldBe(visible);
    }
}
