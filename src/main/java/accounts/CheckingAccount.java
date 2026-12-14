package accounts;
import utils.ConsoleUtils;

public class CheckingAccount extends Account {
    //Egp Currency
    private long maxlimit = 10000000;
    private int minlimit = 0;
    private int min_dep_lim = 1;
    private int min_with_lim = 1;
    private long max_with_lim = 500000;
    private long max_dep_lim = 500000;
    public CheckingAccount() {super();}

    public void deposit(double val){
        if((getBalance()+val)>maxlimit){
            IO.println("You've reached the max limit (10M EGP) in your account");
            ConsoleUtils.enterContinue();
            return;
        }
        if(val>max_dep_lim){
            IO.println("Maximum Limit Per Deposit is 500K EGP");
            ConsoleUtils.enterContinue();
            return;
        }
        if(val<min_dep_lim){
            IO.println("Minimum Deposit Limit Is 1 EGP");
            ConsoleUtils.enterContinue();
            return;
        }
        setBalance(val+getBalance());
    }

    public abstract void withdraw(double val){
        if (val>max_with_lim){
            IO.println("Maximum Limit Per Withdrawal is 500K EGP");
            ConsoleUtils.enterContinue();
            return;
        }
        if((getBalance()-val)<minlimit){
            IO.println("Insufficent funds in the account");
            ConsoleUtils.enterContinue();
            return;
        }
        if (val<min_with_lim){
            IO.println("Minimum Withdrawal is 1 EGP");
        }
    }
}
