import java.util.List;
import java.util.Vector;
import accounts.*;
import utils.ConsoleUtils;

public class BankingService {
    private static Vector<Customer> customers = new Vector<>();

    public static void createCustomer() throws InterruptedException{
        String name = IO.readln("Enter Customer Name: ").trim();
        customers.add(new Customer(name));
        IO.println("Customer Created Successfully");
        Thread.sleep(1000);
    }

    public static void createAccount() throws InterruptedException{
        while (true){
            Customer customer = getCustomer();
            if(customer==null){
                IO.println("The Customer Doesn't Exist");
                return;
            }
            IO.println("1. Checking Account.       2.Savings Account.");
            int choice;
            try{
                choice = Integer.parseInt(IO.readln("What type of account do you want to open? : "));
            }
            catch(NumberFormatException e){IO.println("Invalid Choice Try Again"); continue;}

            switch (choice){
                case 1:
                    customer.createCheckingAcc();
                    IO.println("Checking Account Created Successfully...");
                    Thread.sleep(1000);
                    break;
                case 2:
                    customer.createSavingsAcc();
                    IO.println("Savings Account Created Successfully...");
                    Thread.sleep(1000);
                    break;
                default:
                    IO.println("Invalid Choice Try Again");
                    break;
            }
            break;
        }
    }

    public static void customerDeposit() throws InterruptedException{
        while (true){
            Customer customer = getCustomer();

            if(customer==null){
                IO.println("The Customer Doesn't Exist");
                return;
            }

            IO.println("1.Checking Account.         2.Savings Account.");
            int choice;

            try{
                choice=Integer.parseInt(IO.readln("Which Account Do You Want To Deposit Into? : "));
            } catch (NumberFormatException e){
                IO.println("Invalid Input");
                continue;
            }

            switch (choice){
                case 1:{
                    int target=0;
                    try{
                        target = Integer.parseInt(IO.readln("Enter Account ID: "));
                    }catch (NumberFormatException e){
                        IO.println("Invalid Input Try Again...");
                        continue;
                    }
                        Account account = customer.getAccount(target);
                        if (account==null){
                            IO.println("Account Not Found");
                            return;
                        }
                        if (!(account instanceof CheckingAccount)){
                            IO.println("This isn't a checking account...");
                            return;
                        }
                        double amount=0;
                        try{
                        amount = Double.parseDouble(IO.readln("Enter The Amount: "));
                        }catch (NumberFormatException e){
                            IO.println("Invalid Input Try Again");
                            continue;
                        }
                        account.deposit(amount);
                        break;
                }
                case 2:{
                    int target = 0;
                    try{
                        target = Integer.parseInt(IO.readln("Enter Account ID: "));
                    }catch (NumberFormatException e){
                        IO.println("Invalid Input Try Again...");
                        continue;
                    }
                        Account account = customer.getAccount(target);
                        if (account==null){
                            IO.println("Account Not Found");
                            return;
                        }
                        if(!(account instanceof SavingsAccount)){
                            IO.println("This isn't a savings account...");
                            return ;
                        }
                        double amount=0;
                        try{
                        amount = Double.parseDouble(IO.readln("Enter The Amount: "));
                        }catch (NumberFormatException e){
                            IO.println("Invalid Input Try Again");
                            continue;
                        }
                        account.deposit(amount);
                        break;
                }
                case 3: 
                    IO.println("Invalid Input...");
                    Thread.sleep(1000);
                    return;
            }
            break;
        }
    }

    public static void customerWithdraw()throws InterruptedException{
        while (true){
            Customer customer = getCustomer();
            
            if(customer==null){
                IO.println("The Customer Doesn't Exist");
                return;
            }

            IO.println("1.Checking Account.         2.Savings Account.");
            int choice;

            try{
                choice=Integer.parseInt(IO.readln("Which Account Do You Want To Withdraw From? : "));
            } catch (NumberFormatException e){
                IO.println("Invalid Input");
                continue;
            }

            switch (choice){
                case 1:{
                        int target =0;
                        try{
                        target = Integer.parseInt(IO.readln("Enter Account ID: "));
                    }catch (NumberFormatException e){
                        IO.println("Invalid Input Try Again...");
                        continue;
                    }
                        Account account = customer.getAccount(target);
                        if (account==null){
                            IO.println("Account Not Found");
                            return;
                        }
                        if (!(account instanceof CheckingAccount)){
                            IO.println("This isn't a checking account...");
                            return;
                        }
                        double amount=0;
                        try{
                        amount = Double.parseDouble(IO.readln("Enter The Amount: "));
                        }catch (NumberFormatException e){
                            IO.println("Invalid Input Try Again");
                            continue;
                        }
                        account.withdraw(amount);
                        break;
                }
                case 2:{
                    int target = 0;
                    try{
                        target = Integer.parseInt(IO.readln("Enter Account ID: "));
                    }catch (NumberFormatException e){
                        IO.println("Invalid Input Try Again...");
                        continue;
                    }
                        Account account = customer.getAccount(target);
                        if (account==null){
                            IO.println("Account Not Found");
                            return;
                        }
                        if(!(account instanceof SavingsAccount)){
                            IO.println("This isn't a savings account...");
                            return;
                        }
                        double amount=0;
                        try{
                        amount = Double.parseDouble(IO.readln("Enter The Amount: "));
                        }catch (NumberFormatException e){
                            IO.println("Invalid Input Try Again");
                            continue;
                        }
                        account.withdraw(amount);
                        break;
                }
                case 3: 
                    IO.println("Invalid Input...");
                    Thread.sleep(1000);
                    return;
            }
            break;
        }
    }

    public static void viewCustomerAccounts(){
        while (true){
            Customer customer = getCustomer();
            if (customer == null){
                IO.println("Customer Doesn't Exist");
                return;
            }
            customer.viewAccs();
            ConsoleUtils.enterContinue();
            break;
        }
    }

    public static void viewCustomerInfo(){
        while (true){
            Customer customer = getCustomer();
            if (customer == null){
                IO.println("Customer Doesn't Exist");
                return;
            }
            IO.println("====== Customer Information ======");
            IO.println();
            IO.println("ID: #"+customer.getCustomerID());
            IO.println("Name: "+customer.getName());
            IO.println("Number Of Accounts: "+customer.getAccCount());
            IO.println("Total Balance: "+customer.getTotalBalance()+" EGP");
            IO.println("All Accounts:- ");
            customer.viewAccs();
            ConsoleUtils.enterContinue();
            break;
        }
    }

    public static void transHistory(){
            while (true){
            Customer customer = getCustomer();
            if (customer==null){
                IO.println("Customer doesn't Exist");
                return;
            }
            int target=0;
            try{
            target = Integer.parseInt(IO.readln("Enter Account ID: "));
            }catch(NumberFormatException e){
                IO.println("Invalid Input Try Again");
                continue;
            }
            Account account = customer.getAccount(target);
            if (account==null){
                IO.println("Account doesn't exist");
                return;
            }
            List <Transaction> transactions = account.getTransactions();
            IO.println("====== Transaction History ======");
            for (Transaction transaction : transactions){
                IO.println();
                IO.println("Transaction #: "+transaction.getID());
                IO.println("Account #: "+transaction.getaccID());
                IO.println("Transaction Type: "+transaction.getType());
                IO.println("Amount: "+transaction.getAmount()+" EGP");
                IO.println("Post Balance: "+ transaction.getPostBalance()+ " EGP");
            }
            ConsoleUtils.enterContinue();
            break;
    }
    }

    public static void editName() throws InterruptedException{
        Customer customer = getCustomer();
        if (customer==null){
                IO.println("Customer doesn't Exist");
                return;
            }
        IO.println("Previous Name: "+ customer.getName());
        String name = IO.readln("Enter New Name: ").trim();
        customer.setName(name);
        IO.println("Name changed successfully!");
        Thread.sleep(1000);
    }

    private static Customer getCustomer(){
        int id = 0;
        Customer customer;
        while (true){
            try{
                id = Integer.parseInt(IO.readln("Enter Customer ID: "));
            }
            catch(NumberFormatException e){
                IO.println("Invalid ID Try Again");
                continue;
            }

            customer = findCustomer(id);
            if(customer==null){
                return null;
            }
            break;
        }
        return customer;
    }
    public static boolean checkExit(){
        while (true){
        String choice = IO.readln("Are You Sure You Want To Exit? (Y/n): ").strip().trim().toLowerCase();
        if(choice.equals("y")) return true;
        else if(choice.equals("n")) return false;
        else{
            IO.println("Invalid Choice Try Again");
        }
        }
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
        return null;
    }
    
}
