public class Main {
    public static void main(String[] args) {
        Library library = new Library();

        Book abay  = new Book("Абай жолы", 1942, "Мухтар Ауэзов", Genre.FICTION);
        Book clean = new Book("Чистый код", 2008, "Роберт Мартин", Genre.PROGRAMMING);
        Book cosmos = new Book("Космос", 1980, "Карл Саган", Genre.SCIENCE);
        Magazine forbes = new Magazine("Forbes Kazakhstan", 2025, 12);

        library.add(abay);
        library.add(clean);
        library.add(cosmos);
        library.add(forbes);

        System.out.println("Все вещи: ");
        for(LibraryItem item : library.getItems()){
            System.out.println(item);
        }

        System.out.println("findByAuthor(\"Мухтар Ауэзов\") = " + library.findByAuthor("Мухтар Ауэзов"));
        System.out.println("findByGenre (\"PROGRAMMING\") = " + library.findByGenre(Genre.PROGRAMMING));


        library.borrow(1, "Ерасыл");
        System.out.println(abay);

        library.borrow(4, "Айгерим");
        System.out.println("borrow(4, \"Айгерим\") = выдано: " + forbes);
        library.returnItem(4);
        System.out.println("returnItem(4) = возвращено: " + forbes);

        try {
            library.returnItem(2);
            System.out.println("returnItem(2) = возвращено (ОШИБКА: так быть не должно!)");
        } catch (IllegalStateException e) {
            System.out.println("returnItem(2) -> " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }

        try {
            library.borrow(5, "Ерасыл");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }


        try {
            new Book("Старая книга", 1330, "Неизвестный", Genre.FICTION);
        } catch (IllegalArgumentException e) {
            System.out.println("new Book(\"Старая книга\", 1300, ...) -> " + e.getMessage());
        }


        try {
            library.borrow(1, "Айгерим");
            System.out.println("borrow(1, \"Айгерим\") = выдано (ОШИБКА: так быть не должно!)");
        } catch (IllegalStateException e) {
            System.out.println("borrow(1, \"Айгерим\") = отказ: " + e.getMessage());
        }

        try{
            Book error = new Book("", 2020, "Кто-то", Genre.FICTION);
        }
        catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }

        library.returnItem(1);
        System.out.println(abay);

        LibraryItem item1 = abay;
        LibraryItem item2 = forbes;

        System.out.println("item1.loanDays() = " + item1.loanDays());
        System.out.println("item2.loanDays() = " + item2.loanDays());


        try {
            library.getItems().add(cosmos);
            System.out.println("getItems().add(cosmos) = добавлено (ОШИБКА: так быть не должно!)");
        } catch (UnsupportedOperationException e) {
            System.out.println("getItems().add(cosmos) = отказ: список только для чтения");
        }
    }
}


// abstract: "просто вещи" в библиотеке не бывает — только книга или журнал.
// У общей вещи нет правильного loanDays(), поэтому каждый наследник обязан
// написать свою реализацию (иначе не скомпилируется).


// Без public (package-private): выдавать и возвращать можно только через Library —
// она проверяет, что вещь есть в библиотеке (findById). С public любой код мог бы
// "выдать" книгу в обход библиотеки, даже ту, которую в неё не добавили.


// List.copyOf — неизменяемая копия: снаружи нельзя add/remove/clear,
// иначе можно было бы обойти проверки add() (например, добавить null)
// и сломать библиотеку без её ведома. Менять список — только через методы Library.