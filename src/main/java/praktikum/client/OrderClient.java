package praktikum.client;

import io.qameta.allure.Step;
import io.restassured.response.Response;
import praktikum.config.RestAssuredConfig;
import praktikum.models.Order;

import static io.restassured.RestAssured.given;

public class OrderClient {

    private static final String ORDERS_PATH = "/api/orders";
    private static final String INGREDIENTS_PATH = "/api/ingredients";

    @Step("Создать заказ с авторизацией")
    public Response createOrder(Order order, String accessToken) {
        return given()
                .spec(RestAssuredConfig.getBaseSpec())
                .header("Authorization", accessToken)
                .body(order)
                .when()
                .post(ORDERS_PATH);
    }

    @Step("Создать заказ без авторизации")
    public Response createOrderWithoutAuth(Order order) {
        return given()
                .spec(RestAssuredConfig.getBaseSpec())
                .body(order)
                .when()
                .post(ORDERS_PATH);
    }

    @Step("Получить список ингредиентов")
    public Response getIngredients() {
        return given()
                .spec(RestAssuredConfig.getBaseSpec())
                .when()
                .get(INGREDIENTS_PATH);
    }

    @Step("Получить ID первого ингредиента")
    public String getFirstIngredientId() {
        Response response = getIngredients();
        return response.jsonPath().getString("data[0]._id");
    }

    @Step("Получить ID второго ингредиента")
    public String getSecondIngredientId() {
        Response response = getIngredients();
        return response.jsonPath().getString("data[1]._id");
    }

    @Step("Получить список валидных ID ингредиентов")
    public java.util.List<String> getValidIngredientIds() {
        Response response = getIngredients();
        return response.jsonPath().getList("data._id");
    }
}