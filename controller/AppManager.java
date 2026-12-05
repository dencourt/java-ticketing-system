package controller;

public class AppManager {
    public static void accountMenu() {
        displayTitle("ACCOUNT SELECTION");
        System.out.println("1. User");
        System.out.println("2. Admin");
        System.out.println("3. Exit");
        System.out.println();

        int loginChoice = Validation.validateInt(1, 3);

        switch (loginChoice) {
            case 1:
                UserManager.userLogin();
                break;
            case 2:
                AdminManager.adminLogin();
                break;
            case 3:
                exitProgramme();
        }
    }

    public static void exitProgramme() {
        System.out.println("Thank you for using the ticketing service.");
        System.out.println("We hope you enjoyed using our services.");
    }

    public static void displayTitle(String title) {
        int spacing = (40 - title.length()) / 2;
        System.out.println("========================================");
        for (int i = 0; i < spacing; i++) {
            System.out.print(" ");
        }
        System.out.println(title);
        System.out.println("========================================");
        System.out.println();
    }
}