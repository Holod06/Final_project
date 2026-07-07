package ru.finalproject.steps;

import io.cucumber.java.ru.Дано;
import io.cucumber.java.ru.Когда;
import io.cucumber.java.ru.Тогда;
import ru.finalproject.api.UserApiClient;
import ru.finalproject.context.TestContext;
import ru.finalproject.models.User;
import ru.finalproject.pages.LoginPage;
import ru.finalproject.utils.TestDataGenerator;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class AuthSteps {

    private final TestContext context;
    private final UserApiClient userApi = new UserApiClient();
    private final LoginPage loginPage = new LoginPage();

    public AuthSteps(TestContext context) {
        this.context = context;
    }

    @Дано("пользователь зарегистрирован через API")
    public void userRegisteredViaApi() {
        User user = TestDataGenerator.uniqueUser();
        userApi.createUser(user);
        context.setCurrentUser(user);
    }

    @Когда("пользователь авторизуется через UI")
    public void loginViaUi() {
        loginPage.login(context.getCurrentUser());
    }

    @Тогда("пользователь успешно авторизован")
    public void userIsLoggedIn() {
        assertTrue(loginPage.isLoggedIn(),
                "Ожидалось, что пользователь авторизован, но признака входа нет");
    }
}
