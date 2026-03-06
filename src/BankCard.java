import java.util.Random;

public class BankCard {
        private String number;
        private int ccv;
        private String term;
        private int pinCode;
        Random random = new Random();

        BankCard(int pinCode) {
            this.ccv = random.nextInt(100, 999);

            this.number = "2577 67" + new String(String.valueOf(random.nextInt(10, 99)))
                    + " " + new String(String.valueOf(random.nextInt(1000, 9999)))
                    + " " + new String(String.valueOf(random.nextInt(1000, 9999)));
            this.term = "67/67";
            this.pinCode = pinCode;
        }

        public void bankCardBalans(BankAccount balans){
            balans.getBalans();
        }
    }