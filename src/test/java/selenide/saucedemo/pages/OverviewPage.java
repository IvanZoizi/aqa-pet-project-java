package selenide.saucedemo.pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.$;

public class OverviewPage {
    private final SelenideElement product = $(".inventory_item_name");
    private final SelenideElement btnFinish = $("#finish");

    public OverviewPage checkProduct(String title) {
        product.shouldBe(text(title));
        return this;
    }

    public CompletePage finish() {
        btnFinish.click();
        return new CompletePage();
    }
}
