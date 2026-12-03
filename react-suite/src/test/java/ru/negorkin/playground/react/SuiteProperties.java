package ru.negorkin.playground.react;

import org.springframework.boot.context.properties.ConfigurationProperties;

/** Application URLs, overridable with {@code -Dreact.url} / {@code -Dreact-lab.url}. */
@ConfigurationProperties(prefix = "app")
public record SuiteProperties(React react) {

    public record React(String url) {}
}
