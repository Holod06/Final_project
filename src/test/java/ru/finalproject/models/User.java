package ru.finalproject.models;

/**
 * Модель пользователя сервиса "Доска объявлений".
 * Используется и для регистрации через API, и для авторизации через UI.
 */
public class User {

    private final String email;
    private final String password;
    private final String name;

    public User(String email, String password, String name) {
        this.email = email;
        this.password = password;
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "User{email='" + email + "', name='" + name + "'}";
    }
}
