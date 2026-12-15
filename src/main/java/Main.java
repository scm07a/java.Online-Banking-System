import utils.ConsoleUtils;
void main() throws InterruptedException{
    boolean isRunning = true;
    while (isRunning) {
        ConsoleUtils.clearScreen();
        IO.println("       ============= Online Banking System =============\n");
        IO.println("  Customer Count: "+Customer.getCount()+'\n');
        IO.println("        1.Create New Customer.       2.Create Bank Account.");
        IO.println("        3.Deposit.                   4.Withdraw.");
        IO.println("        5.View Accounts.             6.View Customer Information.");
        IO.println("        7.View Transaction History.  8.Edit Customer Name.");
        IO.println("                              0.Exit");
        int choice;
        try {
            choice = Integer.parseInt(IO.readln("Choice: "));
        } catch (NumberFormatException e) {
            IO.println("Invalid syntax, try again");
            continue;
        }
        switch (choice){
            case 1:
                ConsoleUtils.clearScreen();
                BankingService.createCustomer();
                break;
            case 2:
                ConsoleUtils.clearScreen();
                BankingService.createAccount();
                break;
            case 3:
                ConsoleUtils.clearScreen();
                BankingService.customerDeposit();
                break;
            case 4:
                ConsoleUtils.clearScreen();
                BankingService.customerWithdraw();
                break;
            case 5:
                ConsoleUtils.clearScreen();
                BankingService.viewCustomerAccounts();
                break;
            case 6:
                ConsoleUtils.clearScreen();
                ConsoleUtils.comingSoon();
                // BankingService.viewCustomerInfo();
                break;
            case 7:
                ConsoleUtils.clearScreen();
                ConsoleUtils.comingSoon();
                // BankingService.transHistory();
                break;
            case 8:
                ConsoleUtils.clearScreen();
                BankingService.editName();
                break;
            case 0:
                ConsoleUtils.clearScreen();
                if (BankingService.checkExit()) isRunning = false;
                break;
            default:
                IO.println("Invalid Input Try Again");
                break;
        }
    }
}
