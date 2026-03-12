import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import io.restassured.response.Response;
import org.junit.jupiter.api.Test;

class PutRequestTest extends BaseApiTest {
    @Test
    void testPutRequest() {
        String requestBody = "{\"updatedKey\": \"updatedValue\"}";

        Response response = given()
                .log().body()
                .contentType("application/json")
                .body(requestBody)
                .when()
                .put("/put")
                .then()
                .statusCode(200)
                .extract().response();

        response.then()
                .body("data.updatedKey", equalTo("updatedValue"));
    }
}
