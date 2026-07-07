package ru.finalproject.context;

import ru.finalproject.models.Advert;
import ru.finalproject.models.User;

import java.util.Objects;

public class TestContext {

    private User currentUser;
    private Advert currentAdvert;

    public User getCurrentUser() {
        return Objects.requireNonNull(currentUser, "currentUser не установлен в контексте теста");
    }

    public void setCurrentUser(User currentUser) {
        this.currentUser = currentUser;
    }

    public Advert getCurrentAdvert() {
        return Objects.requireNonNull(currentAdvert, "currentAdvert не установлен в контексте теста");
    }

    public void setCurrentAdvert(Advert currentAdvert) {
        this.currentAdvert = currentAdvert;
    }
}
