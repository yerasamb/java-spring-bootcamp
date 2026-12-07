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

