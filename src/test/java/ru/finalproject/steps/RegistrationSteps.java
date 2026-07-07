package ru.finalproject.steps;

import io.cucumber.java.ru.Дано;
import io.cucumber.java.ru.Когда;
import io.cucumber.java.ru.Тогда;
import ru.finalproject.context.TestContext;
import ru.finalproject.models.User;
import ru.finalproject.pages.RegistrationPage;
import ru.finalproject.utils.TestDataGenerator;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Шаги сценариев регистрации.
 */
public class RegistrationSteps {

    private final TestContext context;
    private final RegistrationPage registrationPage = new RegistrationPage();

    public RegistrationSteps(TestContext context) {
        this.context = context;
    }

    @Дано("сгенерированы данные нового пользователя")
    public void generateNewUser() {
        context.setCurrentUser(TestDataGenerator.uniqueUser());
    }

    @Когда("пользователь регистрируется через UI")
    public void registerViaUi() {
        registrationPage.register(context.getCurrentUser());
    }

    @Тогда("регистрация проходит успешно")
    public void registrationIsSuccessful() {
        assertTrue(registrationPage.isRegistrationSuccessful(),
                "Ожидался признак успешной регистрации, но его нет");
    }

    @Когда("пользователь пытается зарегистрироваться повторно через UI с теми же данными")
    public void registerAgain() {
        User existing = context.getCurrentUser();
        registrationPage.register(existing);
    }

    @Тогда("отображается ошибка регистрации")
    public void registrationErrorIsShown() {
        assertTrue(registrationPage.isErrorShown(),
                "Ожидалась ошибка о существующем пользователе, но её нет");
    }
}
