package library;

import java.util.List;

public class ReportGenerator {

    public static void printAvailableBooks(LibraryService service) {
        System.out.println("\n📚 Available Books:");
        List<Book> books = service.availableBooks();
        if (books.isEmpty()) {
            System.out.println("  (none available)");
        } else {
            books.forEach(b -> System.out.println("  • " + b));
        }
    }

    public static void printOverdueBooks(LibraryService service) {
        System.out.println("\n⚠️  Overdue Books:");
        List<Book> overdue = service.overdueBooks();
        if (overdue.isEmpty()) {
            System.out.println("  (no overdue books)");
        } else {
            overdue.forEach(b -> System.out.println("  • " + b));
        }
    }

    public static void printMemberSummary(LibraryService service, String memberId) {
        Member m = service.getMember(memberId);
        if (m == null) { System.out.println("Member not found."); return; }
        System.out.println("\n👤 " + m);
        if (m.getBorrowedIsbns().isEmpty()) {
            System.out.println("  No books currently borrowed.");
        } else {
            m.getBorrowedIsbns().forEach(isbn -> {
                Book b = service.getBook(isbn);
                System.out.println("  • " + (b != null ? b : isbn));
            });
        }
    }
}
