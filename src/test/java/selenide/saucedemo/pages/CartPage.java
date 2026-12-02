package selenide.saucedemo.pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;

public class CartPage {

    private final SelenideElement btnCheckout = $(".btn.btn_action.btn_medium.checkout_button");
    private final ElementsCollection cartItems = $$(".cart_item");

    public CartPage checkProduct(String productName) {
        cartItems.findBy(text(productName)).shouldBe(com.codeborne.selenide.Condition.visible);
        return this;
    }

    public InformationPage checkout() {
        btnCheckout.click();
        return new InformationPage();
    }
}