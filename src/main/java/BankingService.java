import java.util.Vector;

public class BankingService {
    private static Vector<Customer> customers = new Vector<>();

    public static void createCustomer(){
        String name = IO.readln("Enter Customer Name: ").trim();
        customers.add(new Customer(name));
    }
    public static void createAccount(){
        try{
            int target = Integer.parseInt(IO.readln("Enter Customer ID: ");)
        }
        catch(NumberFormatException e){
            IO.println("Invalid ID Try Again");
            return;
        }

    }
}
