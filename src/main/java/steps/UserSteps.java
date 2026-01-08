package steps;

import io.restassured.http.ContentType;
import io.restassured.response.ValidatableResponse;
import models.User;

import static config.RestConfig.HOST;
import static io.restassured.RestAssured.given;


public class UserSteps {

    public static final String REGISTRATION = "/api/auth/register";
    public static final String LOGIN = "/api/auth/login";
    public static final String USER = "/api/auth/user";

    //создание пользователя
    public ValidatableResponse createUser(User user) {
        return given()
                .baseUri(HOST)
                .contentType(ContentType.JSON)
                .body(user)
                .when()
                .post(REGISTRATION)
                .then();
    }

    //авторизация пользователя
    public ValidatableResponse loginUser(User user) {

        return given()
                .baseUri(HOST)
                .contentType(ContentType.JSON)
                .body(user)
                .when()
                .post(LOGIN)
                .then();

    }

    //удаление пользователя
    public ValidatableResponse deleteUser(User user) {
        if (user.getAccessToken() != null){
            return given()
                    .header("Authorization",user.getAccessToken())
                    .baseUri(HOST)
                    .when()
                    .delete(USER)
                    .then();
        } else {
            return null;
        }
    }
}
