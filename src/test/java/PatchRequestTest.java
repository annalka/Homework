import io.restassured.response.Response;
import org.junit.jupiter.api.Test;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

class PatchRequestTest extends BaseApiTest {
    @Test
    void testPatchRequest() {
        String requestBody = "{\"partialUpdate\": \"newValue\"}";

        Response response = given()
                .contentType("application/json")
                .body(requestBody)
                .when()
                .patch("/patch")
                .then()
                .statusCode(200)
                .extract().response();

        response.then()
                .body("data.partialUpdate", equalTo("newValue"));
    }
}

