import java.util.Vector;

import accounts.Account;

public class Customer {
    private int id;
    private static int customer_count=0;
    private Vector <Account> accounts;
    private String name;

    public Customer(){
        name="null";
        id=++customer_count;
        accounts = new Vector<>();
    }

    public Customer(String name){
        this.name=name;
        id=++customer_count;
        accounts = new Vector<>();
    }

    public static int getCount(){
        return customer_count;
    }
}
