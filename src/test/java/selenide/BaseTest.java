package selenide;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;

abstract public class BaseTest {

    public void setUp() {
        Configuration.browser = "chrome";
        Configuration.browserSize = "1920x1080";
        Configuration.headless = false;
        Configuration.webdriverLogsEnabled = true;
    }

    @BeforeEach
    public void init() {
        setUp();
    }

    @AfterEach
    public void close() {
        Selenide.closeWebDriver();
    }
}