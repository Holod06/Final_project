package ru.finalproject.pages;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.WebDriverRunner;
import io.qameta.allure.Step;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;

public class HomePage extends BasePage<HomePage> {

    private static final String HOME_PATH = "/";

    private final SelenideElement nextBtn =
            $("[class*='pagination_shell'] .arrowButton--right");
    private final SelenideElement pageIndicator =
            $("[class*='pagination_shell'] [class*='spanGlobal']");

    @Override
    protected String path() {
        return HOME_PATH;
    }

    @Step("Найти объявление '{title}' в глобальном листинге и открыть карточку")
    public AdvertCardPage findAndOpenListing(String title) {
        $(".card").shouldBe(visible);

        // Page 1: extended wait — React fetches fresh listings asynchronously after mount,
        // so newly created listings may appear after the initial render of cached state.
        SelenideElement card = waitForCard(title, Duration.ofSeconds(20));
        if (card != null) {
            return clickAndOpen(card);
        }

        // Pages 2+: instant check after pagination
        for (int page = 2; page <= 20; page++) {
            if (!nextBtn.exists() || nextBtn.has(Condition.attribute("disabled"))) break;
            nextBtn.click();
            pageIndicator.shouldHave(text(page + " из"));
            $(".card").shouldBe(visible);

            card = waitForCard(title, Duration.ofSeconds(2));
            if (card != null) {
                return clickAndOpen(card);
            }
        }
        throw new IllegalStateException(
                "Объявление '" + title + "' не найдено ни на одной странице глобального листинга");
    }

    private AdvertCardPage clickAndOpen(SelenideElement card) {
        card.shouldBe(visible).click();
        $("h1.h1:not([class*='listing_exContact'])").shouldBe(visible);
        return new AdvertCardPage();
    }

    /**
     * Polls via JS for a card containing `title`, atomically in the browser.
     * JS execution avoids stale-element issues; WebDriverWait handles React async renders.
     */
    private SelenideElement waitForCard(String title, Duration timeout) {
        try {
            WebElement el = new WebDriverWait(WebDriverRunner.getWebDriver(), timeout)
                    .until(driver -> {
                        Object res = ((JavascriptExecutor) driver).executeScript(
                                "var t = arguments[0];" +
                                "return Array.from(document.querySelectorAll('.card'))" +
                                ".find(function(c){ return c.textContent.indexOf(t) !== -1; }) || null",
                                title);
                        return res instanceof WebElement ? (WebElement) res : null;
                    });
            return $(el);
        } catch (TimeoutException e) {
            return null;
        }
    }
}
