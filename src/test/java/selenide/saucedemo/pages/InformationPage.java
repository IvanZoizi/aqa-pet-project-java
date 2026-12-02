package selenide.saucedemo.pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.$;

public class InformationPage {
    private final SelenideElement inputName = $("#first-name");
    private final SelenideElement inputSurname = $("#last-name");
    private final SelenideElement inputCode = $("#postal-code");
    private final SelenideElement btnContinue = $("#continue");

    public OverviewPage fillInformationUser(String name, String surname, String code) {
        inputName.setValue(name);
        inputSurname.setValue(surname);
        inputCode.setValue(code);
        btnContinue.click();
        return new OverviewPage();
    }
}
