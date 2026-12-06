package api.test;

import api.models.CreateProductRequest;
import api.models.Product;
import api.spec.Spec;
import io.restassured.common.mapper.TypeRef;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;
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
                .as(new TypeRef<List<Product>>() {
                });
        assertFalse(products.isEmpty());
    }

    @Test
    @DisplayName("Get list product by id")
    public void testGettingProductById() {

        Integer testId = 1;

        given()
                .spec(Spec.getRequestSpec())
                .pathParam("id", testId)
                .when()
                .get("/products/{id}")
                .then()
                .spec(Spec.getResponseSpec())
                .statusCode(200)
                .body("id", notNullValue())
                .body("title", not(emptyOrNullString()))
                .body("price", instanceOf(Number.class))
                .body("description", notNullValue())
                .body("category", not(emptyOrNullString()))
                .body("image", not(emptyOrNullString()));
    }

    @Test
    @DisplayName("Get list product by wrong id")
    public void testGettingProductByWrongId() {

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

    @Test
    @DisplayName("Create product")
    public void createProduct() {
        CreateProductRequest request = CreateProductRequest.builder()
                .title("Test product")
                .price(100.)
                .category("Test category")
                .image("test_image.jpg")
                .description("Test description")
                .build();

        Product product = given()
                .spec(Spec.getRequestSpec())
                .body(request)
                .when()
                .post("/products")
                .then()
                .spec(Spec.getResponseSpec())
                .statusCode(201)
                .log().all()
                .extract()
                .as(Product.class);

        assertEquals(product.getTitle(), request.getTitle());
        assertEquals(product.getPrice(), request.getPrice());
        assertEquals(product.getCategory(), request.getCategory());
        assertEquals(product.getImage(), request.getImage());
        assertEquals(product.getDescription(), request.getDescription());
    }

    @Test
    @DisplayName("Delete product")
    public void deleteProduct() {
        Integer testId = 1;

        given()
                .spec(Spec.getRequestSpec())
                .pathParam("id", testId)
                .when()
                .delete("/products/{id}")
                .then()
                .spec(Spec.getResponseSpec())
                .log().all()
                .statusCode(200)
                .body("id", equalTo(testId));
    }

    @Test
    @DisplayName("Delete product with wrong id")
    public void deleteProductWrongId() {
        Integer testId = 9999;

        given()
                .spec(Spec.getRequestSpec())
                .pathParam("id", testId)
                .when()
                .delete("/products/{id}")
                .then()
                .spec(Spec.getResponseSpec())
                .log().all()
                .statusCode(200)
                .body(is(emptyString()));
        ;
    }

    @Test
    @DisplayName("Put product")
    public void putProduct() {

        Integer testId = 1;

        CreateProductRequest productRequest = CreateProductRequest.builder()
                .title("Test Title")
                .description("Test description")
                .build();

        Product product = given()
                .spec(Spec.getRequestSpec())
                .pathParam("id", testId)
                .body(productRequest)
                .when()
                .put("/products/{id}")
                .then()
                .spec(Spec.getResponseSpec())
                .log().all()
                .statusCode(200)
                .extract()
                .as(Product.class);


        assertEquals(product.getId(), testId);
        assertEquals(product.getTitle(), productRequest.getTitle());
        assertEquals(product.getDescription(), productRequest.getDescription());
    }

    @Test
    @DisplayName("Put product with wrong Id")
    public void putProductWithWrongId() {
        Integer testId = 9999;


        CreateProductRequest productRequest = CreateProductRequest.builder()
                .title("Test Title")
                .description("Test description")
                .build();

        Product product = given()
                .spec(Spec.getRequestSpec())
                .pathParam("id", testId)
                .body(productRequest)
                .when()
                .put("/products/{id}")
                .then()
                .spec(Spec.getResponseSpec())
                .log().all()
                .statusCode(200)
                .extract()
                .as(Product.class);

        assertEquals(product.getId(), testId);
        assertEquals(product.getTitle(), productRequest.getTitle());
        assertEquals(product.getPrice(), productRequest.getPrice());
        assertEquals(product.getCategory(), productRequest.getCategory());
        assertEquals(product.getImage(), productRequest.getImage());
        assertEquals(product.getDescription(), productRequest.getDescription());
    }
}
