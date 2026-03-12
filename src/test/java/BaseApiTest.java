import io.restassured.RestAssured;
import org.junit.jupiter.api.BeforeEach;

public abstract class BaseApiTest {
    @BeforeEach
    void setUp() {
        RestAssured.baseURI = "https://postman-echo.com";
    }
}


