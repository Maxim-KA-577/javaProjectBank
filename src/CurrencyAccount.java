public class CurrencyAccount extends BankAccount{
    private String currency;

    CurrencyAccount(double balans,String currency) {
        super(String.valueOf(balans));
        this.currency = currency;
    }
}