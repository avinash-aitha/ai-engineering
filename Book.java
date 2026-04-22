package library;

import java.time.LocalDate;

public class Book {
    private final String isbn;
    private final String title;
    private final String author;
    private boolean checkedOut;
    private LocalDate dueDate;

    public Book(String isbn, String title, String author) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.checkedOut = false;
    }

    public String getIsbn()   { return isbn; }
    public String getTitle()  { return title; }
    public String getAuthor() { return author; }
    public boolean isCheckedOut() { return checkedOut; }
    public LocalDate getDueDate() { return dueDate; }

    public void checkOut(int daysLoan) {
        this.checkedOut = true;
        this.dueDate = LocalDate.now().plusDays(daysLoan);
    }

    public void returnBook() {
        this.checkedOut = false;
        this.dueDate = null;
    }

    @Override
    public String toString() {
        return String.format("[%s] \"%s\" by %s — %s",
            isbn, title, author,
            checkedOut ? "Due: " + dueDate : "Available");
    }
}
