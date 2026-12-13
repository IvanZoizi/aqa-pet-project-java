package api.test;

import api.models.users.User;
import api.spec.Spec;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import io.restassured.common.mapper.TypeRef;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;
import static org.junit.jupiter.api.Assertions.*;

@Feature("Users")
public class UserTest {

    private final Integer positiveTestId = 1;
    private final Integer badTestId = 9999;

    private final User testUser = User.builder()
            .username("Test username")
            .email("test@mail.ru")
            .password("password123")
            .build();

    private void checkUser(User user) {
        assertInstanceOf(Integer.class, user.getId());
        assertInstanceOf(String.class, user.getEmail());
        assertInstanceOf(String.class, user.getUsername());
        assertInstanceOf(String.class, user.getPassword());
    }

    @Test
    @Story("Get all users")
    @Severity(SeverityLevel.NORMAL)
    @DisplayName("Get all users")
    public void testGetAllUsers() {
        List<User> users = given()
                .spec(Spec.getRequestSpec())
                .when()
                .get("/users")
                .then()
                .spec(Spec.getResponseSpec())
                .statusCode(200)
                .log().all()
                .extract()
                .as(new TypeRef<List<User>>() {});

        for (User user : users) {
            checkUser(user);
        }
    }

    @Test
    @Story("Get user by id")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("Get user by Id")
    public void testGetUserById() {
        given()
                .spec(Spec.getRequestSpec())
                .pathParam("id", positiveTestId)
                .when()
                .get("/users/{id}")
                .then()
                .spec(Spec.getResponseSpec())
                .statusCode(200)
                .log().all()
                .body("id", is(positiveTestId))
                .body("username", not(emptyOrNullString()))
                .body("password", not(emptyOrNullString()))
                .body("email", not(emptyOrNullString()));
    }

    @Test
    @Story("Get user by wrong id")
    @Severity(SeverityLevel.NORMAL)
    @DisplayName("Get user by wrong id")
    public void testGetUserByWrongId() {
        String user = given()
                .spec(Spec.getRequestSpec())
                .pathParam("id", badTestId)
                .when()
                .get("/users/{id}")
                .then()
                .spec(Spec.getResponseSpec())
                .log().all()
                .statusCode(200)
                .extract()
                .asString();

        assertEquals("null", user);
    }

    @Test
    @Story("Create user")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("Create user")
    public void testCreateUser() {
        given()
                .spec(Spec.getRequestSpec())
                .body(testUser)
                .when()
                .post("/users")
                .then()
                .statusCode(201)
                .spec(Spec.getResponseSpec())
                .log().all()
                .body("id", instanceOf(Integer.class));
    }

    @Test
    @Story("Update user")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("Update user")
    public void testUpdateUser() {
        given()
                .spec(Spec.getRequestSpec())
                .pathParam("id", positiveTestId)
                .body(testUser)
                .when()
                .put("/users/{id}")
                .then()
                .spec(Spec.getResponseSpec())
                .statusCode(200)
                .log().all()
                .body("username", is(testUser.getUsername()))
                .body("email", is(testUser.getEmail()));
    }

    @Test
    @Story("Update user with wrong id")
    @Severity(SeverityLevel.MINOR)
    @DisplayName("Update user with Wrong id")
    public void testUpdateUserWithWrongId() {
        String user = given()
                .spec(Spec.getRequestSpec())
                .pathParam("id", badTestId)
                .body(testUser)
                .when()
                .put("/users/{id}")
                .then()
                .log().all()
                .spec(Spec.getResponseSpec())
                .statusCode(200)
                .extract()
                .asString();

        assertEquals("null", user);
    }

    @Test
    @Story("Delete user")
    @Severity(SeverityLevel.NORMAL)
    @DisplayName("Delete user")
    public void testDeleteUser() {
        given()
                .spec(Spec.getRequestSpec())
                .pathParam("id", positiveTestId)
                .when()
                .delete("/users/{id}")
                .then()
                .spec(Spec.getResponseSpec())
                .statusCode(200)
                .log().all()
                .body("id", is(positiveTestId));
    }

    @Test
    @Story("Delete user with wrong id")
    @Severity(SeverityLevel.MINOR)
    @DisplayName("Delete user with Wrong id")
    public void testDeleteUserWithWrongId() {
        String user = given()
                .spec(Spec.getRequestSpec())
                .pathParam("id", badTestId)
                .when()
                .delete("/users/{id}")
                .then()
                .log().all()
                .spec(Spec.getResponseSpec())
                .statusCode(200)
                .extract()
                .asString();

        assertEquals("null", user);
    }
}