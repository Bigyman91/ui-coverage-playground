package ru.negorkin.playground.conduit.api;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/** Test data through the REST API: faster and more stable than clicking through the UI. */
public final class ConduitApi {

    private static final String BASE = System.getProperty("conduit.api", "http://localhost:8080");
    private static final HttpClient HTTP = HttpClient.newHttpClient();
    private static final ObjectMapper JSON = new ObjectMapper();
    private static final AtomicInteger SEQ = new AtomicInteger();

    private ConduitApi() {}

    /** Unique, lower-case, letters only + a counter: safe for usernames, slugs and tags across forks. */
    public static String unique(String prefix) {
        return prefix + Long.toString(System.nanoTime(), 36) + SEQ.incrementAndGet();
    }

    public static TestUser newUser() {
        String name = unique("user");
        String password = "secret-" + name;
        JsonNode user = call("POST", "/users", null,
                Map.of("user", Map.of("username", name, "email", name + "@example.com", "password", password)))
                .get("user");
        return new TestUser(name, user.get("email").asText(), password, user.get("token").asText());
    }

    public static Article createArticle(TestUser author, String title, List<String> tags) {
        JsonNode article = call("POST", "/articles", author.token(), Map.of("article", Map.of(
                "title", title,
                "description", "About " + title,
                "body", "# " + title + "\n\nSome *markdown* body.",
                "tagList", tags))).get("article");
        return new Article(article.get("slug").asText(), title);
    }

    public static void comment(TestUser author, Article article, String body) {
        call("POST", "/articles/" + article.slug() + "/comments", author.token(),
                Map.of("comment", Map.of("body", body)));
    }

    public static void favorite(TestUser user, Article article) {
        call("POST", "/articles/" + article.slug() + "/favorite", user.token(), null);
    }

    public static void follow(TestUser user, TestUser whom) {
        call("POST", "/profiles/" + whom.username() + "/follow", user.token(), null);
    }

    private static JsonNode call(String method, String path, String token, Object body) {
        try {
            HttpRequest.Builder req = HttpRequest.newBuilder(URI.create(BASE + path))
                    .header("Content-Type", "application/json")
                    .method(method, body == null ? HttpRequest.BodyPublishers.noBody()
                            : HttpRequest.BodyPublishers.ofString(JSON.writeValueAsString(body)));
            if (token != null) req.header("Authorization", "Token " + token);
            HttpResponse<String> resp = HTTP.send(req.build(), HttpResponse.BodyHandlers.ofString());
            if (resp.statusCode() >= 300) {
                throw new IllegalStateException(method + " " + path + " -> " + resp.statusCode() + ": " + resp.body());
            }
            return JSON.readTree(resp.body());
        } catch (IOException e) {
            throw new IllegalStateException("Conduit API is not reachable at " + BASE + " (apps/conduit/start.sh?)", e);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException(e);
        }
    }

    public record TestUser(String username, String email, String password, String token) {}

    public record Article(String slug, String title) {}
}
