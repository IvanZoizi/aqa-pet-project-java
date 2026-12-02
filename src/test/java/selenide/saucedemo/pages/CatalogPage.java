package selenide.saucedemo.pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.WebDriverConditions.urlContaining;

public class CatalogPage {

    private final SelenideElement title = $(".title");
    private final SelenideElement cartBadge = $(".shopping_cart_badge");
    private final SelenideElement cartLink = $(".shopping_cart_link");
    private final ElementsCollection products = $$(".inventory_item");

    public Boolean checkAuth() {
        webdriver().shouldHave(urlContaining("inventory.html"));
        title.shouldBe(visible);
        return true;
    }

    public CatalogPage getProduct(String extendProduct) {
        for (SelenideElement product : products) {
            String name = product.find(".inventory_item_name").text();
            if (name.toLowerCase().contains(extendProduct.toLowerCase())) {
                product.find(".btn.btn_primary.btn_small.btn_inventory").click();
                return this;
            }
        }
        throw new AssertionError("Товар не найден: " + extendProduct);
    }

    public Boolean checkAdd() {
        cartBadge.shouldHave(text("1"));
        return true;
    }

    public CartPage openCart() {
        cartLink.click();
        return new CartPage();
    }
}