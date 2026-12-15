package utils;

public class ConsoleUtils {
    public static void comingSoon() throws InterruptedException {
        IO.print("[W.I.P]Coming Soon.....");
        Thread.sleep(1000);
    }
    public static void clearScreen(){
        IO.println("\033[H\033[2J");
    }
    public static void enterContinue(){
        IO.print("Press Enter To Return To Main Menu...");
        IO.readln(); 
    }
}
