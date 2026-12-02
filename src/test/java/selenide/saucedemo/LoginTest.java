package selenide.saucedemo;

import org.apache.hc.core5.util.Asserts;
import org.junit.jupiter.api.Test;
import selenide.BaseTest;
import selenide.saucedemo.pages.MainPage;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class LoginTest extends BaseTest {
    private final static String URL = "https://www.saucedemo.com/";
    private final static String LOGIN = "standard_user";
    private final static String PASSWORD = "secret_sauce";
    private final static String EXTEND_PRODUCT = "red";
    private final static String TITLE_PRODUCT = "Test.allTheThings() T-Shirt (Red)";
    private final static String NAME = "TEST";
    private final static String SURNAME = "TEST";
    private final static String CODE = "123456";
    private final static String SUCCESS_TITLE = "Thank you for your order!";

    @Test
    public void testLoginSuccess() {
        assertTrue(new MainPage(URL)
                .auth(LOGIN, PASSWORD)
                .checkAuth());
    }

    @Test
    public void testAddProduct() {
        assertTrue(new MainPage(URL)
                .auth(LOGIN, PASSWORD)
                .getProduct(EXTEND_PRODUCT)
                .checkAdd());
    }

    @Test
    public void testOrder() {
        assertTrue(new MainPage(URL)
                .auth(LOGIN, PASSWORD)
                .getProduct(EXTEND_PRODUCT)
                .openCart()
                .checkProduct(TITLE_PRODUCT)
                .checkout()
                .fillInformationUser(NAME, SURNAME, CODE)
                .checkProduct(TITLE_PRODUCT)
                .finish()
                .checkTitle(SUCCESS_TITLE));
    }
}
