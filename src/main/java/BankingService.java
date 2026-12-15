import java.util.Vector;

public class BankingService {
    private static Vector<Customer> customers = new Vector<>();

    public static void createCustomer(){
        String name = IO.readln("Enter Customer Name: ").trim();
        customers.add(new Customer(name));
    }
    public static void createAccount(){
        while (true){
            try{
                int target = Integer.parseInt(IO.readln("Enter Customer ID: ");)
            }
            catch(NumberFormatException e){
                IO.println("Invalid ID Try Again");
                continue;
            }

            Customer found = findCustomer(target);
            IO.println("1. Checking Account.       2.Savings Account.");
            try{
                int choice = Integer.parseInt(IO.readln("What type of account do you want to open? : "));
            }
            catch(NumberFormatException e){IO.println("Invalid Choice Try Again"); continue;}

            switch (choice){
                case 1:
                    found.createCheckingAcc();
                    break;
                case 2:
                    found.createSavingsAcc();
                    break;
                default:
                    IO.println("Invalid Choice Try Again");
                    break;
            }
            break;
        }
    }

    boolean checkExit(){
        String choice = IO.readln("Are You Sure You Want To Exit? (Y/n): ").strip().trim().toLowerCase();
        if(choice.contains(y)) return true;
        return false;
    }

    private static Customer findCustomer(int target){
        int left=0 , right=customers.size()-1;
        while(left<=right){
            int mid = left+(right-left)/2;
            Customer current = customers.get(mid);
            if(target==current.getCustomerID()) return current;
            else if (target>current.getCustomerID()) left=mid+1;
            else right = mid-1;
        }
    }
    return null;
}
