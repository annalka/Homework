import io.restassured.response.Response;
import org.junit.jupiter.api.Test;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

class PostRequestTest extends BaseApiTest {

    @Test
    void testPostRequest() {
        String requestBody = "{\"key1\": \"value1\", \"key2\": \"value2\"}";

        Response response = given()
                .log().body()
                .contentType("application/json")
                .body(requestBody)
                .when()
                .post("/post")
                .then()
                .statusCode(200)
                .extract().response();

        response.then()
                .body("data.key1", equalTo("value1"))
                .body("data.key2", equalTo("value2"))
                .body("headers.content-type", equalTo("application/json"));
    }
}

