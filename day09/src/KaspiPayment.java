public class KaspiPayment implements Payment{
    double balance;

    public KaspiPayment(double balance){
        this.balance = balance;
    }

    @Override
    public String name(){
        return "Каспи";
    }

    @Override
    public boolean pay(double amount){
        if(amount <= 0) throw new IllegalArgumentException("Сумма должна быть больше нули");
        // I do not want to add limit
        if(amount <= balance){
            balance -= amount;
            return true;
        }
        return false;
    }

}
