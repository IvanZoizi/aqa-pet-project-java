package selenide.saucedemo.pages;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;

public class MainPage {

    private final SelenideElement loginElement = $("#user-name");
    private final SelenideElement passwordElement = $("#password");
    private final SelenideElement submitButton = $("#login-button");

    public MainPage open(String url) {
        Selenide.open(url);
        return this;
    }

    public CatalogPage auth(String login, String password) {
        loginElement.shouldBe(visible).setValue(login);
        passwordElement.shouldBe(visible).setValue(password);
        submitButton.shouldBe(visible).click();
        return new CatalogPage();
    }
}