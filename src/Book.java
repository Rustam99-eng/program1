import java.util.Objects;

public class Book {
    private String name;
    private int year;
    private int pages;

    public Book(String name, int year, int pages) {
        this.name = name;
        this.year = year;
        this.pages = pages;
    }

    public String getName() {
        return name;
    }

    public int getYear() {
        return year;
    }

    public int getPages() {
        return pages;
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, year, pages);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        Book that = (Book) o;

        return year == that.year
                && pages == that.pages
                && Objects.equals(name, that.name);
    }

    @Override
    public String toString() {
        return name + " (" + year + ", " + pages + " стр.)";
    }
}
