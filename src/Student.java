import java.util.List;

public class Student {
    private String fullName;
    private List<Book> books;

    public Student(String fullName, List<Book> books) {
        this.fullName = fullName;
        this.books = books;
    }

    public String getFullName() {
        return fullName;
    }

    public List<Book> getBooks() {
        return books;
    }

    @Override
    public String toString() {
        return fullName + ": " + books;
    }
}
