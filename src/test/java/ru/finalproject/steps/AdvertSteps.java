package ru.finalproject.steps;

import io.cucumber.java.ru.Дано;
import io.cucumber.java.ru.Когда;
import io.cucumber.java.ru.Тогда;
import ru.finalproject.context.TestContext;
import ru.finalproject.models.Advert;
import ru.finalproject.pages.AdvertCardPage;
import ru.finalproject.pages.AdvertFormPage;
import ru.finalproject.pages.HomePage;
import ru.finalproject.utils.TestDataGenerator;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class AdvertSteps {

    private final TestContext context;
    private final AdvertFormPage formPage = new AdvertFormPage();

    public AdvertSteps(TestContext context) {
        this.context = context;
    }

    @Когда("пользователь создаёт объявление в категории {string}")
    public void createAdvertInCategory(String category) {
        Advert advert = TestDataGenerator.advert(category);
        AdvertCardPage card = formPage.open().fillForm(advert).submit().findAndOpenListing(advert.getTitle());
        advert.setId(card.extractIdFromUrl());
        context.setCurrentAdvert(advert);
    }

    @Тогда("объявление успешно создано")
    public void advertIsCreated() {
        new AdvertCardPage().verifyTitle(context.getCurrentAdvert().getTitle());
    }

    @Дано("у пользователя есть созданное объявление")
    public void userHasAdvert() {
        Advert advert = TestDataGenerator.advert();
        AdvertCardPage card = formPage.open().fillForm(advert).submit().findAndOpenListing(advert.getTitle());
        advert.setId(card.extractIdFromUrl());
        context.setCurrentAdvert(advert);
    }

    @Когда("пользователь редактирует заголовок своего объявления")
    public void editAdvertTitle() {
        String newTitle = TestDataGenerator.randomTitle();
        new AdvertCardPage()
                .clickEdit()
                .changeTitle(newTitle)
                .submit()
                .findAndOpenListing(newTitle);
        context.getCurrentAdvert().setTitle(newTitle);
    }

    @Тогда("изменения объявления сохранены")
    public void advertChangesSaved() {
        new AdvertCardPage().verifyTitle(context.getCurrentAdvert().getTitle());
    }

    @Когда("пользователь удаляет своё объявление")
    public void deleteAdvert() {
        new AdvertCardPage().delete();
    }

    @Тогда("объявление удалено")
    public void advertIsDeleted() {
        assertTrue(new AdvertCardPage().isDeleted(),
                "Объявление не было удалено — кнопка удаления всё ещё видна");
    }
}
