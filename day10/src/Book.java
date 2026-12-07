public class Book extends LibraryItem{
    private final String author;
    private final Genre genre;
    public Book(String title, int year, String author, Genre genre){
        super(title,year);
        if(author == null || author.isBlank()) throw new IllegalArgumentException("Автор не может быть пустым");
        this.author = author;
        this.genre = genre;
    }

    @Override
    public int loanDays(){
        return 14;
    }

    public String getAuthor() {
        return author;
    }

    public Genre getGenre() {
        return genre;
    }

    @Override
    public String toString() {
        return "# " + getId() + " " + getTitle() + ", "
                + author + ", " + getYear() + " [" + genre + "]" + " - " + getStatus();
    }
}
