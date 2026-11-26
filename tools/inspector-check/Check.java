import com.codeborne.selenide.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import ru.negorkin.playground.conduit.api.ConduitApi;
import ru.negorkin.playground.conduit.api.ConduitApi.*;
import java.lang.reflect.Field;
import java.util.*;
import static com.codeborne.selenide.Selenide.*;

/**
 * Compiled together with the inspector's generated PageObjects by tools/check-inspector.sh.
 * Opens each page the generated PageObjects describe and counts what each field's locator finds. */
public class Check {
    record Target(String cls, String path, TestUser as) {}

    public static void main(String[] a) throws Exception {
        Configuration.baseUrl = "http://localhost:4200";
        Configuration.headless = true;
        Configuration.browserSize = "1366x900";
        Configuration.timeout = 4000;
        TestUser author = ConduitApi.newUser(), reader = ConduitApi.newUser();
        String tag = ConduitApi.unique("tag");
        Article art = ConduitApi.createArticle(author, ConduitApi.unique("Checked "), List.of(tag));
        ConduitApi.comment(reader, art, "a comment");
        ConduitApi.favorite(reader, art);

        List<Target> targets = List.of(
            new Target("HomePage", "/", null),
            new Target("LoginPage", "/login", null),
            new Target("RegisterPage", "/register", null),
            new Target("TagPage", "/tag/" + tag, null),
            new Target("ArticlePage", "/article/" + art.slug(), reader),
            new Target("EditorPage", "/editor/" + art.slug(), author),
            new Target("SettingsPage", "/settings", reader),
            new Target("ProfilePage", "/profile/" + author.username(), reader),
            new Target("ProfileFavoritesPage", "/profile/" + reader.username() + "/favorites", reader));

        int total = 0, unique = 0, multi = 0, none = 0;
        for (Target t : targets) {
            clearBrowserLocalStorage0();
            if (t.as() != null) { open("/"); executeJavaScript("localStorage.setItem('jwtToken', arguments[0])", t.as().token()); }
            open(t.path());
            sleep(1500);   // let the SPA render lists
            Class<?> c = Class.forName("generated.pages." + t.cls());
            Object po = c.getDeclaredConstructor().newInstance();
            System.out.println("\n=== " + t.cls() + "  " + t.path() + (t.as() == null ? "  (anonymous)" : "  (signed in)"));
            List<String> ids = idsOnPage();
            for (java.lang.reflect.Method m : c.getDeclaredMethods()) {
                if (m.getParameterCount() != 1 || m.getParameterTypes()[0] != String.class
                        || !SelenideElement.class.isAssignableFrom(m.getReturnType())) continue;
                total++;
                String hit = null;
                for (String id : ids) {
                    SelenideElement el = (SelenideElement) m.invoke(po, id);
                    if (el.exists()) { hit = id; break; }
                }
                if (hit == null) none++; else unique++;
                System.out.printf("  %-12s %-34s %s%n", hit == null ? "NOT FOUND" : "ok(id)", m.getName() + "(id)",
                        hit == null ? "no record id on the page fits" : "id=" + hit);
            }
            for (Field f : c.getDeclaredFields()) {
                Object v = f.get(po);
                String crit; int n;
                if (v instanceof SelenideElement e) {
                    crit = e.getSearchCriteria();
                    // a chain from a block (parent/By.xpath: ...) can't be counted as one selector
                    n = crit.contains("/By.") ? (e.exists() ? 1 : 0) : count(crit);
                } else if (v instanceof ElementsCollection col) {
                    crit = col.describe();
                    n = col.size();
                } else continue;
                total++;
                boolean single = v instanceof SelenideElement;
                String verdict = n == 0 ? "NOT FOUND" : single && n > 1 ? "AMBIGUOUS(" + n + ")" : single ? "ok" : "ok(" + n + ")";
                if (n == 0) none++; else if (single && n > 1) multi++; else unique++;
                System.out.printf("  %-12s %-34s %s%n", verdict, f.getName(), crit);
            }
        }
        System.out.printf("%nfields: %d, found: %d, ambiguous: %d, not found: %d%n", total, unique, multi, none);
        closeWebDriver();
    }

    /** Record ids present on the page: id-like attributes and last segments of links. */
    @SuppressWarnings("unchecked")
    static List<String> idsOnPage() {
        return (List<String>) (List<?>) executeJavaScript(
                "var out = new Set();"
                + "document.querySelectorAll('[data-row],[data-id],[data-uuid],[data-key]').forEach(function (e) {"
                + "  ['data-row','data-id','data-uuid','data-key'].forEach(function (a) { if (e.getAttribute(a)) out.add(e.getAttribute(a)); }); });"
                + "document.querySelectorAll('a[href]').forEach(function (a) {"
                + "  var p = new URL(a.getAttribute('href'), location.href).pathname.replace(/\\/$/, '');"
                + "  if (p.split('/').length >= 3) out.add(p.split('/').pop()); });"
                + "['1', '2', '3'].forEach(function (n) { out.add(n); });"   // numbered items (pagination)
                + "return Array.from(out);");
    }

    static void clearBrowserLocalStorage0() {
        if (WebDriverRunner.hasWebDriverStarted()) clearBrowserLocalStorage();
    }

    /** Selenide search criteria → number of matches (single-element fields: is it really unique?). */
    static int count(String crit) {
        WebDriver d = WebDriverRunner.getWebDriver();
        By by = crit.startsWith("By.xpath: ") ? By.xpath(crit.substring(10))
              : crit.startsWith("By.") ? null : By.cssSelector(crit);
        if (by == null) return $(crit).exists() ? 1 : 0;
        return d.findElements(by).size();
    }
}
