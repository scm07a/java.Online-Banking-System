package accounts;

import utils.ConsoleUtils;

public class SavingsAccount extends AbstractAccount implements Account {
    private static final long MAX_LIMIT = 1_000_000L;
    private static final long MAX_DEP_LIM = 100_000L;
    private static final long MAX_WITH_LIM = 100_000L;
    private static final int MIN_LIMIT = 500;
    private static final int MIN_DEP_LIM = 1;
    private static final int MIN_WITH_LIM = 1;
    private int count = 0;

    public SavingsAccount() {super(); count++;}

    public void deposit(double val){
        if((getBalance()+val)>MAX_LIMIT){
            IO.println("You've reached the max limit (1M EGP) in your account");
            ConsoleUtils.enterContinue();
            return;
        }
        if(Double.isNaN(val)){
            IO.println("Enter A Valid Number...");
            ConsoleUtils.enterContinue();
            return;
        }
        if(val>MAX_DEP_LIM){
            IO.println("Maximum Limit Per Deposit is 100K EGP");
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
        if(Double.isNaN(val)){
            IO.println("Enter A Valid Number...");
            ConsoleUtils.enterContinue();
            return;
        }
        if (val>MAX_WITH_LIM){
            IO.println("Maximum Limit Per Withdrawal is 100K EGP");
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
        return "Savings Account #: "+getAccID()+
                "\nBalance: "+getBalance()+" EGP";
    }
}

