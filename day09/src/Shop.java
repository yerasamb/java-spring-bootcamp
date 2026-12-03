import java.util.ArrayList;
import java.util.List;

public class Shop {
    private final List<Product> product = new ArrayList<>();
    private final Discount discount;
    private final EmailNotifier notifier;
    private final OverLogger logger;


    public Shop(Discount discount,EmailNotifier notifier,OverLogger logger) {
        this.discount = discount;
        this.notifier = notifier;
        this.logger = logger;
    }

    public void add(String name,int price){
        product.add(new Product(name, price));
    }
    public void checkout(Payment payment, String email) {
        int sum = 0;
        for(Product i : product){
            sum += i.price();
        }

        int total = discount.apply(sum);

        boolean paid = payment.pay(total);
        if(!paid){
            System.out.println("Оплата не прошла: " + payment.name() + ", нужно " + total + " ₸");
            return;
        }

        System.out.println(payment.receipt(total));
        notifier.send(email, total);
        logger.log(product, total);
    }
}

