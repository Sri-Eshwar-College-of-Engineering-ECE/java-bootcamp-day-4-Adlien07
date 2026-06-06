public class BankAccount {
    int accountNumber;
    double balance;

    static String bankName = "State Bank";

    void display() {
        System.out.println("Bank Name: " + bankName);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: " + balance);
        System.out.println();
    }

    public static void main(String[] args) {
        BankAccount acc1 = new BankAccount();
        acc1.accountNumber = 1001;
        acc1.balance = 25000;

        BankAccount acc2 = new BankAccount();
        acc2.accountNumber = 1002;
        acc2.balance = 35000;

        acc1.display();
        acc2.display();
    }
}