import java.util.Vector;

import accounts.Account;
import accounts.CheckingAccount;
import accounts.SavingsAccount;

public class Customer {
    private int id;
    private static int customer_count=0;
    private Vector <Account> accounts;
    private String name;

    public Customer(String name){
        this.name=name;
        id=++customer_count;
        accounts = new Vector<>();
    }

    public static int getCount(){
        return customer_count;
    }

    public void createCheckingAcc(){
        accounts.add(new CheckingAccount());
    }

    public void createSavingsAcc(){
        accounts.add(new SavingsAccount());
    }

    public int getCustomerID(){
        return id;
    }

    public String getName(){
        return name;
    }

    public void setName(String name){
        this.name = name;
    }

    public Account getAccount(int target){
        int left =0, right = accounts.size()-1;
        while(left<=right){
            int mid = left+(right-left)/2;
            Account current = accounts.get(mid);
            if (target==current.getAccID()) return current;
            else if(target>current.getAccID()) left=mid+1;
            else right = mid-1;
        }
        return null;
    }

    public int getAccCount(){
        return accounts.size();
    }

    public double getTotalBalance(){
        double total =0;
        for (Account a:accounts){
            total+=a.getBalance();
        }
        return total;
    }

    public void viewAccs(){
        for (Account a: accounts){
            IO.println();
            IO.println(a);
        }
    }
}
