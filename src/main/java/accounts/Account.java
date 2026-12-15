package accounts;


public abstract class Account{
    private double balance;
    private int id;
    private static int nextID=1;
    protected Account(){
        balance = 0;
        id=nextID++;
    }
    public double getBalance() {return balance;}
    protected void setBalance(double balance){this.balance=balance;}
    public int getAccID() {return id;}
    public abstract void deposit(double val);
    public abstract void withdraw(double val);
    public abstract String toString();
}
