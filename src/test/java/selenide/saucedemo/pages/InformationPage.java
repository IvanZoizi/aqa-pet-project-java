package selenide.saucedemo.pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;

public class InformationPage {

    private final SelenideElement inputName = $("#first-name");
    private final SelenideElement inputSurname = $("#last-name");
    private final SelenideElement inputCode = $("#postal-code");
    private final SelenideElement btnContinue = $("#continue");
    private final SelenideElement cartItems = $(".cart_item");
    private final String productName;

    public InformationPage(String productName) {
        this.productName = productName;
    }

    public OverviewPage fillInformationUser(String name, String surname, String code) {
        inputName.shouldBe(visible).setValue(name);
        inputSurname.shouldBe(visible).setValue(surname);
        inputCode.shouldBe(visible).setValue(code);
        btnContinue.shouldBe(visible).click();

        return new OverviewPage(productName);
    }
}