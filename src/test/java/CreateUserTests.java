import io.qameta.allure.junit4.DisplayName;
import io.restassured.response.ValidatableResponse;
import models.User;
import org.apache.commons.lang3.RandomStringUtils;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import steps.UserSteps;

import static org.hamcrest.CoreMatchers.is;

public class CreateUserTests {

    private User user;
    private UserSteps userSteps = new UserSteps();
    private ValidatableResponse registrationResponse;

    @Before
    public void startUp() {
        user = new User();
        user.setEmail(RandomStringUtils.randomAlphabetic(12) + "@mail.ru");
        user.setPassword(RandomStringUtils.randomAlphabetic(10));
        user.setName(RandomStringUtils.randomAlphabetic(8));
    }

    @Test
    @DisplayName("Создание уникального пользователя POST /api/auth/register")
    public  void shouldCreateNewUser() {
        registrationResponse = userSteps.createUser(user);
        user.setAccessToken(registrationResponse.extract().body().path("accessToken"));
        registrationResponse.statusCode(200)
                .body("success", is(true));
    }

    @Test
    @DisplayName("Создание пользователя, который уже зарегистрирован POST /api/auth/register")
    public void shouldNotCreateCloneUser(){
        registrationResponse = userSteps.createUser(user);
        user.setAccessToken(registrationResponse.extract().body().path("accessToken"));
        userSteps.createUser(user)
                .statusCode(403)
                .body("success", is(false))
                .body("message", is("User already exists"));
    }

    @Test
    @DisplayName("Создание пользователя без email POST /api/auth/register")
    public void shouldNotCreateUserWithoutEmail() {
        user.setEmail("");
        userSteps.createUser(user)
                .statusCode(403)
                .body("success", is(false))
                .body("message", is("Email, password and name are required fields"));
    }

    @Test
    @DisplayName("Создание пользователя без password POST /api/auth/register")
    public void shouldNotCreateUserWithoutPassword() {
        user.setPassword("");
        userSteps.createUser(user)
                .statusCode(403)
                .body("success", is(false))
                .body("message", is("Email, password and name are required fields"));
    }

    @Test
    @DisplayName("Создание пользователя без name POST /api/auth/register")
    public void shouldNotCreateUserWithoutName() {
        user.setName("");
        userSteps.createUser(user)
                .statusCode(403)
                .body("success", is(false))
                .body("message", is("Email, password and name are required fields"));
    }

    @After
    public void tearDown() {
        userSteps.deleteUser(user);
    }
}
