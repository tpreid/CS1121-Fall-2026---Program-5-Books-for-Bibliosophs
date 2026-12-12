public class Book {
    private String title = "";
    private String author = "";
    private Integer id = 0;
    private String[] keywords = new String[0];

    public Book() {
    }

    public Book(String title, String author, Integer id, String[] keywords) {
        this.title = title;
        this.author = author;
        this.id = id;
        this.keywords = keywords;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String[] getKeywords() {
        return keywords;
    }

    public void setKeywords(String[] keywords) {
        this.keywords = keywords;
    }

    public String toString() {
        if (keywords.length == 0) {
            return String.format("ID: %d, Title: %s, Author: %s", id, title, author);

        }
        String keyString = keywords[0];
        for (int i = 1; i < keywords.length; i++) {
            keyString += ", ";
            keyString += keywords[i];
        }

        return String.format("ID: %d, Title: %s, Author: %s\n   Keywords: %s", id, title, author, keyString);
    }
}
