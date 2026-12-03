package ru.negorkin.playground.react;

import org.springframework.boot.SpringBootConfiguration;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;

import ru.negorkin.playground.react.pages.CardFramePage;
import ru.negorkin.playground.react.pages.CustomerEditPage;
import ru.negorkin.playground.react.pages.CustomersPage;
import ru.negorkin.playground.react.pages.Header;
import ru.negorkin.playground.react.pages.LabPage;
import ru.negorkin.playground.react.pages.ProductEditPage;
import ru.negorkin.playground.react.pages.ProductsPage;
import ru.negorkin.playground.react.pages.RatingFramePage;
import ru.negorkin.playground.react.pages.ReviewsPage;
import ru.negorkin.playground.react.pages.SegmentsPage;

/**
 * Spring Boot app of the suite: {@code @SpringBootTest} picks it up by package search, together with
 * {@code application.yml} and the library's autoconfiguration (coverage beans, PageObject scan).
 * No web environment: the apps are started by scripts, outside Maven. PageObjects are beans, so Spring
 * creates each one once and tests only use what they need.
 */
@SpringBootConfiguration
@EnableAutoConfiguration   // picks up the library's autoconfiguration (coverage beans) from META-INF/spring
@EnableConfigurationProperties(SuiteProperties.class)
public class SuiteConfig {

    /** First bean touched by the tests: coverage is installed, no driver exists yet. */
    @Bean
    SelenideSettings selenideSettings(SuiteProperties props) {
        com.codeborne.selenide.Configuration.browser = "chrome";
        com.codeborne.selenide.Configuration.headless = Boolean.parseBoolean(System.getProperty("selenide.headless", "true"));
        com.codeborne.selenide.Configuration.timeout = 15000;
        // the first load on a cold vite dev server compiles the whole app: tens of seconds
        com.codeborne.selenide.Configuration.pageLoadTimeout = 120_000;
        com.codeborne.selenide.Configuration.browserSize = "1440x900";
        com.codeborne.selenide.Configuration.baseUrl = props.react().url();
        return new SelenideSettings();
    }

    @Bean CustomersPage customersPage() { return new CustomersPage(); }
    @Bean CustomerEditPage customerEditPage() { return new CustomerEditPage(); }
    @Bean Header header() { return new Header(); }
    @Bean ProductsPage productsPage() { return new ProductsPage(); }
    @Bean ProductEditPage productEditPage() { return new ProductEditPage(); }
    @Bean ReviewsPage reviewsPage() { return new ReviewsPage(); }
    @Bean SegmentsPage segmentsPage() { return new SegmentsPage(); }
    @Bean LabPage labPage() { return new LabPage(); }
    @Bean RatingFramePage ratingFramePage() { return new RatingFramePage(); }
    @Bean CardFramePage cardFramePage() { return new CardFramePage(); }

    record SelenideSettings() {}
}
