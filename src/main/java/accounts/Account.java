package accounts;

import java.util.List;

public interface Account {
    double getBalance();

    List<Transaction> getTransactions();

    int getAccID();

    void deposit(double val);

    void withdraw(double val);

    String toString();
}
