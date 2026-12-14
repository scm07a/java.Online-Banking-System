package accounts;

import utils.ConsoleUtils;

public class SavingsAccount extends Account {
    // Egp Currency
    private static final long maxlimit = 1_000_000L;
    private static final long max_dep_lim = 100_000L;
    private static final long max_with_lim = 100_000L;
    private static final int minlimit = 500;
    private static final int min_dep_lim = 1;
    private static final int min_with_lim = 1;

    public SavingsAccount(){
        super();
    }

    public void deposit(double val){
        if((getBalance()+val)>maxlimit){
            IO.println("You've reached the max limit (1M EGP) in your account");
            ConsoleUtils.enterContinue();
            return;
        }
        if(val>max_dep_lim){
            IO.println("Maximum Limit Per Deposit is 100K EGP");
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

    public void withdraw(double val){
        if (val>max_with_lim){
            IO.println("Maximum Limit Per Withdrawal is 100K EGP");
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
            ConsoleUtils.enterContinue();
            return;
        }
        setBalance(getBalance()-val);
    }
}
