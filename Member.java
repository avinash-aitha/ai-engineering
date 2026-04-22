package library;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Member {
    private final String memberId;
    private final String name;
    private final List<String> borrowedIsbns = new ArrayList<>();
    private static final int MAX_BOOKS = 5;

    public Member(String memberId, String name) {
        this.memberId = memberId;
        this.name = name;
    }

    public String getMemberId() { return memberId; }
    public String getName()     { return name; }

    public List<String> getBorrowedIsbns() {
        return Collections.unmodifiableList(borrowedIsbns);
    }

    public boolean canBorrow() {
        return borrowedIsbns.size() < MAX_BOOKS;
    }

    public void addBook(String isbn)    { borrowedIsbns.add(isbn); }
    public void removeBook(String isbn) { borrowedIsbns.remove(isbn); }

    @Override
    public String toString() {
        return String.format("Member[%s] %s — Books borrowed: %d/%d",
            memberId, name, borrowedIsbns.size(), MAX_BOOKS);
    }
}
