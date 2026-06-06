class BankAccount {
    int accountNumber;
    double balance;

    static String bankName = "State Bank";

    void display() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: " + balance);
        System.out.println("Bank Name: " + bankName);
        System.out.println();
    }

    public static void main(String[] args) {
        BankAccount b1 = new BankAccount();
        b1.accountNumber = 1001;
        b1.balance = 5000;

        BankAccount b2 = new BankAccount();
        b2.accountNumber = 1002;
        b2.balance = 10000;

        b1.display();
        b2.display();
    }
}