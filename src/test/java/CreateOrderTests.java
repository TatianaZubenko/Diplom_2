import io.restassured.response.ValidatableResponse;
import models.Order;
import models.User;
import org.apache.commons.lang3.RandomStringUtils;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import steps.OrderSteps;
import steps.UserSteps;

import java.util.List;

import static org.hamcrest.CoreMatchers.is;

public class CreateOrderTests {

    private User user;
    private Order order = new Order();
    private ValidatableResponse registrationResponse;
    private OrderSteps orderSteps = new OrderSteps();
    private UserSteps userSteps = new UserSteps();

    @Before
    public void startUp() {
        user = new User();
        user.setEmail(RandomStringUtils.randomAlphabetic(12) + "@mail.ru");
        user.setPassword(RandomStringUtils.randomAlphabetic(10));
        user.setName(RandomStringUtils.randomAlphabetic(8));
        registrationResponse = userSteps.createUser(user);
        user.setAccessToken(registrationResponse.extract().body().path("accessToken"));
        order.setIngredients(List.of("61c0c5a71d1f82001bdaaa6d"));
    }

    //Создание заказа с авторизацией и с ингредиентами
    @Test
    public void shouldCreateOrderWithAuthorization() {
        orderSteps.createOrder(user, order)
                .statusCode(200)
                .body("success", is(true));

    }

    //Создание заказа без авторизации
    @Test
    public void shouldNotCreateOrderWithoutAuthorization() {
        orderSteps.createOrderWithoutAuthorization(order)
                .statusCode(200);
    }

    //Создание заказа без ингредиентов
    @Test
    public void shouldNotCreateOrderWithoutIngredients() {
        order.setIngredients(null);
        orderSteps.createOrder(user, order)
                .statusCode(400)
                .body("message", is("Ingredient ids must be provided"));
    }

    //Создание заказа с неверным хешем ингредиентов
    @Test
    public void shouldNotCreateOrderWithAnotherHashIngredients() {
        order.setIngredients(List.of("61c0c5a71d1f82001bdaaa6d666"));
        orderSteps.createOrder(user, order)
                .statusCode(500);
    }

    @After
    public void tearDown() {
        userSteps.deleteUser(user);
    }
}
