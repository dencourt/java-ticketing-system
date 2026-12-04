import controller.AppManager;
import controller.TicketManager;

public class Main{
    public static void main(String[] args) {
        // Welcome message
        System.out.println("========================================");
        System.out.println("    Welcome to the ticketing system.    ");
        System.out.println("========================================");
        System.out.println();

        TicketManager.importClosedTickets();
        AppManager.accountMenu();

    }
}
