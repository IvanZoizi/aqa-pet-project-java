package selenide.saucedemo.pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import org.junit.jupiter.api.Assertions;

import static com.codeborne.selenide.Condition.partialText;
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;
import static com.codeborne.selenide.Selenide.webdriver;
import static com.codeborne.selenide.WebDriverConditions.urlContaining;

public class CatalogPage {

    private final SelenideElement title = $(".title");
    private final SelenideElement cartBadge = $(".shopping_cart_badge");
    private final SelenideElement cartLink = $(".shopping_cart_link");
    private final ElementsCollection products = $$(".inventory_item");
    private static String productName;

    public void checkAuth() {
        webdriver().shouldHave(urlContaining("inventory.html"));
        title.shouldBe(visible);
    }

    public CatalogPage getProduct() {
        SelenideElement product = products.get(0);
        if (!product.isDisplayed()) {
            Assertions.fail("Товар не найден");
        }
        productName = product.shouldBe(visible).find(".inventory_item_name").text();
        System.out.println(productName);
        product.find(".btn.btn_primary.btn_small.btn_inventory").shouldBe(visible).click();
        return this;
    }

    public void checkAdd() {
        cartBadge.shouldBe(visible).shouldHave(text("1"));
    }

    public CartPage openCart() {
        cartLink.shouldBe(visible).click();

        return new CartPage(productName);
    }
}