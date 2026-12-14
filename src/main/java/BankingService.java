import java.util.Vector;

public class BankingService {
    private static Vector<Customer> customers = new Vector<>();

    public static void createCustomer(){
        String name = IO.readln("Enter Customer Name: ").trim();
        customers.add(new Customer(name));
    }
    
}
