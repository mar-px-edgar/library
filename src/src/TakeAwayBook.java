public class TakeAwayBook extends Book {

    public int maxDays = 30;

    protected TakeAwayBook(String title, String author) {
        super(title, author);
    }
    public TakeAwayBook(String title, String author, String tags) {
        super(title, author, tags);
    }

    @Override
    protected BookType getType() {
        return BookType.TAKEAWAYBOOK;
    }

    @Override
    public boolean isTakeAway(Book book) {
        return true;
    }
}
