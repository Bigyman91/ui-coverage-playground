package ru.negorkin.playground.conduit;

import org.testng.annotations.Test;
import ru.negorkin.playground.conduit.api.ConduitApi;
import ru.negorkin.playground.conduit.api.ConduitApi.TestUser;
import ru.negorkin.playground.conduit.pages.LoginPage;
import ru.negorkin.playground.conduit.pages.RegisterPage;
import ru.negorkin.playground.conduit.pages.SettingsPage;

import static com.codeborne.selenide.CollectionCondition.sizeGreaterThan;
import static com.codeborne.selenide.Condition.disabled;
import static com.codeborne.selenide.Condition.enabled;
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.WebDriverConditions.urlContaining;
import static com.codeborne.selenide.Selenide.webdriver;

public class AuthTest extends BaseUiTest {

    private final LoginPage login = new LoginPage();
    private final RegisterPage register = new RegisterPage();

    @Test
    public void newUserCanSignUp() {
        String name = ConduitApi.unique("signup");
        open("/");
        header.signUpLink.click();
        register.title.shouldHave(text("Sign up"));
        register.register(name, name + "@example.com", "password-" + name);

        header.profileLink.shouldHave(text(name));
        header.newArticleLink.shouldBe(visible);
    }

    @Test
    public void submitIsDisabledUntilTheFormIsValid() {
        open("/login");
        login.submit.shouldBe(disabled);
        login.email.setValue("someone@example.com");
        login.submit.shouldBe(disabled);
        login.password.setValue("whatever");
        login.submit.shouldBe(enabled);
    }

    @Test
    public void existingUserCanSignIn() {
        TestUser user = ConduitApi.newUser();
        open("/");
        header.signInLink.click();
        login.login(user.email(), user.password());

        header.profileLink.shouldHave(text(user.username()));
    }

    @Test
    public void wrongPasswordShowsAnError() {
        TestUser user = ConduitApi.newUser();
        open("/login");
        login.login(user.email(), "not-the-password");

        login.errors.shouldHave(sizeGreaterThan(0));
        webdriver().shouldHave(urlContaining("/login"));
    }

    @Test
    public void takenUsernameIsRejected() {
        TestUser existing = ConduitApi.newUser();
        open("/register");
        register.register(existing.username(), ConduitApi.unique("other") + "@example.com", "password1");

        register.errors.first().shouldHave(text("username"));
    }

    @Test
    public void linksSwitchBetweenSignInAndSignUp() {
        open("/login");
        login.needAccount.click();
        register.title.shouldHave(text("Sign up"));
        register.haveAccount.click();
        login.title.shouldHave(text("Sign in"));
    }

    @Test
    public void userCanLogOut() {
        TestUser user = ConduitApi.newUser();
        openAs(user, "/settings");
        new SettingsPage().logout.click();

        header.signInLink.shouldBe(visible);
    }
}
