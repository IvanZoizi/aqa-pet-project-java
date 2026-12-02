package selenide.saucedemo.pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.$;

public class CompletePage {
    private final SelenideElement titleComplete = $(".complete-header");

    public Boolean checkTitle(String titleSuccess) {
        titleComplete.shouldBe(text(titleSuccess));
        return true;
    }
}
