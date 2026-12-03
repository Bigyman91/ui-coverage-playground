package ru.negorkin.playground.react;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

import io.qameta.allure.Step;
import org.junit.jupiter.api.BeforeEach;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * Shared base: Spring context (coverage + Selenide) and a signed-in start on the demo app.
 * The sign-in itself is done in the test layer, as a real user would. The session lives in
 * localStorage and survives between tests of the class, while {@code /login} redirects a signed-in
 * user to the dashboard — so it is done once, and later tests just open the app.
 */
@SpringBootTest(classes = SuiteConfig.class)
public abstract class BaseUiTest {

    private static boolean signedIn;

    @Autowired
    protected SuiteProperties props;

    @BeforeEach
    @Step("Open Posters Galore, signed in")
    void startSignedIn() {
        if (!signedIn) {
            open("/login");
            $("input[name=username]").shouldBe(visible).setValue("demo");
            $("input[name=password]").setValue("demo");
            $("button[type=submit]").click();
            signedIn = true;
        } else {
            open("/");
        }
        $(".RaLayout-appFrame").shouldBe(visible);
    }

    protected String labUrl() {
        return System.getProperty("react-lab.url", "http://localhost:5174");
    }
}
