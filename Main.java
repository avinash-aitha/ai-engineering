package library;

public class Main {
    public static void main(String[] args) {

        LibraryService lib = new LibraryService();

        // --- Seed catalog ---
        lib.addBook(new Book("978-0-13-110362-7", "The C Programming Language", "Kernighan & Ritchie"));
        lib.addBook(new Book("978-0-13-468599-1", "Effective Java",             "Joshua Bloch"));
        lib.addBook(new Book("978-0-20-161622-4", "The Pragmatic Programmer",   "Hunt & Thomas"));
        lib.addBook(new Book("978-0-13-235088-4", "Clean Code",                 "Robert C. Martin"));

        // --- Seed members ---
        lib.registerMember(new Member("M001", "Vish Mandala"));
        lib.registerMember(new Member("M002", "Alice Chen"));

        // --- Operations ---
        System.out.println("=== Library System Demo ===");

        System.out.println(lib.checkOut("M001", "978-0-13-468599-1")); // Effective Java → Vish
        System.out.println(lib.checkOut("M001", "978-0-20-161622-4")); // Pragmatic Programmer → Vish
        System.out.println(lib.checkOut("M002", "978-0-13-468599-1")); // Already taken
        System.out.println(lib.checkOut("M002", "978-0-13-235088-4")); // Clean Code → Alice

        // --- Reports ---
        ReportGenerator.printAvailableBooks(lib);
        ReportGenerator.printOverdueBooks(lib);
        ReportGenerator.printMemberSummary(lib, "M001");
        ReportGenerator.printMemberSummary(lib, "M002");

        // --- Return ---
        System.out.println("\n" + lib.returnBook("M001", "978-0-13-468599-1"));
        ReportGenerator.printAvailableBooks(lib);
    }
}
