package ru.finalproject.api;

import io.qameta.allure.Step;
import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import ru.finalproject.models.User;
import ru.finalproject.utils.ConfigReader;

import java.util.HashMap;
import java.util.Map;

import static io.restassured.RestAssured.given;

public class UserApiClient {

    private static final String REGISTER_ENDPOINT = "/api/signup";

    @Step("Регистрация пользователя через API: {user}")
    public Response register(User user) {
        return given()
                .filter(new AllureRestAssured())
                .baseUri(ConfigReader.apiBaseUrl())
                .contentType(ContentType.JSON)
                .body(buildBody(user))
                .when()
                .post(REGISTER_ENDPOINT)
                .then()
                .extract().response();
    }

    @Step("Создание пользователя через API (с проверкой успеха)")
    public User createUser(User user) {
        Response response = register(user);
        int code = response.statusCode();
        if (code < 200 || code >= 300) {
            throw new IllegalStateException(
                    "Не удалось создать пользователя через API. Статус: " + code
                            + ", тело: " + response.asString());
        }
        return user;
    }

    private Map<String, Object> buildBody(User user) {
        Map<String, Object> body = new HashMap<>();
        body.put("email", user.getEmail());
        body.put("password", user.getPassword());
        body.put("submitPassword", user.getPassword());
        body.put("name", user.getName());
        return body;
    }

    static {
        RestAssured.enableLoggingOfRequestAndResponseIfValidationFails();
    }
}
