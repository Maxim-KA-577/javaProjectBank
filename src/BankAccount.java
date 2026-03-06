public class BankAccount {
    private String balans;
    private int rubles;
    private int kopecks;

    BankAccount(String balans){
        rubles = Integer.parseInt(balans.split("[.,]")[0]);
        kopecks = Integer.parseInt(balans.split("[.,]")[1]);
        this.rubles = rubles+kopecks/100;
        this.kopecks = kopecks%100;
        this.balans = new String(String.valueOf(rubles) + "." + String.valueOf(kopecks));
    }

    public String getBalans() {
        return balans;
    }

    public String withdrawal(String sum){
        int rubles1 = Integer.parseInt(sum.split("[.,]")[0]);
        int kopecks1 = Integer.parseInt(sum.split("[.,]")[1]);

        rubles1 = rubles1+kopecks1/100;
        kopecks1 = kopecks1%100;
        sum = String.valueOf(rubles1) + "." + String.valueOf(kopecks1);

        if (Double.valueOf(sum) > Double.valueOf(balans))
            return "false";
        else{
            balans = new String(String.valueOf(Double.valueOf(balans) - Double.valueOf(sum)));
            rubles = Integer.parseInt(balans.split("[.,]")[0]);
            kopecks = Integer.parseInt(balans.split("[.,]")[1]);
            return "try";
        }

    }
    public void replenishment(String sum){
        int rubles1 = Integer.parseInt(sum.split("[.,]")[0]);
        int kopecks1 = Integer.parseInt(sum.split("[.,]")[1]);

        rubles1 = rubles1+kopecks1/100;
        kopecks1 = kopecks1%100;

        balans = String.valueOf(String.valueOf(rubles1+rubles) + "."
                + String.valueOf(kopecks1+kopecks));
        rubles = Integer.parseInt(balans.split("[.,]")[0]);
        kopecks = Integer.parseInt(balans.split("[.,]")[1]);
    }
}