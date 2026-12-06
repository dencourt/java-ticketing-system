import controller.AppManager;
import controller.TicketManager;
import controller.Validation;

public class Main{
    public static void main(String[] args) {
        AppManager.displayTitle("WELCOME TO THE TICKING SYSTEM");
        System.out.println("A project by Courtney Mir");
        System.out.println();
        Validation.pressAnyKeyPrompt("begin");

        TicketManager.importClosedTickets();

        AppManager.accountMenu();
    }
}
