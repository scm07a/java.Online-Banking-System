package accounts;
public class Transaction {
    private int id;
    private static int nextID=1;
    private int accountID;
    private String type; //Deposit or Withdraw
    private double amount;
    private double postBalance;
    public Transaction(String type, double amount, int accountID,double postBalance){
        id=nextID++;
        this.type=type;
        this.amount=amount;
        this.accountID=accountID;
        this.postBalance=postBalance;
    }
    public int getID() {return id;}
    public int getaccID() {return accountID;}
    public String getType() {return type;}
    public double getAmount() {return amount;}
    public double getPostBalance() {return postBalance;}
}
