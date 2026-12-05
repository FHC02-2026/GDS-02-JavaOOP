package salary;

public class BankAppDemo {

    public static void main(String[] args) {

        SalaryAccount account1 = new SalaryAccount("Anna Berger", "AT611904300234573201", "BKAUATWWXXX");
        //account1.init("Anna Berger", "AT611904300234573201", "BKAUATWWXXX");
        account1.print();

        SalaryAccount account2 = new SalaryAccount("Ben Huber", "AT483200000012345864", "RLNWATWWXXX");
        //account2.init("Ben Huber", "AT483200000012345864", "RLNWATWWXXX");
        account2.print();

        SalaryAccount account3 = new SalaryAccount("Clara Wagner", "DE89370400440532013000", "COBADEFFXXX");
        //account3.init("Clara Wagner", "DE89370400440532013000", "COBADEFFXXX");
        account3.print();
        System.out.println("SalaryAccount.runningNumber = " + SalaryAccount.runningNumber);
        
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


        SalaryAccount account4 = new SalaryAccount("Arno Nym", "AT001", "BIC1");
        account4.deposit(1_000_000);
        System.out.println("account4.getBalance() = " + account4.getBalance());

        account1.setOwner("Anna Berger Müller");

        System.out.println("SalaryAccount.isValidAmount(300) = " + SalaryAccount.isValidAmount(300));
        System.out.println("account1.isValidAmount(300) = " + account1.isValidAmount(300));


    }
}
