package accounts;

import java.util.List;
import java.util.Vector;

abstract class AbstractAccount {
    private double balance;
    private final int id;
    protected final Vector<Transaction> transactions = new Vector<>();
    private static int nextID = 1;

    protected AbstractAccount() {
        balance = 0;
        id = nextID++;
    }

    public double getBalance() {
        return balance;
    }

    public List<Transaction> getTransactions() {
        return List.copyOf(transactions);
    }

    protected void setBalance(double balance) {
        this.balance = balance;
    }

    public int getAccID() {
        return id;
    }
}
