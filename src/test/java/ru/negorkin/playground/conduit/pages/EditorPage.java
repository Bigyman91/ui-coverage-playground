package ru.negorkin.playground.conduit.pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import ru.negorkin.uicoverage.selenide.annotation.Page;
import ru.negorkin.uicoverage.selenide.annotation.UiElement;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;

/** New article: "/editor"; editing an existing one: "/editor/{slug}" (see EditArticlePage). */
@Page(url = "/editor")
public class EditorPage {

    @UiElement(name = "Title input")
    public SelenideElement title = $("input[name=title]");

    @UiElement(name = "Description input")
    public SelenideElement description = $("input[name=description]");

    @UiElement(name = "Body textarea")
    public SelenideElement body = $("textarea[name=body]");

    @UiElement(name = "Tag input")
    public SelenideElement tagInput = $("[placeholder='Enter tags']");

    @UiElement(name = "Tags")
    public ElementsCollection tags = $$(".editor-page .tag-list .tag-pill");

    @UiElement(name = "Publish button")
    public SelenideElement publish = $(".editor-page button.btn-primary");

    @UiElement(name = "Error messages")
    public ElementsCollection errors = $$(".error-messages li");

    public void addTag(String tag) {
        tagInput.setValue(tag).pressEnter();
    }

    public void removeTag(String tag) {
        tags.findBy(text(tag)).$(".ion-close-round").click();
    }
}
