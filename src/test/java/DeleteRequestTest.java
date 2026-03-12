import io.restassured.response.Response;
import org.junit.jupiter.api.Test;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

class DeleteRequestTest extends BaseApiTest {

    @Test
    void testDeleteRequest() {
        Response response = given()
                .queryParam("param", "value")
                .when()
                .delete("/delete")
                .then()
                .statusCode(200)
                .extract().response();

        response.then()
                .body("args.param", equalTo("value"));
    }
}

