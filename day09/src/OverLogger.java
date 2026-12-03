import java.util.List;

public class OverLogger {
    public void log(List<Product> names, int total){
        System.out.println("Журнал: заказ " + names + " на " + total + " ₸");
    }
}
