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
                ConsoleUtils.clearScreen();
                BankingService.createCustomer();
                break;
            case 2:
                ConsoleUtils.clearScreen();
                ConsoleUtils.comingSoon();
                // BankingService.createAccount();
                break;
            case 3:
                ConsoleUtils.clearScreen();
                ConsoleUtils.comingSoon();
                // BankingService.deposit_cust();
                break;
            case 4:
                ConsoleUtils.clearScreen();
                ConsoleUtils.comingSoon();
                // BankingService.withdraw_cust();
                break;
            case 5:
                ConsoleUtils.clearScreen();
                ConsoleUtils.comingSoon();
                // BankingService.viewAccs();
                break;
            case 6:
                ConsoleUtils.clearScreen();
                ConsoleUtils.comingSoon();
                // BankingService.viewCustInfo();
                break;
            case 7:
                ConsoleUtils.clearScreen();
                ConsoleUtils.comingSoon();
                // BankingService.transHistory();
                break;
            case 0:
                ConsoleUtils.clearScreen();
                // if (BankingService.checkExit()) isRunning = false;
                isRunning = false;
                break;
            default:
                IO.println("Invalid Input Try Again");
                break;
        }
    }
}
