import java.util.Objects;

public class Book {
    private String name;
    private Author authorName;
    private int releaseDate;

    public Book(String name, Author authorName, int releaseDate) {
        this.name = name;
        this.authorName = authorName;
        this.releaseDate = releaseDate;
    }

    public String getName() {
        return this.name;
    }

    public Author getAuthorName() {
        return this.authorName;
    }

    public int getReleaseDate() {
        return this.releaseDate;
    }

    public void setReleaseDate(int releaseDate) {
        this.releaseDate = releaseDate;
    }

    public String toString() {
        return "\"" + name + "\" by " + authorName.toString() + " (" + releaseDate + ")";
    }

    public boolean equals (Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Book book = (Book) obj;
        return releaseDate == book.releaseDate &&
                name.equals(book.name) &&
                authorName.equals(book.authorName);
    }

    public int hashCode() {
        return Objects.hash(name, authorName, releaseDate);
    }
}


