package steps;

import io.restassured.http.ContentType;
import io.restassured.response.ValidatableResponse;
import models.Order;
import models.User;

import static config.RestConfig.HOST;
import static io.restassured.RestAssured.given;

public class OrderSteps {

    public static final String ORDERS = "/api/orders";

    //создание ордера с авторизацией
    public ValidatableResponse createOrder(User user, Order order) {
        return given()
                .header("Authorization",user.getAccessToken())
                .baseUri(HOST)
                .contentType(ContentType.JSON)
                .body(order)
                .when()
                .post(ORDERS)
                .then();
    }

    //создание ордера без авторизацией
    public ValidatableResponse createOrderWithoutAuthorization(Order order) {
        return given()
                .baseUri(HOST)
                .contentType(ContentType.JSON)
                .body(order)
                .when()
                .post(ORDERS)
                .then();
    }
}
