public class StayBook extends Book{
    protected StayBook(String title, String author) {
        super(title, author);
    }
    protected StayBook(String title, String author, String tags) {
        super(title, author, tags);
    }

    @Override
    protected BookType getType() {
        return BookType.STAYBOOK;
    }

    @Override
    protected boolean isTakeAway(Book book) {
        return false;
    }
}
