public class VipDiscount implements Discount{
    @Override
    public int apply(int sum){
        return (int) (sum - sum * 0.1);
    }
}
