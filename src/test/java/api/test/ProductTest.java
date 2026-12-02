package api.test;

import api.models.Product;
import api.spec.Spec;
import io.restassured.common.mapper.TypeRef;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.empty;
import static org.junit.jupiter.api.Assertions.*;

public class ProductTest {
    @Test
    @DisplayName("Get list products")
    public void testGettingListProducts() {
        List<Product> products = given()
                    .spec(Spec.getRequestSpec())
                .when()
                    .get("/products")
                .then()
                    .spec(Spec.getResponseSpec())
                    .statusCode(200)
                    .log().all()
                    .extract()
                    .as(new TypeRef<List<Product>>() {});
        assertFalse(products.isEmpty());
    }

    @Test
    @DisplayName("Get list product by id")
    public void testGettingProductById() {

        Integer testId = 1;

        Product product = given()
                .spec(Spec.getRequestSpec())
                .pathParam("id", testId)
                .when()
                .get("/products/{id}")
                .then()
                .spec(Spec.getResponseSpec())
                .statusCode(200)
                .log().all()
                .extract()
                .as(Product.class);
        assertEquals(1, (int) product.getId());
        assertEquals("Fjallraven - Foldsack No. 1 Backpack, Fits 15 Laptops", product.getTitle());
        assertEquals(109.95, product.getPrice());
    }

    @Test
    @DisplayName("Get list product by id")
    public void testGettingProductByFakeId() {

        Integer testId = 9999;

        given()
                .spec(Spec.getRequestSpec())
                .pathParam("id", testId)
                .when()
                .get("/products/{id}")
                .then()
                .spec(Spec.getResponseSpec())
                .statusCode(200)
                .body(org.hamcrest.Matchers.blankOrNullString());
    }

}
