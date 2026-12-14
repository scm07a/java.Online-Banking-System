import java.util.ArrayList;

import accounts.Account;

public class Customer {
    private int id;
    private static int customer_count=0;
    private ArrayList <Account> accounts;
    private String name;

    Customer(){
        name="null";
        id++;
        customer_count++;
        accounts=new ArrayList<>();
    }
}
