import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.*;

public class Library {

    private List<Book> books = new ArrayList<>();

    public void addBook(Book book) {
        books.add(book);
    }

    public void issueBook(Book book, Member member)
            throws BookUnavailableException {

        if (!book.isAvailable()) {
            throw new BookUnavailableException("Book is not available!");
        }

        book.setAvailable(false);
        member.issueBook(book);

        System.out.println("Book issued successfully.");
    }

    public void returnBook(Member member) {

        Book book = member.getIssuedBook();

        if (book != null) {
            book.setAvailable(true);

            // Bonus: Late fine calculation
            long days =
                ChronoUnit.DAYS.between(member.getIssueDate(),
                                         LocalDate.now());

            if (days > 7) {
                long fine = (days - 7) * 10;
                System.out.println("Late fine: ₹" + fine);
            }

            member.returnBook();
            System.out.println("Book returned successfully.");
        }
    }

    // Sort by title
    public void sortByTitle() {
        books.sort(Comparator.comparing(Book::getTitle));
    }

    // Sort by author
    public void sortByAuthor() {
        books.sort(Comparator.comparing(Book::getAuthor));
    }

    public void displayBooks() {
        for (Book b : books) {
            System.out.println(b);
        }
    }
}
