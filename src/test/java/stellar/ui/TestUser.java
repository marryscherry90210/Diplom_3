package stellar.ui;

import io.qameta.allure.Step;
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

public final class TestUser {
    private final String id = UUID.randomUUID().toString();
    private final String name = "Stellar QA " + id.substring(0, 8);
    private final String email = "ui-" + id + "@example.com";
    private final String password;
    private String token;
    private boolean registrationAttempted;
    private boolean registrationConfirmed;

    TestUser(int passwordLength) {
        password = "Qa" + id.replace("-", "").substring(0, passwordLength - 2);
    }

    public String name() {
        return name;
    }

    public String email() {
        return email;
    }

    public String password() {
        return password;
    }

    @Override
    public String toString() {
        return "Тестовый пользователь";
    }

    void markRegistrationAttempted() {
        registrationAttempted = true;
    }

    void markRegistrationConfirmed() {
        registrationConfirmed = true;
    }

    @Step("Создать тестового пользователя через API")
    void registerViaApi() {
        markRegistrationAttempted();
        Response response = request().body(Map.of("name", name, "email", email, "password", password))
                .post("/api/auth/register");
        if (response.statusCode() == 200) {
            markRegistrationConfirmed();
            token = response.path("accessToken");
        }
        response.then().statusCode(200).body("success", is(true), "accessToken", startsWith("Bearer "));
    }

    @Step("Удалить созданного тестового пользователя через API")
    void deleteIfRegistered() {
        if (token == null && registrationAttempted) {
            Response response = request().body(Map.of("email", email, "password", password))
                    .post("/api/auth/login");
            if (response.statusCode() == 401 && !registrationConfirmed) {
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
