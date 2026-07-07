package ru.finalproject.utils;

import net.datafaker.Faker;
import ru.finalproject.models.Advert;
import ru.finalproject.models.User;

import java.util.Locale;
import java.util.concurrent.ThreadLocalRandom;

/**
 * Единая точка генерации тестовых данных.
 * Гарантирует уникальность email — за счёт timestamp + случайного суффикса,
 * благодаря чему тесты остаются независимыми и повторно запускаемыми.
 */
public final class TestDataGenerator {

    private static final Faker FAKER = new Faker(new Locale("ru"));

    private TestDataGenerator() {
    }

    /** Уникальный пользователь с валидными данными. */
    public static User uniqueUser() {
        String email = uniqueEmail();
        String password = "Passw0rd!" + ThreadLocalRandom.current().nextInt(1000);
        String name = FAKER.name().firstName();
        return new User(email, password, name);
    }

    /** Уникальный email вида autotest_1719580000000_4821@example.com */
    public static String uniqueEmail() {
        long ts = System.currentTimeMillis();
        int rnd = ThreadLocalRandom.current().nextInt(10000);
        return String.format("autotest_%d_%d@example.com", ts, rnd);
    }

    /** Объявление в указанной категории. */
    public static Advert advert(String category) {
        String title = "Объявление " + FAKER.commerce().productName();
        String description = FAKER.lorem().sentence(8);
        String price = String.valueOf(ThreadLocalRandom.current().nextInt(100, 100_000));
        return new Advert(title, description, category, price);
    }

    /** Объявление в категории по умолчанию. */
    public static Advert advert() {
        return advert("Авто");
    }

    /** Случайная строка для редактирования заголовка/описания. */
    public static String randomTitle() {
        return "Изменённый заголовок " + FAKER.commerce().productName();
    }
}
