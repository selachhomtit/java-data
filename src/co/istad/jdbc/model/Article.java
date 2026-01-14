
package co.istad.jdbc.model;

public class Article {
    private int id;
    private String title;
    private String description;
    private String author;
    private boolean isPublished;
    private int viewCount;

    public Article() {
    }

    public Article(int id, String title, String description, String author, boolean isPublished, int viewCount) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.author = author;
        this.isPublished = isPublished;
        this.viewCount = viewCount;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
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

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public boolean isPublished() {
        return isPublished;
    }

    public void setPublished(boolean published) {
        isPublished = published;
    }

    public boolean getIsPublished() {
        return isPublished;
    }

    public int getViewCount() {
        return viewCount;
    }

    public void setViewCount(int viewCount) {
        this.viewCount = viewCount;
    }
}
