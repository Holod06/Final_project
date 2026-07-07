package ru.finalproject.pages;

import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.ex.UIAssertionError;
import io.qameta.allure.Step;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static com.codeborne.selenide.Condition.exactText;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.WebDriverRunner.url;

public class AdvertCardPage {

    private final SelenideElement title      = $("h1.h1:not([class*='listing_exContact'])");
    private final SelenideElement editButton  = $(byText("Редактировать объявление"));
    private final SelenideElement deleteButton = $(byText("Удалить"));

    @Step("Проверить заголовок объявления: '{expected}'")
    public void verifyTitle(String expected) {
        title.shouldBe(visible).shouldHave(exactText(expected));
    }

    @Step("Извлечь id объявления из URL")
    public String extractIdFromUrl() {
        Matcher m = Pattern.compile("/listing/([\\w-]+)").matcher(url());
        if (!m.find()) {
            throw new IllegalStateException(
                    "Не удалось извлечь id объявления из URL: " + url());
        }
        return m.group(1);
    }

    @Step("Перейти к редактированию объявления")
    public AdvertFormPage clickEdit() {
        editButton.shouldBe(visible).click();
        return new AdvertFormPage();
    }

    @Step("Удалить объявление")
    public AdvertCardPage delete() {
        deleteButton.shouldBe(visible).click();
        return this;
    }

    public boolean hasTitle(String expected) {
        try {
            title.shouldBe(visible).shouldHave(exactText(expected));
            return true;
        } catch (UIAssertionError e) {
            return false;
        }
    }

    public boolean isDeleted() {
        try {
            deleteButton.shouldNotBe(visible);
            return true;
        } catch (UIAssertionError e) {
            return false;
        }
    }
}
