package selenide.saucedemo.pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;

public class CartPage {

    private final String productName;

    private final SelenideElement btnCheckout = $(".checkout_button");
    private final ElementsCollection cartItems = $$(".cart_item");

    public CartPage(String title) {
        this.productName = title;
    }

    public CartPage checkProduct() {
        cartItems.findBy(text(productName)).shouldBe(visible);
        return this;
    }

    public InformationPage checkout() {
        btnCheckout.shouldBe(visible).click();
        return new InformationPage(productName);
    }
}