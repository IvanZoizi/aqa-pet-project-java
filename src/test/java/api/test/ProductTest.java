package api.test;

import api.models.products.CreateProductRequest;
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
import static org.hamcrest.Matchers.*;
import static org.junit.jupiter.api.Assertions.*;

@Feature("Products")
public class ProductTest {

    private final Integer positiveTestId = 1;
    private final Integer badTestId = 9999;

    private final CreateProductRequest request = CreateProductRequest.builder()
            .title("Test product")
            .price(100.)
            .category("Test category")
            .image("test_image.jpg")
            .description("Test description")
            .build();

    @Test
    @Story("Get all products")
    @Severity(SeverityLevel.NORMAL)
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

        for (Product product : products) {
            assertInstanceOf(Integer.class, product.getId());
            assertInstanceOf(String.class, product.getTitle());
            assertInstanceOf(Double.class, product.getPrice());
            assertInstanceOf(String.class, product.getDescription());
            assertInstanceOf(String.class, product.getCategory());
            assertInstanceOf(String.class, product.getImage());
        }
    }

    @Test
    @Story("Get product by id")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("Get product by id")
    public void testGettingProductById() {
        given()
                .spec(Spec.getRequestSpec())
                .pathParam("id", positiveTestId)
                .when()
                .get("/products/{id}")
                .then()
                .spec(Spec.getResponseSpec())
                .statusCode(200)
                .body("id", notNullValue())
                .body("title", not(emptyOrNullString()))
                .body("price", instanceOf(Double.class))
                .body("description", notNullValue())
                .body("category", not(emptyOrNullString()))
                .body("image", not(emptyOrNullString()));
    }

    @Test
    @Story("Get product by wrong id")
    @Severity(SeverityLevel.NORMAL)
    @DisplayName("Get product by wrong id")
    public void testGettingProductByWrongId() {
        String body = given()
                .spec(Spec.getRequestSpec())
                .pathParam("id", badTestId)
                .when()
                .get("/products/{id}")
                .then()
                .spec(Spec.getResponseSpec())
                .statusCode(200)
                .extract()
                .asString();

        assertEquals("null", body);
    }

    @Test
    @Story("Create product")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("Create product")
    public void createProduct() {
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

        assertEquals(request.getTitle(), product.getTitle());
        assertEquals(request.getPrice(), product.getPrice());
        assertEquals(request.getCategory(), product.getCategory());
        assertEquals(request.getImage(), product.getImage());
        assertEquals(request.getDescription(), product.getDescription());
    }

    @Test
    @Story("Delete product")
    @Severity(SeverityLevel.NORMAL)
    @DisplayName("Delete product")
    public void deleteProduct() {
        given()
                .spec(Spec.getRequestSpec())
                .pathParam("id", positiveTestId)
                .when()
                .delete("/products/{id}")
                .then()
                .spec(Spec.getResponseSpec())
                .log().all()
                .statusCode(200)
                .body("id", equalTo(positiveTestId));
    }

    @Test
    @Story("Delete product with wrong id")
    @Severity(SeverityLevel.MINOR)
    @DisplayName("Delete product with wrong id")
    public void deleteProductWrongId() {
        String body = given()
                .spec(Spec.getRequestSpec())
                .pathParam("id", badTestId)
                .when()
                .delete("/products/{id}")
                .then()
                .spec(Spec.getResponseSpec())
                .log().all()
                .statusCode(200)
                .extract()
                .asString();

        assertEquals("", body);
    }

    @Test
    @Story("Update product")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("Put product")
    public void putProduct() {
        Product product = given()
                .spec(Spec.getRequestSpec())
                .pathParam("id", positiveTestId)
                .body(request)
                .when()
                .put("/products/{id}")
                .then()
                .spec(Spec.getResponseSpec())
                .log().all()
                .statusCode(200)
                .extract()
                .as(Product.class);

        assertEquals(positiveTestId, product.getId());
        assertEquals(request.getTitle(), product.getTitle());
        assertEquals(request.getDescription(), product.getDescription());
    }

    @Test
    @Story("Update product with wrong id")
    @Severity(SeverityLevel.MINOR)
    @DisplayName("Put product with wrong Id")
    public void putProductWithWrongId() {
        Product product = given()
                .spec(Spec.getRequestSpec())
                .pathParam("id", badTestId)
                .body(request)
                .when()
                .put("/products/{id}")
                .then()
                .spec(Spec.getResponseSpec())
                .log().all()
                .statusCode(200)
                .extract()
                .as(Product.class);

        assertEquals(request.getTitle(), product.getTitle());
        assertEquals(request.getDescription(), product.getDescription());
    }
}