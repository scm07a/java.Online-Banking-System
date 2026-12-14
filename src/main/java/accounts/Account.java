package accounts;

import java.math.BigDecimal;

protected abstract class Account{
    protected BigDecimal balance;
    private int id;
    private static int nextID=1;
    protected Account(){
        balance = 0;
        id=nextID++;
    }
    public BigDecimal getBalance() {return balance;}
    public int getID() {return id;}
    public abstract void deposit(BigDecimal val);
    public abstract void withdraw(BigDecimal val);
}
