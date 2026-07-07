package ru.finalproject.pages;

import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.ex.UIAssertionError;
import io.qameta.allure.Step;
import ru.finalproject.models.User;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.$;

public class RegistrationPage extends BasePage<RegistrationPage> {

    // Попап регистрации показывается только после клика "Нет аккаунта" на /login.
    // Прямая навигация на /registration не открывает попап, поэтому path = /login.
    private static final String PATH = "/login";

    private final SelenideElement emailInput       = $("[name='email']");
    private final SelenideElement passwordInput    = $("[name='password']");
    private final SelenideElement confirmInput     = $("[name='submitPassword']");
    // Используем [class*=] вместо хэшированного CSS-модульного класса для устойчивости к пересборке фронта
    private final SelenideElement submitButton     = $("[class*='popUp_shell'] button[type='submit']");
    private final SelenideElement errorMessage     = $("[class*='input_span']");
    // Кнопка "Выйти" появляется после успешной регистрации и автологина
    private final SelenideElement successIndicator = $("button.btnSmall");
    private final SelenideElement noAccountButton  = $(byText("Нет аккаунта"));

    @Override
    protected String path() {
        return PATH;
    }

    @Override
    @Step("Открыть страницу регистрации")
    public RegistrationPage open() {
        super.open();
        noAccountButton.shouldBe(visible).click();
        return this;
    }

    @Step("Заполнить форму регистрации данными пользователя")
    public RegistrationPage fillForm(User user) {
        emailInput.shouldBe(visible).setValue(user.getEmail());
        passwordInput.setValue(user.getPassword());
        confirmInput.shouldBe(visible).setValue(user.getPassword());
        return this;
    }

    @Step("Отправить форму регистрации")
    public RegistrationPage submit() {
        submitButton.click();
        return this;
    }

    @Step("Зарегистрировать пользователя через UI")
    public RegistrationPage register(User user) {
        return open().fillForm(user).submit();
    }

    public boolean isRegistrationSuccessful() {
        try {
            successIndicator.shouldBe(visible);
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

    public String errorText() {
        return errorMessage.shouldBe(visible).getText();
    }
}
