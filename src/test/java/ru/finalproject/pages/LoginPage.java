package ru.finalproject.pages;

import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.ex.UIAssertionError;
import io.qameta.allure.Step;
import ru.finalproject.models.User;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;

public class LoginPage extends BasePage<LoginPage> {

    private static final String PATH = "/login";

    private final SelenideElement emailInput    = $("[name='email']");
    private final SelenideElement passwordInput = $("[name='password']");
    // CSS-классы в проекте генерируются с хэшем (CSS Modules). Селектор [class*='...']
    // ищет по префиксу имени класса и не сломается при пересборке фронтенда.
    private final SelenideElement submitButton  = $("[class*='popUp_shell'] button[type='submit']");
    private final SelenideElement userMenu      = $("button.btnSmall");
    private final SelenideElement errorMessage  = $("[class*='input_span']");

    @Override
    protected String path() {
        return PATH;
    }

    @Step("Авторизоваться под пользователем {user}")
    public LoginPage login(User user) {
        open();
        emailInput.shouldBe(visible).setValue(user.getEmail());
        passwordInput.setValue(user.getPassword());
        submitButton.click();
        // Ждём появления меню пользователя — только после этого сессия считается открытой
        userMenu.shouldBe(visible);
        return this;
    }

    public boolean isLoggedIn() {
        try {
            userMenu.shouldBe(visible);
            return true;
        } catch (UIAssertionError e) {
            return false;
        }
    }

    public boolean isErrorShown() {
        try {
            errorMessage.shouldBe(visible);
            return true;
        } catch (UIAssertionError e) {
            return false;
        }
    }
}
