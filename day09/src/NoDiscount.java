public class NoDiscount implements Discount{
    @Override
    public int apply(int sum){
        return sum;
    }
}
