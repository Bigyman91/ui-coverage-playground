package ru.negorkin.playground.react;

import static com.codeborne.selenide.Condition.disabled;
import static com.codeborne.selenide.Condition.enabled;
import static com.codeborne.selenide.Condition.exist;
import static com.codeborne.selenide.Condition.hidden;
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.Selenide.switchTo;

import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import ru.negorkin.playground.react.pages.CardFramePage;
import ru.negorkin.playground.react.pages.LabPage;
import ru.negorkin.playground.react.pages.RatingFramePage;

@Epic("React edge cases")
@Feature("Lab page")
class LabTest extends BaseUiTest {

    @Autowired LabPage lab;
    @Autowired RatingFramePage ratingFrame;
    @Autowired CardFramePage cardFrame;

    @Test
    @Story("Form")
    @DisplayName("Submit is enabled only for a valid email")
    void subscribeEnablesOnValidEmail() {
        open(labUrl() + "/lab.html");
        lab.subscribe.shouldBe(disabled);
        lab.email.setValue("not-an-email");
        lab.subscribe.shouldBe(disabled);
        lab.email.setValue("qa@example.com");
        lab.subscribe.shouldBe(enabled).click();
        lab.ping.shouldHave(text("subscribed: qa@example.com"));
    }

    @Test
    @Story("Dialogs")
    @DisplayName("Dialog that lives in the DOM: opened, used, closed")
    void dialogAlwaysInDom() {
        open(labUrl() + "/lab.html");
        lab.help.shouldBe(hidden);
        lab.openHelp.click();
        lab.help.shouldBe(visible);
        lab.helpInner.click();
        lab.helpClose.click();
        lab.help.shouldBe(hidden);
    }

    @Test
    @Story("Dialogs")
    @DisplayName("Dialog inside a dialog: outer stays open while inner is used")
    void dialogInsideDialog() {
        open(labUrl() + "/lab.html");
        lab.openOuter.click();
        $("#outer-dialog").shouldBe(visible);
        $("#outer-note").setValue("outer");
        $("#open-inner").click();
        $("#inner-dialog").shouldBe(visible);
        $("#inner-note").setValue("inner").pressEnter();
        $("#inner-confirm").click();
        $("#inner-dialog").shouldNot(exist);
        $("#outer-dialog").shouldBe(visible);
        $("#outer-close").click();
        $("#outer-dialog").shouldNot(exist);
    }

    @Test
    @Story("Frames")
    @DisplayName("iframe with its own url is a page of its own")
    void frameWithOwnUrl() {
        open(labUrl() + "/lab.html");
        switchTo().frame($("#rating-frame"));
        ratingFrame.comment.setValue("nice");
        ratingFrame.submit.click();
        ratingFrame.result.shouldHave(text("sent: nice"));
        switchTo().defaultContent();
        lab.email.shouldBe(visible);
    }

    @Test
    @Story("Frames")
    @DisplayName("iframe without a url (srcdoc): parent::frame key")
    void frameWithoutUrl() {
        open(labUrl() + "/lab.html");
        switchTo().frame($("#card-frame"));
        cardFrame.cardNumber.setValue("4242 4242 4242 4242");
        cardFrame.pay.click();
        cardFrame.payResult.shouldHave(text("paid"));
        switchTo().defaultContent();
    }

    @Test
    @Story("Shadow DOM")
    @DisplayName("Shadow root: buttons are reachable only through shadowCss")
    void shadowDom() {
        open(labUrl() + "/lab.html");
        lab.rating.shouldBe(visible);
        lab.shadowStar3.click();
        lab.shadowRatingValue.shouldHave(text("3/3"));
    }

    @Test
    @Story("Navigation")
    @DisplayName("Coverage keeps the Selenide session after switching frames")
    void frameSwitchKeepsSession() {
        open(labUrl() + "/lab.html");
        switchTo().frame($("#rating-frame"));
        ratingFrame.comment.setValue("again");
        switchTo().defaultContent();
        lab.email.setValue("qa@example.com");
        lab.subscribe.shouldBe(enabled);
    }
}
