package api.test;

import api.models.carts.Cart;
import api.models.products.Product;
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
import static org.junit.jupiter.api.Assertions.*;

@Feature("Carts")
public class CartTest {

    private final Integer positiveTestId = 1;
    private final Integer badTestId = 99999;

    private final Product positiveProduct = Product.builder()
            .id(1)
            .title("Test product")
            .price(100.)
            .category("Test category")
            .image("test_image.jpg")
            .description("Test description")
            .build();

    private final Cart positiveCart = Cart.builder()
            .userId(1)
            .products(List.of(positiveProduct))
            .build();

    private void checkCart(Cart cart) {
        assertInstanceOf(Integer.class, cart.getId());
        assertInstanceOf(Integer.class, cart.getUserId());
        assertNotNull(cart.getProducts());
        assertFalse(cart.getProducts().isEmpty());

        for (Product product : cart.getProducts()) {
            assertInstanceOf(Integer.class, product.getId());
            assertInstanceOf(String.class, product.getTitle());
            assertInstanceOf(Double.class, product.getPrice());
            assertInstanceOf(String.class, product.getDescription());
            assertInstanceOf(String.class, product.getCategory());
            assertInstanceOf(String.class, product.getImage());
        }
    }

    @Test
    @Story("Get all carts")
    @Severity(SeverityLevel.NORMAL)
    @DisplayName("Get list products")
    public void testGetListCart() {
        List<Cart> carts = given()
                .spec(Spec.getRequestSpec())
                .when()
                .get("/carts")
                .then()
                .log().all()
                .statusCode(200)
                .extract()
                .as(new TypeRef<List<Cart>>() {});

        for (Cart cart : carts) {
            checkCart(cart);
        }
    }

    @Test
    @Story("Get cart by id")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("Get cart by id")
    public void testGetCartById() {
        Cart cart = given()
                .spec(Spec.getRequestSpec())
                .pathParam("id", positiveTestId)
                .when()
                .get("/carts/{id}")
                .then()
                .log().all()
                .spec(Spec.getResponseSpec())
                .statusCode(200)
                .extract()
                .as(Cart.class);

        checkCart(cart);
    }

    @Test
    @Story("Get cart with wrong id")
    @Severity(SeverityLevel.NORMAL)
    @DisplayName("Get cart with wrong id")
    public void testGetCartWithWrongId() {
        given()
                .spec(Spec.getRequestSpec())
                .pathParam("id", badTestId)
                .when()
                .get("/carts/{id}")
                .then()
                .log().all()
                .spec(Spec.getResponseSpec())
                .statusCode(404);
    }

    @Test
    @Story("Create cart")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("Create cart")
    public void testCreateCart() {
        Cart cart = given()
                .spec(Spec.getRequestSpec())
                .body(positiveCart)
                .when()
                .post("/carts")
                .then()
                .spec(Spec.getResponseSpec())
                .log().all()
                .statusCode(201)
                .extract()
                .as(Cart.class);

        checkCart(cart);
    }

    @Test
    @Story("Delete cart")
    @Severity(SeverityLevel.NORMAL)
    @DisplayName("Delete cart with id")
    public void testDeleteCartWithId() {
        given()
                .spec(Spec.getRequestSpec())
                .pathParam("id", positiveTestId)
                .when()
                .delete("/carts/{id}")
                .then()
                .spec(Spec.getResponseSpec())
                .log().all()
                .statusCode(200);
    }

    @Test
    @Story("Delete cart with wrong id")
    @Severity(SeverityLevel.MINOR)
    @DisplayName("Delete cart with wrong id")
    public void testDeleteCartWithWrongId() {
        String cart = given()
                .spec(Spec.getRequestSpec())
                .pathParam("id", badTestId)
                .when()
                .delete("/carts/{id}")
                .then()
                .log().all()
                .statusCode(200)
                .extract()
                .asString();

        assertEquals("null", cart);
    }

    @Test
    @Story("Update cart with bad id")
    @Severity(SeverityLevel.MINOR)
    @DisplayName("Update cart with bad id")
    public void testUpdateCartWithBadId() {
        Cart cart = given()
                .spec(Spec.getRequestSpec())
                .body(positiveCart)
                .pathParam("id", badTestId)
                .when()
                .put("/carts/{id}")
                .then()
                .log().all()
                .statusCode(200)
                .extract()
                .as(Cart.class);

        checkCart(cart);
    }

    @Test
    @Story("Update cart")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("Update cart")
    public void testUpdateCart() {
        Cart cart = given()
                .spec(Spec.getRequestSpec())
                .body(positiveCart)
                .pathParam("id", positiveTestId)
                .when()
                .put("/carts/{id}")
                .then()
                .log().all()
                .statusCode(200)
                .extract()
                .as(Cart.class);

        checkCart(cart);
    }
}