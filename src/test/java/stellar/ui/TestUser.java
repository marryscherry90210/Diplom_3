package stellar.ui;

import io.restassured.config.HttpClientConfig;
import io.restassured.config.RestAssuredConfig;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import java.util.Map;
import java.util.UUID;

import static io.restassured.RestAssured.given;
import static io.restassured.http.ContentType.JSON;
import static org.hamcrest.Matchers.is;
import static org.hamcrest.Matchers.startsWith;

final class TestUser {
    final String name = "Stellar QA";
    final String email = "ui-" + UUID.randomUUID() + "@example.com";
    final String password;
    private String token;

    TestUser(String password) {
        this.password = password;
    }

    void registerForLoginTest() {
        Response response = request().body(Map.of("name", name, "email", email, "password", password))
                .post("/api/auth/register");
        if (response.statusCode() == 200) {
            token = response.path("accessToken");
        }
        response.then().statusCode(200).body("success", is(true), "accessToken", startsWith("Bearer "));
    }

    void delete(boolean registrationAttempted) {
        if (token == null && registrationAttempted) {
            Response response = request().body(Map.of("email", email, "password", password))
                    .post("/api/auth/login");
            if (response.statusCode() == 401) {
                return;
            }
            response.then().statusCode(200).body("accessToken", startsWith("Bearer "));
            token = response.path("accessToken");
        }
        if (token != null) {
            request().header("Authorization", token).delete("/api/auth/user")
                    .then().statusCode(202).body("success", is(true));
        }
    }

    private RequestSpecification request() {
        return given().baseUri(UiTest.BASE_URL).contentType(JSON)
                .config(RestAssuredConfig.config().httpClient(HttpClientConfig.httpClientConfig()
                        .setParam("http.connection.timeout", 10_000)
                        .setParam("http.socket.timeout", 15_000)));
    }
}
