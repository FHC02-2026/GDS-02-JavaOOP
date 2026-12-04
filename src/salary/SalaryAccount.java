package salary;

public class SalaryAccount {
    public String owner;
    public String iban;
    public String bic;
    public double balance;

    public void init(String owner, String iban, String bic) {
        this.owner = owner;
        this.iban = iban;
        this.bic = bic;
        //this.balance = 0;
    }

    public boolean isValidAmount(double amount) {
        if (amount > 0)
            return true;
        else
            return false;
    }

    public boolean isValidAmount2(double amount) {
        if (amount > 0) {
            return true;
        }

        return false;
    }

    public boolean isValidAmount3(double amount) {
        if (amount > 0)
            return true;

        return false;
    }

    public boolean isValidAmount4(double amount) {
        return amount > 0;
    }

    public boolean isValidAmount5(double amount) {
        return amount > 0 ? true : false;
    }

    public boolean isValidAmount6(double amount) {
        boolean validAmount = false;
        if (amount > 0)
            validAmount = true;

        return validAmount;
    }

    public boolean hasSufficientFunds(double amount) {
        if (balance >= amount) {
            return true;
        }
        return false;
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


}
