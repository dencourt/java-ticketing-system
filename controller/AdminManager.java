package controller;

public class AdminManager {
    public static void adminLogin() {
        AppManager.displayTitle("ADMIN LOGIN");
        String adminPassword = "Admin123";
        boolean passwordCorrect = Validation.verifyPassword(adminPassword);

        if (passwordCorrect) { 
            System.out.println("Login successful.");
            System.out.println();
            adminMainMenu();
        } else {
            System.out.println("Incorrect password. You will now be redirected to the main menu.");
            AppManager.accountMenu();
        }
    }

    public static void adminMainMenu() {
        AppManager.displayTitle("WELCOME ADMIN");
        TicketManager.viewTicketSummary();
        System.out.println("1. View open tickets");
        System.out.println("2. Search for a ticket");
        System.out.println("3. Logout");
        System.out.println();

        int adminMenuChoice = Validation.validateInt(1, 3);

        switch (adminMenuChoice) {
            case 1:
                TicketManager.viewOpenTickets();
                break;
            case 2:
                TicketManager.searchTicket();
                break;
            case 3:
                AppManager.accountMenu();
        }
    }
}
