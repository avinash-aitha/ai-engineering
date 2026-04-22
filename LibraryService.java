package library;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class LibraryService {
    private final Map<String, Book>   catalog = new HashMap<>();
    private final Map<String, Member> members = new HashMap<>();
    private static final int LOAN_DAYS = 14;

    // --- Catalog management ---
    public void addBook(Book book) {
        catalog.put(book.getIsbn(), book);
    }

    public void registerMember(Member member) {
        members.put(member.getMemberId(), member);
    }

    // --- Core operations ---
    public String checkOut(String memberId, String isbn) {
        Member member = members.get(memberId);
        Book   book   = catalog.get(isbn);

        if (member == null) return "❌ Member not found.";
        if (book == null)   return "❌ Book not found.";
        if (book.isCheckedOut()) return "❌ Book already checked out.";
        if (!member.canBorrow()) return "❌ Member has reached borrow limit.";

        book.checkOut(LOAN_DAYS);
        member.addBook(isbn);
        return "✅ Checked out \"" + book.getTitle() + "\" to " + member.getName()
             + ". Due: " + book.getDueDate();
    }

    public String returnBook(String memberId, String isbn) {
        Member member = members.get(memberId);
        Book   book   = catalog.get(isbn);

        if (member == null) return "❌ Member not found.";
        if (book == null)   return "❌ Book not found.";
        if (!book.isCheckedOut()) return "⚠️  Book wasn't checked out.";

        book.returnBook();
        member.removeBook(isbn);
        return "✅ \"" + book.getTitle() + "\" returned successfully.";
    }

    // --- Queries ---
    public List<Book> availableBooks() {
        return catalog.values().stream()
            .filter(b -> !b.isCheckedOut())
            .collect(Collectors.toList());
    }

    public List<Book> overdueBooks() {
        return catalog.values().stream()
            .filter(b -> b.isCheckedOut() && b.getDueDate().isBefore(java.time.LocalDate.now()))
            .collect(Collectors.toList());
    }

    public Member getMember(String id) { return members.get(id); }
    public Book   getBook(String isbn) { return catalog.get(isbn); }
}
