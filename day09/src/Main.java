public class Main {
    public static void main(String[] args) {
        EmailNotifier emailNotifier = new EmailNotifier();
        OverLogger logger = new OverLogger();

        Shop shop = new Shop(new NoDiscount(), emailNotifier, logger);

        Shop vipShop = new Shop(new VipDiscount(), emailNotifier, logger);

        shop.add("Phone", 1000);
        shop.add("Laptop", 1500);

        vipShop.add("Phone", 1000);
        vipShop.add("Laptop", 1500);


        System.out.println("--- обычный магазин, Kaspi ---");
        shop.checkout(new KaspiPayment(10000), "a@mail.kz");

        System.out.println("--- VIP магазин, Kaspi ---");
        vipShop.checkout(new KaspiPayment(10000), "a@mail.kz");

        System.out.println("--- не хватает наличных ---");
        shop.checkout(new CashPayment(100), "b@mail.kz");

        System.out.println("--- нулевая цена ---");
        try {
            new Product("Пустышка", 0);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

    }
}

// Потому что когда extends то child класс будет полностью зависимым на parent класс по принципу
//  SOlID(Dependency Inversion) зависеть нужно от интерфейса, а не от конкретного класса.

// S - Single Responsibility потому что мы делим ответственность классом, то есть EmailNotifier затем Discount еще OverLogger
// O - Open/Closed потому что новое поведение добавляется новым классом, а не правкой старого.(Kaspi, Cash, Card)
// I - Interface Segregation потому что мы не объединяем два интерфейса мы делим их(Payment, Discount)
// D - Dependency Inversion ну причину я уже называл наверху


