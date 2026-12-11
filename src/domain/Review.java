package domain;

public class Review {
    private String text;
    private String category;

    public Review(String text) {
        this.text = text;
    }

    public String getText() {
        return text;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }
}