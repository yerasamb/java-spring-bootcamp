// abstract: "просто вещи" в библиотеке не бывает — только книга или журнал.
// У общей вещи нет правильного loanDays(), поэтому каждый наследник обязан
// написать свою реализацию (иначе не скомпилируется).
public abstract class LibraryItem {
    private static int counter = 0;
    private final int id;
    private final String title;
    private final int year;
    private ItemStatus status = ItemStatus.AVAILABLE;
    private String reader;

    protected LibraryItem(String title, int year){
        if(title == null || title.isBlank()) throw new IllegalArgumentException("Название не может быть пустым");
        if(year < 1450 || year > 2026) throw new IllegalArgumentException("Этот год невозможен");
        this.title = title;
        this.year = year;
        id = ++counter;
    }

    public abstract int loanDays();

    // Без public (package-private): выдавать и возвращать можно только через Library —
    // она проверяет, что вещь есть в библиотеке (findById). С public любой код мог бы
    // "выдать" книгу в обход библиотеки, даже ту, которую в неё не добавили.
    void borrow(String reader){

        if(status == ItemStatus.BORROWED) throw new IllegalStateException("Книга #" + id + " уже выдана: " + this.reader);

        status = ItemStatus.BORROWED;
        this.reader = reader;

    }

    void giveBack(){
        if(status == ItemStatus.AVAILABLE) throw new IllegalStateException("Книга #" + id + " доступен ");

        status = ItemStatus.AVAILABLE;
        this.reader = null;
    }

    public int getId() {
        return id;
    }

    public int getYear() {
        return year;
    }


    public String getTitle() {
        return title;
    }

    public ItemStatus getStatus() {
        return status;
    }

    public String getReader() {
        return reader;
    }
}
