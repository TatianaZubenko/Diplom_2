package steps;

import io.restassured.http.ContentType;
import io.restassured.response.ValidatableResponse;
import models.User;

import static io.restassured.RestAssured.given;


public class UserSteps {

    //создание пользователя
    public ValidatableResponse createUser(User user) {
        return given()
                .baseUri("https://stellarburgers.education-services.ru")
                .contentType(ContentType.JSON)
                .body(user)
                .when()
                .post("/api/auth/register")
                .then();
    }

    //авторизация пользователя
    public ValidatableResponse loginUser(User user) {

        return given()
                .baseUri("https://stellarburgers.education-services.ru")
                .contentType(ContentType.JSON)
                .body(user)
                .when()
                .post("/api/auth/login")
                .then();

    }

    //удаление пользователя
    public ValidatableResponse deleteUser(User user) {
        if (user.getAccessToken() != null){
            return given()
                    .header("Authorization",user.getAccessToken())
                    .baseUri("https://stellarburgers.education-services.ru")
                    .when()
                    .delete("/api/auth/user")
                    .then();
        } else {
            return null;
        }
    }
}
