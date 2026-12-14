import utils.ConsoleUtils;
void main() {
    boolean isRunning = true;
    while (isRunning) {
        ConsoleUtils.clearScreen();
        IO.println("\n       ============= Online Banking System =============\n");
        IO.println("  Customer Count: "+Customer.getCount()+'\n');
        IO.println("        1.Create New Customer.       2.Create Bank Account.");
        IO.println("        3.Deposit.                   4.Withdraw.");
        IO.println("        5.View Accounts.             6.View Customer Information.");
        IO.println("        7.View Transaction History.  0.Exit.");
        String buff = IO.readln("Choice: ");
        int choice;
        try {
            choice = Integer.parseInt(buff);
        } catch (NumberFormatException e) {
            IO.println("Invalid syntax, try again");
            continue;
        }
        switch (choice) {
            case 1:
                BankingService.createCustomer();
                break;
            // case 2:
            //     BankingService.createAccount();
            //     break;
            // case 3:
            //     BankingService.deposit_cust();
            //     break;
            // case 4:
            //     BankingService.withdraw_cust();
            //     break;
            // case 5:
            //     BankingService.viewAccs();
            //     break;
            // case 6:
            //     BankingService.viewCustInfo();
            //     break;
            // case 7:
            //     BankingService.transHistory();
            //     break;
            case 0:
                // if (BankingService.checkExit()) isRunning = false;
                isRunning = false;
                break;
            default:
                IO.println("Invalid Input Try Again");
                break;
        }
    }
}
