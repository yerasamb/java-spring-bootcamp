public class CardPayment implements Payment{
    double balance;

    public CardPayment(double balance){
        this.balance = balance;
    }
    @Override
    public String name(){
        return "Карта";
    }
    @Override
    public boolean pay(double amount){
        if(amount <= 0) throw new IllegalArgumentException("Сумма должна быть больше нули");
        if(balance >= amount){
            balance -= amount;
            return true;
        }
        return false;
    }
}
