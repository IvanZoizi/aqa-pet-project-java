package api.test;

import api.models.auth.Auth;
import api.models.auth.Token;
import api.spec.Spec;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.notNullValue;
import static org.junit.jupiter.api.Assertions.assertFalse;

@Feature("Authentication")
public class AuthTest {

    private final Auth positiveLogin = Auth.builder()
            .username("johnd")
            .password("m38rmF$")
            .build();

    private final Auth badLogin = Auth.builder()
            .username("string")
            .password("string")
            .build();

    @Test
    @Story("Positive authentication")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("Positive auth")
    public void testPositiveAuth() {
        Token token = given()
                .spec(Spec.getRequestSpec())
                .body(positiveLogin)
                .when()
                .post("/auth/login")
                .then()
                .log().all()
                .statusCode(201)
                .extract()
                .as(Token.class);

        assertFalse(token.getToken().isEmpty());
    }

    @Test
    @Story("Negative authentication")
    @Severity(SeverityLevel.NORMAL)
    @DisplayName("Bad auth")
    public void testBadAuth() {
        given()
                .spec(Spec.getRequestSpec())
                .body(badLogin)
                .when()
                .post("/auth/login")
                .then()
                .log().all()
                .statusCode(401)
                .body("error", notNullValue());
    }
}