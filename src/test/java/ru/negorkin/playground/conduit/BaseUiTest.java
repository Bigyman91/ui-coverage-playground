package ru.negorkin.playground.conduit;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import ru.negorkin.playground.conduit.api.ConduitApi.TestUser;
import ru.negorkin.playground.conduit.pages.Header;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.executeJavaScript;
import static com.codeborne.selenide.Selenide.open;

public abstract class BaseUiTest {

    protected final Header header = new Header();

    @BeforeClass(alwaysRun = true)
    public void configureBrowser() {
        Configuration.baseUrl = System.getProperty("conduit.url", "http://localhost:4200");
        Configuration.browser = "chrome";
        Configuration.headless = Boolean.parseBoolean(System.getProperty("selenide.headless", "true"));
        Configuration.browserSize = "1366x900";
        Configuration.timeout = 6000;
    }

    @AfterMethod(alwaysRun = true)
    public void logout() {
        if (com.codeborne.selenide.WebDriverRunner.hasWebDriverStarted()) {
            Selenide.clearBrowserLocalStorage();
        }
    }

    @AfterClass(alwaysRun = true)
    public void closeBrowser() {
        Selenide.closeWebDriver();
    }

    /** Signs in by putting the API token where the app keeps it, then opens {@code path}. */
    protected void openAs(TestUser user, String path) {
        open("/");
        executeJavaScript("localStorage.setItem('jwtToken', arguments[0])", user.token());
        open(path);
        header.profileLink.shouldHave(text(user.username()));
    }
}
