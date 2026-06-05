public class BankAccount {

    int accountNumber;
    double balance;

    static String bankName = "State Bank";

    public void display() {
        System.out.println("Bank Name      : " + bankName);
        System.out.println("Account Number : " + accountNumber);
        System.out.println("Balance        : " + balance);
        System.out.println("------------------------");
    }

    public static void main(String[] args) {

        BankAccount acc1 = new BankAccount();
        acc1.accountNumber = 1001;
        acc1.balance = 5000.50;

        BankAccount acc2 = new BankAccount();
        acc2.accountNumber = 1002;
        acc2.balance = 12000.75;

        acc1.display();
        acc2.display();
    }
}