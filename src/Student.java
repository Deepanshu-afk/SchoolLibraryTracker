import java.util.ArrayList;
import java.util.List;

class Student {
    private int id;
    private String name;
    private List<String> borrowedBooks;

    public Student(int id, String name, List<String> borrowedBooks) {
        this.id = id;
        this.name = name;
        this.borrowedBooks = new ArrayList<>(borrowedBooks);
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setBorrowedBooks(List<String> borrowedBooks) {
        this.borrowedBooks = borrowedBooks;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public List<String> getBorrowedBooks() {
        return borrowedBooks;
    }

    @Override
    public String toString() {
        return id + "|" + name + "|" + String.join(",", borrowedBooks);
    }
}