package ru.finalproject.pages;

import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.ex.UIAssertionError;
import io.qameta.allure.Step;
import ru.finalproject.models.User;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.$;

public class RegistrationPage extends BasePage<RegistrationPage> {

    // Форма регистрации — это попап внутри страницы /login, а не отдельная страница.
    // Прямой переход на /registration его не открывает, поэтому открываем /login и кликаем "Нет аккаунта".
    private static final String PATH = "/login";

    private final SelenideElement emailInput       = $("[name='email']");
    private final SelenideElement passwordInput    = $("[name='password']");
    private final SelenideElement confirmInput     = $("[name='submitPassword']");
    // CSS Modules генерирует классы с хэшем — ищем по префиксу через [class*='...'],
    // чтобы селектор не сломался после пересборки фронтенда
    private final SelenideElement submitButton     = $("[class*='popUp_shell'] button[type='submit']");
    private final SelenideElement errorMessage     = $("[class*='input_span']");
    // После успешной регистрации SPA автоматически выполняет вход — появляется кнопка меню пользователя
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
