import io.qameta.allure.junit4.DisplayName;
import io.restassured.response.ValidatableResponse;
import models.User;
import org.apache.commons.lang3.RandomStringUtils;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import steps.UserSteps;

import static org.hamcrest.CoreMatchers.is;

public class LoginUserTests {

    private User user;
    private UserSteps userSteps = new UserSteps();
    private ValidatableResponse registrationResponse;

    @Before
    public void startUp() {
        user = new User();
        user.setEmail(RandomStringUtils.randomAlphabetic(12) + "@mail.ru");
        user.setPassword(RandomStringUtils.randomAlphabetic(10));
        user.setName(RandomStringUtils.randomAlphabetic(8));
        registrationResponse = userSteps.createUser(user);
        user.setAccessToken(registrationResponse.extract().body().path("accessToken"));
    }

    @Test
    @DisplayName("Вход под существующим пользователем POST /api/auth/login")
    public void shouldLoginUserTest() {
        userSteps.loginUser(user)
                .statusCode(200)
                .body("success", is(true));
    }

    @Test
    @DisplayName("Вход с неверным логином POST /api/auth/login")
    public void shouldNotLoginUserWithAnotherLoginTest() {
        user.setEmail(RandomStringUtils.randomAlphabetic(12) + "@mail.ru");
        userSteps.loginUser(user)
                .statusCode(401)
                .body("message", is("email or password are incorrect"));
    }

    @Test
    @DisplayName("Вход с неверным паролем POST /api/auth/login")
    public void shouldNotLoginUserWithAnotherPasswordTest() {
        user.setPassword(RandomStringUtils.randomAlphabetic(10));
        userSteps.loginUser(user)
                .statusCode(401)
                .body("message", is("email or password are incorrect"));
    }

    @After
    public void tearDown() {
        userSteps.deleteUser(user);
    }
}
