public class BankAccount {

    private int accountNumber;
    private String accountHolder;
    private double balance;

    public BankAccount(int accountNumber, String accountHolder, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public synchronized void deposit(double amount) {
        balance += amount;
        System.out.println(Thread.currentThread().getName() +
                " deposited: " + amount +
                " | New Balance: " + balance);
    }

    public synchronized void withdraw(double amount) {

        if (balance >= amount) {
            balance -= amount;

            System.out.println(Thread.currentThread().getName() +
                    " withdrew: " + amount +
                    " | Remaining Balance: " + balance);

        } else {
            System.out.println(Thread.currentThread().getName() +
                    " attempted withdrawal of " + amount +
                    " but insufficient balance.");
        }
    }

    public synchronized void checkBalance() {
        System.out.println("Current Balance: " + balance);
    }
}