# Final_project — UI-автотесты доски объявлений

Автоматизация ключевых пользовательских сценариев сервиса «Доска объявлений»
на **Java 11 + Selenide + Cucumber (BDD) + JUnit 5 + RestAssured + Allure**.

---

## ⚠️ Важно: точки адаптации под реальный сервис

Проект — рабочий каркас с правильной архитектурой. Локаторы и эндпоинты
заданы значениями-заглушками. Чтобы тесты прошли против твоего стенда,
нужно подставить реальные значения **в трёх местах** (всё централизовано):

| Что подставить | Где | Как узнать |
|---|---|---|
| Адрес сервиса | `src/test/resources/config.properties` → `base.url`, `api.base.url` | из брифа/браузера |
| Эндпоинт и поля регистрации | `api/UserApiClient.java` (`REGISTER_ENDPOINT`, `buildBody`) | DevTools → Network при ручной регистрации |
| CSS/локаторы форм | классы в пакете `pages/` (`RegistrationPage`, `LoginPage`, `AdvertFormPage`, `AdvertCardPage`) | DevTools → Elements |

Все локаторы помечены комментариями `// TODO` и собраны **только** в Page Object —
в шагах и фичах их нет.

---

## Запуск

```bash
# прогнать все сценарии (по умолчанию headless Chrome)
mvn clean test

# переопределить адрес стенда на лету
mvn clean test -Dbase.url=https://my-stand.ru

# запустить с видимым браузером
mvn clean test -Dselenide.headless=false

# открыть Allure-отчёт
mvn allure:serve
```

Нужен установленный Chrome — Selenide сам подтянет драйвер.

---

## Структура

```
Final_project/
├── pom.xml
└── src/test/
    ├── java/ru/finalproject/
    │   ├── runner/   CucumberTestRunner   — JUnit 5 suite, точка входа
    │   ├── pages/    Page Object          — ВСЕ локаторы здесь
    │   ├── steps/    Step Definitions     — реализация шагов + Hooks
    │   ├── api/      UserApiClient        — подготовка пользователей (RestAssured)
    │   ├── context/  TestContext          — общее состояние сценария (DI)
    │   ├── models/   User, Advert         — модели данных
    │   └── utils/    TestDataGenerator,
    │                 ConfigReader         — генерация данных и конфиг
    └── resources/
        ├── features/ *.feature            — BDD-сценарии на Gherkin (ru)
        ├── config.properties
        ├── junit-platform.properties
        └── allure.properties
```

---

## Покрытые сценарии

| Функциональность | Feature-файл |
|---|---|
| Регистрация (успех + повторная) | `registration.feature` |
| Авторизация | `authorization.feature` |
| Создание объявления | `create_advert.feature` |
| Редактирование объявления | `edit_advert.feature` |
| Удаление объявления | `delete_advert.feature` |

---

## Как выполнены требования

- **Java 11** — `maven.compiler.source/target = 11`, версии библиотек совместимы.
- **BDD на Gherkin** — пять `.feature`-файлов, русский язык (`# language: ru`),
  описывают поведение, а не технику.
- **Step Definitions** — пакет `steps/`, шаги разнесены по классам
  (`RegistrationSteps`, `AuthSteps`, `AdvertSteps`).
- **Selenide** — всё UI-взаимодействие через Selenide.
- **JUnit 5** — запуск через `@Suite` + `cucumber-junit-platform-engine`.
- **PicoContainer (DI)** — `TestContext` внедряется в конструкторы шагов,
  состояние не статическое → сценарии независимы.
- **Page Object** — локаторы только в `pages/`, переиспользуемые методы.
- **Централизованная генерация данных** — `TestDataGenerator` (+ datafaker),
  уникальные email через timestamp.
- **Пользователи через API до UI** — `UserApiClient` (RestAssured),
  вызывается в предусловиях `Дано пользователь зарегистрирован через API`.
- **Allure** — `allure-cucumber7-jvm`, `allure-selenide`, `allure-rest-assured`,
  скриншот при падении, `mvn allure:serve`.
- **Независимость** — браузер создаётся и закрывается в `Hooks` на каждый сценарий,
  данные у каждого сценария свои.

---

## Запуск отдельного сценария / тега

Добавь теги в `.feature` (например `@smoke`) и запусти:

```bash
mvn test -Dcucumber.filter.tags="@smoke"
```
