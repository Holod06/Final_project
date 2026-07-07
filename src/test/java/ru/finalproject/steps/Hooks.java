package ru.finalproject.steps;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.qameta.allure.Allure;
import io.qameta.allure.selenide.AllureSelenide;

import java.io.ByteArrayInputStream;

import ru.finalproject.utils.ConfigReader;

import static com.codeborne.selenide.Selenide.closeWebDriver;
import static com.codeborne.selenide.WebDriverRunner.getWebDriver;
import static com.codeborne.selenide.WebDriverRunner.hasWebDriverStarted;

public class Hooks {

    static {
        SelenideLogger.addListener("allure",
                new AllureSelenide().screenshots(true).savePageSource(false));
    }

    @Before(order = 0)
    public void setUpSelenide() {
        Configuration.baseUrl = ConfigReader.baseUrl();
        Configuration.browser = ConfigReader.browser();
        Configuration.headless = ConfigReader.headless();
        Configuration.timeout = ConfigReader.timeout();
        Configuration.browserSize = "1920x1080";
        Configuration.pageLoadStrategy = "eager";
    }

    @After(order = 100)
    public void attachScreenshotOnFailure(Scenario scenario) {
        if (scenario.isFailed() && hasWebDriverStarted()) {
            try {
                byte[] screenshot = ((org.openqa.selenium.TakesScreenshot) getWebDriver())
                        .getScreenshotAs(org.openqa.selenium.OutputType.BYTES);
                Allure.addAttachment("Скриншот падения", "image/png",
                        new ByteArrayInputStream(screenshot), "png");
            } catch (Exception ignored) {}
        }
    }

    @After(order = 0)
    public void tearDown() {
        if (hasWebDriverStarted()) {
            closeWebDriver();
        }
    }
}
