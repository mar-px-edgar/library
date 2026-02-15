import java.util.*;

public abstract class Book {

    protected Integer bookId;
    protected String title;
    protected String author;
    protected Set<String> tags = new HashSet<>();

    protected Book(String title, String author) {
        this.bookId = setBookId();
        this.title = title;
        this.author = author;
    }
    protected Book(String title, String author, String bookTags) {
        this(title, author);
        setBookTags(bookTags);
    }

    protected abstract BookType getType();
    protected abstract boolean isTakeAway(Book book);

    public Integer setBookId() {
        Random rand = new Random();
        return bookId = rand.nextInt(900000000) + 1000000000;
    }
    public void setBookTags(String bookTags) {
        if (bookTags == null || bookTags.isBlank()) {return;}
        for (String tag : bookTags.split(",")) {
            String normalized = tag.trim().toLowerCase();
            if (LibraryService.ALLOWED_TAGS.contains(normalized)) {
                tags.add(normalized);
            }
        }
    }
    public Set<String> getTags() {
        return tags;
    }
}
