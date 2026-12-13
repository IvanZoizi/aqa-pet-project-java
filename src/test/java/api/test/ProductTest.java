package api.test;

import api.models.products.CreateProductRequest;
import api.models.products.CreatedProduct;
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

    public void checkProduct(Product product) {
        assertInstanceOf(Integer.class, product.getId());
        assertInstanceOf(String.class, product.getTitle());
        assertInstanceOf(Double.class, product.getPrice());
        assertInstanceOf(String.class, product.getDescription());
        assertInstanceOf(String.class, product.getCategory());
        assertInstanceOf(String.class, product.getImage());
        assertInstanceOf(Double.class, product.getRating().getRate());
        assertInstanceOf(Integer.class, product.getRating().getCount());
    }

    public void checkCreatedProduct(CreatedProduct createdProduct) {
        assertInstanceOf(Integer.class, createdProduct.getId());
        assertInstanceOf(String.class, createdProduct.getTitle());
        assertInstanceOf(Double.class, createdProduct.getPrice());
        assertInstanceOf(String.class, createdProduct.getDescription());
        assertInstanceOf(String.class, createdProduct.getCategory());
        assertInstanceOf(String.class, createdProduct.getImage());
    }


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
            checkProduct(product);
        }
    }

    @Test
    @Story("Get product by id")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("Get product by id")
    public void testGettingProductById() {
        Product product = given()
                .spec(Spec.getRequestSpec())
                .pathParam("id", positiveTestId)
                .when()
                .get("/products/{id}")
                .then()
                .spec(Spec.getResponseSpec())
                .statusCode(200)
                .extract()
                .as(Product.class);
        checkProduct(product);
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

        assertEquals("", body);
    }

    @Test
    @Story("Create product")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("Create product")
    public void createProduct() {
        CreatedProduct product = given()
                .spec(Spec.getRequestSpec())
                .body(request)
                .when()
                .post("/products")
                .then()
                .spec(Spec.getResponseSpec())
                .statusCode(201)
                .log().all()
                .extract()
                .as(CreatedProduct.class);

        checkCreatedProduct(product);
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
        CreatedProduct product = given()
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
                .as(CreatedProduct.class);

        checkCreatedProduct(product);
    }

    @Test
    @Story("Update product with wrong id")
    @Severity(SeverityLevel.MINOR)
    @DisplayName("Put product with wrong Id")
    public void putProductWithWrongId() {
        CreatedProduct product = given()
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
                .as(CreatedProduct.class);

        checkCreatedProduct(product);
    }
}