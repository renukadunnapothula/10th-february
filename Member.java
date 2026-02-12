import java.time.LocalDate;

public class Member {

    private int memberId;
    private String name;
    private Book issuedBook;
    private LocalDate issueDate;

    public Member(int memberId, String name) {
        this.memberId = memberId;
        this.name = name;
    }

    public void issueBook(Book book) {
        this.issuedBook = book;
        this.issueDate = LocalDate.now();
    }

    public Book getIssuedBook() {
        return issuedBook;
    }

    public LocalDate getIssueDate() {
        return issueDate;
    }

    public void returnBook() {
        this.issuedBook = null;
        this.issueDate = null;
    }
}
