package praktikum.client;

import io.restassured.response.Response;
import praktikum.config.RestAssuredConfig;
import praktikum.models.User;

import static io.restassured.RestAssured.given;

public class UserClient {

    private static final String REGISTER_PATH = "/api/auth/register";
    private static final String LOGIN_PATH = "/api/auth/login";
    private static final String USER_PATH = "/api/auth/user";

    public Response createUser(User user) {
        return given()
                .spec(RestAssuredConfig.getBaseSpec())
                .body(user)
                .when()
                .post(REGISTER_PATH);
    }

    public Response loginUser(User user) {
        return given()
                .spec(RestAssuredConfig.getBaseSpec())
                .body(user)
                .when()
                .post(LOGIN_PATH);
    }

    public Response deleteUser(String accessToken) {
        return given()
                .spec(RestAssuredConfig.getBaseSpec())
                .header("Authorization", accessToken)
                .when()
                .delete(USER_PATH);
    }

    public Response getUser(String accessToken) {
        return given()
                .spec(RestAssuredConfig.getBaseSpec())
                .header("Authorization", accessToken)
                .when()
                .get(USER_PATH);
    }
}
