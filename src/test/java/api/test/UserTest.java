package api.test;

import api.models.User;
import api.spec.Spec;
import io.restassured.common.mapper.TypeRef;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static io.restassured.RestAssured.given;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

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
}
