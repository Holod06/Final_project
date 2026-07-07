package ru.finalproject.pages;

import com.codeborne.selenide.Selenide;
import io.qameta.allure.Step;
import ru.finalproject.utils.ConfigReader;

public abstract class BasePage<T extends BasePage<T>> {

    protected abstract String path();

    @SuppressWarnings("unchecked")
    @Step("Открыть страницу")
    public T open() {
        String base = ConfigReader.baseUrl().replaceAll("/$", "");
        String path = path().startsWith("/") ? path() : "/" + path();
        Selenide.open(base + path);
        return (T) this;
    }
}
