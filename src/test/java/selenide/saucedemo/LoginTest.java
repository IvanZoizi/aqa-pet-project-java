package selenide.saucedemo;

import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import selenide.BaseTest;
import selenide.saucedemo.pages.MainPage;

@Feature("SauceDemo")
public class LoginTest extends BaseTest {

    private static final String URL = "https://www.saucedemo.com/";
    private static final String LOGIN = "standard_user";
    private static final String PASSWORD = "secret_sauce";
    private static final String EXTEND_PRODUCT = "red";
    private static final String TITLE_PRODUCT = "Test.allTheThings() T-Shirt (Red)";
    private static final String NAME = "TEST";
    private static final String SURNAME = "TEST";
    private static final String CODE = "123456";
    private static final String SUCCESS_TITLE = "Thank you for your order!";

    @Test
    @Story("Login")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("Успешный логин")
    public void testLoginSuccess() {
        new MainPage()
                .open(URL)
                .auth(LOGIN, PASSWORD)
                .checkAuth();
    }

    @Test
    @Story("Add to cart")
    @Severity(SeverityLevel.NORMAL)
    @DisplayName("Добавление товара в корзину")
    public void testAddProduct() {
        new MainPage()
                .open(URL)
                .auth(LOGIN, PASSWORD)
                .getProduct(EXTEND_PRODUCT)
                .checkAdd();
    }

    @Test
    @Story("Checkout")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("Полный цикл заказа")
    public void testOrder() {
        new MainPage()
                .open(URL)
                .auth(LOGIN, PASSWORD)
                .getProduct(EXTEND_PRODUCT)
                .openCart()
                .checkProduct(TITLE_PRODUCT)
                .checkout()
                .fillInformationUser(NAME, SURNAME, CODE)
                .checkProduct(TITLE_PRODUCT)
                .finish()
                .checkTitle(SUCCESS_TITLE);
    }
}