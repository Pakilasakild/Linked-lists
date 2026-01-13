public class Book {
    private String title;
    private String author;
    private int YoP;
    private String genre;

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

    public int getYoP() {
        return YoP;
    }

    public void setYoP(int yoP) {
        YoP = yoP;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public Book(String title, String author, int yoP, String genre) {
        this.title = title;
        this.author = author;
        YoP = yoP;
        this.genre = genre;
    }

    @Override
    public String toString() {
        return title + " by " + author + " released in " + YoP + ". Genre: " + genre;
    }
}
