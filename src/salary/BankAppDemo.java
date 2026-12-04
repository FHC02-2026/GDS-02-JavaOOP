package salary;

public class BankAppDemo {

    public static void main(String[] args) {

        SalaryAccount account1 = new SalaryAccount();
        account1.init("Anna Berger", "AT611904300234573201", "BKAUATWWXXX");

        SalaryAccount account2 = new SalaryAccount();
        account2.init("Ben Huber", "AT483200000012345864", "RLNWATWWXXX");

        SalaryAccount account3 = new SalaryAccount();
        account3.init("Clara Wagner", "DE89370400440532013000", "COBADEFFXXX");

        account1.deposit(2500);
        System.out.println("account1.getBalance() = " + account1.getBalance());
        account1.withdraw(1000);
        System.out.println("account1.getBalance() = " + account1.getBalance());
        account1.withdraw(-3);
        System.out.println("account1.getBalance() = " + account1.getBalance());
        account1.withdraw(500);
        System.out.println("account1.getBalance() = " + account1.getBalance());
        account1.withdraw(1010);
        System.out.println("account1.getBalance() = " + account1.getBalance());


        SalaryAccount account4 = new SalaryAccount();
        account4.deposit(1_000_000);
        System.out.println("account4.getBalance() = " + account4.getBalance());

    }
}
