package salary;

public class SalaryAccount {
    private String owner;
    private String iban;
    private String bic;
    private double balance;
    private int serialNumber;
    public static int runningNumber;

    public SalaryAccount(String owner, String iban, String bic) {
        this.owner = owner;
        this.iban = iban;
        this.bic = bic;

        runningNumber++;
        serialNumber = runningNumber;
        // init(owner, iban, bic);
    }

    public void print() {
        System.out.println("owner = " + owner);
        System.out.println("iban = " + iban);
        System.out.println("bic = " + bic);
        System.out.println("serialNumber = " + serialNumber);
    }

    public void setOwner(String owner) {
        System.out.println("Owner changed from " + this.owner + " to " + owner);
        this.owner = owner;
    }

    private void init(String owner, String iban, String bic) {
        this.owner = owner;
        this.iban = iban;
        this.bic = bic;
        //this.balance = 0;
    }

    private static int VALID_AMOUNT = 100;
    public static boolean isValidAmount(double amount) {

        if (amount > VALID_AMOUNT)
            return true;
        else
            return false;
    }

    private boolean hasSufficientFunds(double amount) {

        VALID_AMOUNT = 4;

        if (balance >= amount) {
            return true;
        }
        return false;
    }

    private boolean isValidAmount2(double amount) {
        if (amount > 0) {
            return true;
        }

        return false;
    }

    private boolean isValidAmount3(double amount) {
        if (amount > 0)
            return true;

        return false;
    }

    private boolean isValidAmount4(double amount) {
        return amount > 0;
    }

    private boolean isValidAmount5(double amount) {
        return amount > 0 ? true : false;
    }

    private boolean isValidAmount6(double amount) {
        boolean validAmount = false;
        if (amount > 0)
            validAmount = true;

        return validAmount;
    }

    public void deposit(double amount) {
        if (isValidAmount(amount)) {
            this.balance += amount;
            //balance = balance + amount;
        }
        else {
            System.out.println("Buchung abgelehnt: ungültiger Betrag (" + amount + ")");
        }
    }

    public void withdraw(double amount) {
        if (!isValidAmount(amount)) {
            System.out.println("Buchung abgelehnt: ungültiger Betrag (" + amount + ")");
            return;
            // Exit Early!!
        }

        if (hasSufficientFunds(amount)) {
            balance -= amount;
            // this.balance = this.balance - amount;
        }
        else {
            System.out.println("Abbuchung abgelehnt: Kontostand von " + owner + " reicht nicht aus.");
        }
    }

    public void withdraw2(double amount) {
        if (!isValidAmount(amount)) {
            System.out.println("Buchung abgelehnt: ungültiger Betrag (" + amount + ")");
        }
        else {
            if (hasSufficientFunds(amount)) {
                balance -= amount;
                // this.balance = this.balance - amount;
            } else {
                System.out.println("Abbuchung abgelehnt: Kontostand von " + owner + " reicht nicht aus.");
            }
        }
    }

    public void withdraw3(double amount) {
        if (!isValidAmount(amount)) {
            System.out.println("Buchung abgelehnt: ungültiger Betrag (" + amount + ")");
        } else if (hasSufficientFunds(amount)) {
            balance -= amount;
            // this.balance = this.balance - amount;
        } else {
            System.out.println("Abbuchung abgelehnt: Kontostand von " + owner + " reicht nicht aus.");
        }
    }

    public double getBalance() {
        return balance;
    }

    public String getOwner() {
        return owner;
    }

    public String getIban() {
        return iban;
    }

    public String getBic() {
        return bic;
    }
}
