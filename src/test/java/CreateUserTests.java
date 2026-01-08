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

    //создать уникального пользователя;
    @Test
    public  void shouldCreateNewUser() {
        registrationResponse = userSteps.createUser(user);
        user.setAccessToken(registrationResponse.extract().body().path("accessToken"));
        registrationResponse.statusCode(200)
                .body("success", is(true));
    }

    //создать пользователя, который уже зарегистрирован;
    @Test
    public void shouldNotCreateCloneUser(){
        registrationResponse = userSteps.createUser(user);
        user.setAccessToken(registrationResponse.extract().body().path("accessToken"));
        userSteps.createUser(user)
                .statusCode(403)
                .body("success", is(false));

    }

    //создать пользователя без email
    @Test
    public void shouldNotCreateUserWithoutEmail() {
        user.setEmail("");
        userSteps.createUser(user)
                .statusCode(403)
                .body("success", is(false));
    }

    //создать пользователя без password
    @Test
    public void shouldNotCreateUserWithoutPassword() {
        user.setPassword("");
        userSteps.createUser(user)
                .statusCode(403)
                .body("success", is(false));
    }

    //создать пользователя без name
    @Test
    public void shouldNotCreateUserWithoutName() {
        user.setName("");
        userSteps.createUser(user)
                .statusCode(403)
                .body("success", is(false));
    }

    @After
    public void tearDown() {
        userSteps.deleteUser(user);
    }
}
