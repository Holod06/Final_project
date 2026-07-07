package ru.finalproject.models;

/**
 * Модель объявления.
 */
public class Advert {

    private String id;          // заполняется после создания (из URL или ответа)
    private String title;
    private String description;
    private String category;
    private String price;

    public Advert(String title, String description, String category, String price) {
        this.title = title;
        this.description = description;
        this.category = category;
        this.price = price;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getPrice() {
        return price;
    }

    public void setPrice(String price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return "Advert{id='" + id + "', title='" + title + "', category='" + category + "'}";
    }
}
