package ru.finalproject.pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import ru.finalproject.models.Advert;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;

public class AdvertFormPage extends BasePage<AdvertFormPage> {

    private static final String CREATE_PATH = "/create-lisiting";

    private final SelenideElement titleInput       = $("[name='name']");
    private final SelenideElement descriptionInput = $("textarea[name='description']");
    private final SelenideElement categoryArrow    = $("[name='category'] + button");
    private final SelenideElement priceInput       = $("[name='price']");
    private final SelenideElement submitButton     = $("button[type='submit']");

    @Override
    protected String path() {
        return CREATE_PATH;
    }

    @Step("Заполнить форму объявления данными: {advert}")
    public AdvertFormPage fillForm(Advert advert) {
        titleInput.shouldBe(visible).setValue(advert.getTitle());
        descriptionInput.setValue(advert.getDescription());
        if (advert.getCategory() != null) {
            categoryArrow.shouldBe(visible).click();
            $$("[class*='dropDownMenu_btn']").findBy(text(advert.getCategory())).shouldBe(visible).click();
        }
        if (priceInput.is(visible) && advert.getPrice() != null) {
            priceInput.setValue(advert.getPrice());
        }
        return this;
    }

    @Step("Изменить заголовок объявления на: {newTitle}")
    public AdvertFormPage changeTitle(String newTitle) {
        titleInput.shouldBe(visible).clear();
        titleInput.setValue(newTitle);
        return this;
    }

    @Step("Сохранить объявление")
    public HomePage submit() {
        submitButton.click();
        return new HomePage();
    }
}
