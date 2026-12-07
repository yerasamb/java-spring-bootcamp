import java.util.ArrayList;
import java.util.List;

public class Library {
    private final List<LibraryItem> items = new ArrayList<>();
    public void add(LibraryItem item){
        if(item == null) throw new IllegalArgumentException("Не может быть пустым");
        items.add(item);
    }

    public List<Book> findByAuthor(String author){
        List<Book> result = new ArrayList<>();

        for(LibraryItem item : items){
            if(item instanceof Book book){
                if(book.getAuthor().equals(author)){
                    result.add(book);
                }
            }
        }
        return result;
    }

    public List<Book> findByGenre(Genre genre){
        List<Book> result = new ArrayList<>();

        for(LibraryItem item : items){
            if(item instanceof Book book){
                if(book.getGenre().equals(genre)){
                    result.add(book);
                }
            }
        }
        return result;
    }

    private LibraryItem findById(int id){
        for(LibraryItem item : items){
            if(item.getId() == id){
                return item;
            }
        }
        throw new IllegalArgumentException("Нет вещи с id " + id);
    }

    public void borrow(int id, String reader){
        LibraryItem item = findById(id);
        item.borrow(reader);
    }

    public void returnItem(int id){
        LibraryItem item = findById(id);
        item.giveBack();
    }

    // List.copyOf — неизменяемая копия: снаружи нельзя add/remove/clear,
    // иначе можно было бы обойти проверки add() (например, добавить null)
    // и сломать библиотеку без её ведома. Менять список — только через методы Library.
    public List<LibraryItem> getItems(){
        return List.copyOf(items);
    }
}
