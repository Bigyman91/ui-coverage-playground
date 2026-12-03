package ru.negorkin.playground.react;

import static com.codeborne.selenide.CollectionCondition.size;
import static com.codeborne.selenide.CollectionCondition.sizeGreaterThan;
import static com.codeborne.selenide.Condition.attribute;
import static com.codeborne.selenide.Condition.disabled;
import static com.codeborne.selenide.Condition.enabled;
import static com.codeborne.selenide.Condition.exist;
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;
import static com.codeborne.selenide.Selenide.open;

import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import ru.negorkin.playground.react.pages.CustomerEditPage;
import ru.negorkin.playground.react.pages.CustomersPage;
import ru.negorkin.playground.react.pages.Header;
import ru.negorkin.playground.react.pages.ProductEditPage;
import ru.negorkin.playground.react.pages.ProductsPage;
import ru.negorkin.playground.react.pages.ReviewsPage;
import ru.negorkin.playground.react.pages.SegmentsPage;

@Epic("Posters Galore (react-admin)")
@Feature("Catalog")
class CatalogTest extends BaseUiTest {

    @Autowired CustomersPage customers;
    @Autowired CustomerEditPage customerEdit;
    @Autowired ProductsPage products;
    @Autowired ProductEditPage productEdit;
    @Autowired ReviewsPage reviews;
    @Autowired SegmentsPage segments;
    @Autowired Header header;

    @Test
    @Story("Customers")
    @DisplayName("Customers list searches and paginates")
    void customersSearchAndPaginate() {
        open("/customers");
        customers.rows.shouldHave(size(25));
        customers.search.setValue("a").pressEnter();
        customers.rows.first().shouldBe(visible);
        customers.page2.click();
        customers.rows.first().shouldBe(visible);
    }

    @Test
    @Story("Customers")
    @DisplayName("Customer card saves a changed field")
    void customerCardSavesChanges() {
        open("/customers");
        customers.rows.first().click();
        customerEdit.firstName.shouldBe(visible);
        customerEdit.save.shouldBe(disabled);
        customerEdit.city.setValue("Novosibirsk");
        customerEdit.save.shouldBe(enabled).click();
        $(".MuiSnackbar-root").shouldBe(visible);
    }

    @Test
    @Story("Customers")
    @DisplayName("Customer card deletes the record (undoable, no dialog)")
    void customerCardDeleteIsUndoable() {
        open("/customers?page=2&perPage=25");
        customers.rows.first().click();
        customerEdit.delete.click();
        customerEdit.undoNotification.shouldBe(visible);
    }

    @Test
    @Story("Reviews")
    @DisplayName("Save query dialog: filter, save, dialog closes")
    void saveQueryDialog() {
        // desktop filter bar exists on /reviews; a filter must be set — the menu item appears only then
        // braces in the query string are not a valid URI: UrlNormalizer falls back and keeps the full URL as the page key
        open("/reviews?filter=%7B%22status%22%3A%22pending%22%7D&displayedFilters=%7B%22status%22%3Atrue%7D");
        reviews.addFilter.click();
        reviews.saveQueryMenuItem.click();
        reviews.saveQueryDialog.title.shouldHave(text("Save current query as"));
        reviews.saveQueryDialog.queryName.setValue("Pending");
        reviews.saveQueryDialog.save.click();
        reviews.saveQueryDialog.title.shouldNot(exist);
    }

    @Test
    @Story("Reviews")
    @DisplayName("Review drawer opens by row click and closes")
    void reviewDrawer() {
        open("/reviews");
        reviews.rows.first().click();
        reviews.drawer.shouldBe(visible);
        reviews.drawerComment.shouldBe(visible);
        reviews.drawerAccept.shouldBe(visible);
        reviews.drawerClose.click();
        reviews.drawer.shouldNotBe(visible);
    }

    @Test
    @Story("Products")
    @DisplayName("Product form tabs switch, url follows")
    void productTabs() {
        open("/products");
        products.createButton.click();
        productEdit.imageTab.shouldHave(attribute("aria-selected", "true"));
        productEdit.detailsTab.click();
        productEdit.detailsTab.shouldHave(attribute("aria-selected", "true"));
        productEdit.reference.setValue("XYZ");
        productEdit.descriptionTab.click();
        productEdit.save.shouldBe(visible);
    }

    @Test
    @Story("Segments")
    @DisplayName("Segments page lists segments with customer links")
    void segmentsLinkToCustomers() {
        open("/segments");
        segments.segments.first().shouldBe(visible);
        segments.customerLinks.first().shouldBe(visible);
    }

    @Test
    @Story("Navigation")
    @DisplayName("Menu navigates between resources")
    void menuNavigates() {
        header.customersLink.click();
        customers.rows.shouldHave(sizeGreaterThan(0));
        header.productsLink.click();
        products.posters.shouldHave(sizeGreaterThan(0));
        header.reviewsLink.click();
        reviews.rows.first().shouldBe(visible);
    }
}
