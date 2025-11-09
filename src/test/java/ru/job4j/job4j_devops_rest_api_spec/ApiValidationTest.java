package ru.job4j.job4j_devops_rest_api_spec;
import com.atlassian.oai.validator.restassured.OpenApiValidationFilter;
import io.restassured.RestAssured;
import org.junit.Test;

public class ApiValidationTest {

    private static final String SWAGGER = "src/main/java/ru/job4j/job4j_devops_rest_api_spec/swagger.yaml";
    private static final OpenApiValidationFilter validationFilter =
            new OpenApiValidationFilter(SWAGGER);

    @Test
    public void testGetResults() {
        RestAssured.given()
                .filter(validationFilter)
                .when()
                .get("http://localhost:8080/calc/")
                .then()
                .assertThat()
                .statusCode(200);
    }

    @Test
    public void testSummarise() {
        RestAssured.given()
                .filter(validationFilter)
                .when()
                .post("http://localhost:8080//calc/summarise")
                .then()
                .assertThat()
                .statusCode(200);
    }
}
