package accounts;
import java.io.Console;

import utils.ConsoleUtils;

public class CheckingAccount extends AbstractAccount implements Account {
    private static final long MAX_LIMIT = 10_000_000L;
    private static final long MAX_WITH_LIM = 500_000L;
    private static final long MAX_DEP_LIM = 500_000L;
    private static final int MIN_LIMIT = 0;
    private static final int MIN_DEP_LIM = 1;
    private static final int MIN_WITH_LIM = 1;
    private int count=0;

    public CheckingAccount() {super(); count++;}

    public void deposit(double val){
        if((getBalance()+val)>MAX_LIMIT){
            IO.println("You've reached the max limit (10M EGP) in your account");
            ConsoleUtils.enterContinue();
            return;
        }
        if(Double.isNaN(val)){
            IO.println("Enter A Valid Number...");
            ConsoleUtils.enterContinue();
            return;
        }
        if(val>MAX_DEP_LIM){
            IO.println("Maximum Limit Per Deposit is 500K EGP");
            ConsoleUtils.enterContinue();
            return;
        }
        if(val<MIN_DEP_LIM){
            IO.println("Minimum Deposit Limit Is 1 EGP");
            ConsoleUtils.enterContinue();
            return;
        }
        setBalance(val+getBalance());
        transactions.add(new Transaction("Deposit",val,getAccID(),getBalance()));
        IO.println("Deposit Successful!");
        ConsoleUtils.enterContinue();
    }

    public void withdraw(double val){
        if (val>MAX_WITH_LIM){
            IO.println("Maximum Limit Per Withdrawal is 500K EGP");
            ConsoleUtils.enterContinue();
            return;
        }
        if(Double.isNaN(val)){
            IO.println("Enter A Valid Number...");
            ConsoleUtils.enterContinue();
            return;
        }
        if((getBalance()-val)<MIN_LIMIT){
            IO.println("Insufficent funds in the account");
            ConsoleUtils.enterContinue();
            return;
        }
        if (val<MIN_WITH_LIM){
            IO.println("Minimum Withdrawal is 1 EGP");
            ConsoleUtils.enterContinue();
            return;
        }
        setBalance(getBalance()-val);
        transactions.add(new Transaction("Withdrawal", val, getAccID(), getBalance()));
        IO.println("Withdraw Successful!");
        ConsoleUtils.enterContinue();
    }

    public String toString(){
        return "Checking Account #: "+getAccID()+
                "\nBalance: "+getBalance()+" EGP";
    }
}

