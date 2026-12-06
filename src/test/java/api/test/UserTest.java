package api.test;

import api.models.User;
import api.spec.Spec;
import io.restassured.common.mapper.TypeRef;
import org.hamcrest.Matcher;
import org.hamcrest.Matchers;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Objects;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;
import static org.junit.jupiter.api.Assertions.*;

public class UserTest {
    @Test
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
        assertFalse(users.isEmpty());
    }

    @Test
    @DisplayName("Get user by Id")
    public void testGetUserById() {
        Integer testId = 1;

        given()
                .spec(Spec.getRequestSpec())
                .pathParam("id", testId)
                .when()
                .get("/users/{id}")
                .then()
                .spec(Spec.getResponseSpec())
                .statusCode(200)
                .log().all()
                .body("id", Matchers.is(testId))
                .body("username", not(emptyOrNullString()))
                .body("password", not(emptyOrNullString()))
                .body("email", not(emptyOrNullString()));
    }

    @Test
    @DisplayName("Get user by wrong id")
    public void testGetUserByWrongId() {
        Integer testId = 989999;

        given()
                .spec(Spec.getRequestSpec())
                .pathParam("id", testId)
                .when()
                .get("/users/{id}")
                .then()
                .spec(Spec.getResponseSpec())
                .log().all()
                .statusCode(200)
                .body(org.hamcrest.Matchers.blankOrNullString());
    }

    @Test
    @DisplayName("Create user")
    public void testCreateUser() {
        User user = User.builder()
                .username("Test username")
                .email("test@mail.ru")
                .password("password123")
                .build();
        given()
                .spec(Spec.getRequestSpec())
                .body(user)
                .when()
                .post("/users")
                .then()
                .statusCode(201)
                .spec(Spec.getResponseSpec())
                .log().all()
                .body("id", Matchers.instanceOf(Integer.class));
    }

    @Test
    @DisplayName("Update user")
    public void testUpdateUser() {
        User user = User.builder()
                .username("test_username")
                .email("test@mail.ru")
                .password("password123")
                .build();

        Integer testId = 1;

        given()
                .spec(Spec.getRequestSpec())
                .pathParam("id", testId)
                .body(user)
                .when()
                .put("/users/{id}")
                .then()
                .spec(Spec.getResponseSpec())
                .statusCode(200)
                .log().all()
                .body("username", Matchers.is(user.getUsername()))
                .body("email", Matchers.is(user.getEmail()))
                .body("password", Matchers.is(user.getPassword()));
    }

    @Test
    @DisplayName("Delete user")
    public void testDeleteUser() {
        Integer testId = 1;

        given()
                .spec(Spec.getRequestSpec())
                .pathParam("id", testId)
                .when()
                .delete("/users/{id}")
                .then()
                .spec(Spec.getResponseSpec())
                .statusCode(200)
                .log().all()
                .body("$", not(isEmptyOrNullString()));
    }

}
