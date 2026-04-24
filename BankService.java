import java.util.HashMap;

public class BankService {

    private HashMap<Integer, BankAccount> accounts = new HashMap<>();

    public void createAccount(int accNo, String name, double balance) {

        BankAccount account =
                new BankAccount(accNo, name, balance);

        accounts.put(accNo, account);

        System.out.println("Account created successfully.");
    }

    public BankAccount getAccount(int accNo) {

        return accounts.get(accNo);
    }
}