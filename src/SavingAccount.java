public class SavingAccount extends BankAccount{
    private double rate;

    SavingAccount(double balans, double rate) {
        super(String.valueOf(balans));
        this.rate = rate;
    }
}