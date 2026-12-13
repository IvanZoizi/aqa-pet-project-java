package selenide.saucedemo.pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.webdriver;
import static com.codeborne.selenide.WebDriverConditions.urlContaining;

public class CompletePage {

    private final SelenideElement titleComplete = $(".complete-header");

    public void checkTitle(String titleSuccess) {
        webdriver().shouldHave(urlContaining("checkout-complete.html"));
        titleComplete.shouldBe(visible).shouldHave(text(titleSuccess));
    }
}