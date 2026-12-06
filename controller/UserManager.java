package controller;

public class UserManager {
    public static void userLogin() {
        AppManager.displayTitle("USER LOGIN");
        String[] userAccounts = {"Abby", "Bert", "Cathy", "Darren"};
        int exitInt = userAccounts.length + 1;

        for (int i = 0; i < userAccounts.length; i++) {
            System.out.println((i + 1) + ". " + userAccounts[i]);
        }
        System.out.println((exitInt) + ". Return to account selection");
        System.out.println();

        int userChoice = Validation.validateInt(1, exitInt);

        if (userChoice == exitInt) {
            AppManager.accountMenu();
        } else {
            String user = userAccounts[userChoice - 1];
            userMainMenu(user);
        }
    }

    public static void userMainMenu(String user) {
        AppManager.displayTitle("WELCOME " + user.toUpperCase());
        System.out.println("1. Create a new ticket");
        System.out.println("2. View my tickets");
        System.out.println("3. Logout");
        System.out.println();

        int userMenuChoice = Validation.validateInt(1, 3);

        switch (userMenuChoice) {
            case 1:
                TicketManager.createNewTicket(user);
                break;
            case 2:
                TicketManager.viewUserTickers(user);
                break;
            case 3:
                AppManager.accountMenu();
        }
    } 
}
