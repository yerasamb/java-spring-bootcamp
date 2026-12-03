
import java.util.Objects;

public record Product(String name, int price) {
    public Product{
       if(price <= 0 ) throw new IllegalArgumentException("Цена должен быть больше нуля");
       if(name == null || name.isBlank()) throw new IllegalArgumentException("Имя должно быть не пустым");
    }

}
