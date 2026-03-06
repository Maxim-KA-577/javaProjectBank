abstract class TemporaryAccount {
    private double balans;
    private double percentages;
    private int mouth;

    TemporaryAccount(double balans, double percentages, int mouth){
        this.mouth = mouth;
        this.balans = balans;
        this.percentages = percentages;
    }

    public double getBalans() {
        return balans;
    }
    public void setPercentages(double percentages) {
        this.percentages = percentages;
    }
    public double getPercentages() {
        return percentages;
    }
}