package selenide.saucedemo.pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.WebDriverConditions.urlContaining;

public class MainPage {

    private final SelenideElement loginElement = $("#user-name");
    private final SelenideElement passwordElement = $("#password");
    private final SelenideElement submitButton = $("#login-button");

    public MainPage(String url) {
        open(url);
    }

    public CatalogPage auth(String login, String password) {
        loginElement.setValue(login);
        passwordElement.setValue(password);
        submitButton.click();
        return new CatalogPage();
    }
}