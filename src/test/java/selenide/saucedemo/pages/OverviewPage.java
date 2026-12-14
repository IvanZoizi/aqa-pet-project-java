package selenide.saucedemo.pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;

public class OverviewPage {

    private final String title;

    private final ElementsCollection products = $$(".inventory_item_name");
    private final SelenideElement btnFinish = $("#finish");

    public OverviewPage(String title) {
        this.title = title;
    }

    public OverviewPage checkProduct() {
        System.out.println(title);
        products.findBy(text(title)).shouldBe(visible);
        return this;
    }

    public CompletePage finish() {
        btnFinish.shouldBe(visible).click();
        return new CompletePage();
    }
}