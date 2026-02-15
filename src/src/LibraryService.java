import java.util.*;

public class LibraryService {
    public Map<BookType, List<Book>> books = new EnumMap<>(BookType.class);
    protected static final Set<String> ALLOWED_TAGS = Set.of(
            "fantasy", "magic", "classic", "romance", "thriller");
    public Map<BookType, Integer> statistics;

    public Book newBook(BookType type, String title, String author) {
        return switch (type) {
            case TAKEAWAYBOOK -> new TakeAwayBook(title, author);
            case STAYBOOK -> new StayBook(title, author);
        };
    }
    public void addBook(BookType type, String title, String author) {
        books.put(type, new ArrayList<>());
    }
    public boolean giveBook(Book book) {
        return Book.type.isTakeAway(book);
    }

}
