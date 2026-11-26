package ru.negorkin.playground.conduit;

import org.testng.annotations.Test;
import ru.negorkin.playground.conduit.api.ConduitApi;
import ru.negorkin.playground.conduit.api.ConduitApi.TestUser;
import ru.negorkin.playground.conduit.pages.ProfilePage;
import ru.negorkin.playground.conduit.pages.SettingsPage;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.value;

public class SettingsTest extends BaseUiTest {

    private final SettingsPage settings = new SettingsPage();

    @Test
    public void bioIsShownOnTheProfile() {
        TestUser user = ConduitApi.newUser();
        openAs(user, "/settings");
        settings.email.shouldHave(value(user.email()));
        settings.bio.setValue("I test things.");
        settings.update.click();

        new ProfilePage().bio.shouldHave(text("I test things."));
    }

    @Test
    public void usernameChangeIsShownInTheHeader() {
        TestUser user = ConduitApi.newUser();
        String renamed = ConduitApi.unique("renamed");
        openAs(user, "/settings");
        settings.username.setValue(renamed);
        settings.update.click();

        header.profileLink.shouldHave(text(renamed));
    }
}
