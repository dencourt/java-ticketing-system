package controller;
import java.io.File;
import java.io.FileNotFoundException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Scanner;
import model.Ticket;
import model.TicketHistory;

public class TicketManager {
    public static int ticketCounter = 1;
    public static ArrayList<Ticket> tickets = new ArrayList<>();

    public static void createNewTicket(String user) {
        String[] categories = {"Hardware", "Software", "Network", "Account"};
        String[] priorities = {"Low", "Medium", "High", "Critical"};

        String confirmation = "y";

        do {
            AppManager.displayTitle("CREATE NEW TICKET");
            String title = Validation.validateString("Title");
    
            System.out.println("Category:");
            for (int i = 0; i < categories.length; i++) {
                System.out.println((i + 1) + ". " + categories[i]);
            }
            System.out.println();

            String category = categories[(Validation.validateInt(1, categories.length) - 1)];
    
            System.out.println("Priority:");
            for (int i = 0; i < priorities.length; i++) {
                System.out.println((i + 1) + ". " + priorities[i]);
            }
            System.out.println();

            String priority = priorities[(Validation.validateInt(1, priorities.length) - 1)];
            
            String description = Validation.validateString("Description");
    
            confirmation = Validation.validateYesNo("Confirm submission?");
    
            if (confirmation.equals("y")) {
                LocalDateTime date = LocalDateTime.now();
                String status = "New";
                submitNewTicket(title, category, priority, description, date, user, status);
                AppManager.displayTitle("TICKET SUBMITTED");
                System.out.println("Thank you. Your ticket has been submitted successfully.");
                System.out.println("A member of the support team will review your case and get in touch within the next 48 hours.");
                System.out.println();
                confirmation = Validation.validateYesNo("Submit another ticket?");

            } else if (confirmation.equals("n")) {
                System.out.println("Ticket creation cancelled.");
                System.out.println();
            }
            
        } while (!confirmation.equals("n"));
        UserManager.userMainMenu(user);
    }

    public static void submitNewTicket(String title, String category, String priority, String description, LocalDateTime date, String user, String status) {
        Ticket newTicket = new Ticket("ID-" + ticketCounter, title, category, priority, description, date, user, status);
        tickets.add(newTicket);
        addHistoryUpdate(newTicket, "New", date, "Ticket created.");
        ticketCounter++;
    }
    public static void createTicketUpdate(Ticket ticket) {
        String[] statuses = {"New", "In Progress", "Resolved", "Closed"}; 
        AppManager.displayTitle("UPDATE TICKET: " + ticket.getID());

        System.out.println("Status:");
        for (int i = 0; i < statuses.length; i++) {
            System.out.println((i + 1) + ". " + statuses[i]);
        }
        System.out.println();
        String status = statuses[(Validation.validateInt(1, statuses.length) - 1)];

        String comment = Validation.validateString("Comment");

        String confirmation = Validation.validateYesNo("Confirm update?");

        if (confirmation.equals("y")) {
            LocalDateTime date = LocalDateTime.now();
            submitTicketUpdate(ticket, status, date, comment);
            AppManager.displayTitle("TICKET UPDATED");
            Validation.pressAnyKeyPrompt("continue");
        } else if (confirmation.equals("n")) {
            System.out.println("Ticket update cancelled.");
            System.out.println();
        }
    }

    public static void submitTicketUpdate(Ticket ticket, String status, LocalDateTime date, String comment) {
        ticket.setStatus(status);
        addHistoryUpdate(ticket, status, date, comment);
    }

    public static void searchTicket() {
        AppManager.displayTitle("TICKET SEARCH");
        String ticketID = Validation.validateString("Enter ticket ID");

        for (int i = 0; i < tickets.size(); i++) {
            if (ticketID.equals(tickets.get(i).getID())) {
                viewTicket(tickets.get(i));

                if (!(tickets.get(i).getStatus().equals("Closed"))) {
                    String updateTicket = Validation.validateYesNo("Update ticket?");

                    if (updateTicket.equals("y")) {
                        createTicketUpdate(tickets.get(i));
                    }
                }
             } 
        } 
        System.out.println("Ticket not found.");
        AdminManager.adminMainMenu();
    }
    
    public static void addHistoryUpdate(Ticket ticket, String status, LocalDateTime date, String comment) {
        TicketHistory history = new TicketHistory(status, date, comment);
        ticket.getTicketHistory().add(history);
    }

    public static void viewTicket(Ticket ticket) {
        AppManager.displayTitle("TICKET DETAILS: " + ticket.getID());
        System.out.println(ticket.toString());
        Validation.pressAnyKeyPrompt("view ticket history");
        viewTicketHistory(ticket);
    }

    public static void viewTicketHistory(Ticket ticket) {
        AppManager.displayTitle("TICKET HISTORY: " + ticket.getID());
        for (int i = 0; i < ticket.getTicketHistory().size(); i++) {
            System.out.println(ticket.getTicketHistory().get(i).toString());
        }
        System.out.println();
        Validation.pressAnyKeyPrompt("continue");
    }

    public static void viewUserTickers(String user) {
        ArrayList<Ticket> userTickets = new ArrayList<>();

        for (int i = 0; i < tickets.size(); i++) {
                if (tickets.get(i).getCreatedBy().equals(user)) {
                    userTickets.add(tickets.get(i));
                }
            }
        
        int exitInt = userTickets.size() + 1;
        int userChoice = 0;

        do {
            AppManager.displayTitle("VIEW MY TICKETS");
            
            if (userTickets.size() == 0) {
                System.out.println("You have no tickets.");
                System.out.println();
                UserManager.userMainMenu(user);
            } else {
                for (int i = 0; i < userTickets.size(); i++) {
                        System.out.println((i + 1) + ". " + userTickets.get(i).getID() + " - " + userTickets.get(i).getStatus());
                    }
                    
                System.out.println((exitInt) + ". Return to user menu");
                System.out.println();
                    
                userChoice = Validation.validateInt(1, exitInt);

                if (!(userChoice == exitInt)) {
                    viewTicket(userTickets.get(userChoice - 1));
                    System.out.println();
                }
            }
        } while (userChoice != exitInt);

        UserManager.userMainMenu(user);
    }

    public static ArrayList<Ticket> getOpenTickets() {
        ArrayList<Ticket> openTickets = new ArrayList<>();
        for (int i = 0; i < tickets.size(); i++) {
            if (tickets.get(i).getStatus().equals("New") || tickets.get(i).getStatus().equals("In Progress") || tickets.get(i).getStatus().equals("Resolved")) {
                openTickets.add(tickets.get(i));
            }
        }
        return openTickets;
    }

    public static void viewTicketSummary() {
        int openTicketCount = getOpenTickets().size();

        System.out.println("Open tickets:   " + openTicketCount);
        System.out.println("Closed tickets: " + (tickets.size() - openTicketCount));
        System.out.println();
    }

    public static void viewOpenTickets() {
        int exitInt = 0;
        int userChoice = 0;
        String confirmation = "y";

        do {
            ArrayList<Ticket> openTickets = getOpenTickets();
            exitInt = openTickets.size() + 1;
            AppManager.displayTitle("VIEW OPEN TICKETS");
            
            if (openTickets.size() == 0) {
                System.out.println("There are no open tickets.");
                System.out.println();
                AdminManager.adminMainMenu();
            } else {
                for (int i = 0; i < openTickets.size(); i++) {
                        System.out.println((i + 1) + ". " + openTickets.get(i).getID() + " - " + openTickets.get(i).getStatus());
                    }
                System.out.println((exitInt) + ". Return to user menu");
                System.out.println();

                userChoice = Validation.validateInt(1, exitInt);

                if (!(userChoice == exitInt)) {
                    viewTicket(openTickets.get(userChoice - 1));
                    String updateTicket = Validation.validateYesNo("Update ticket?");

                    if (updateTicket.equals("y")) {
                        createTicketUpdate(openTickets.get(userChoice - 1));
                    }
                }
            }
        } while (userChoice != exitInt);
        AdminManager.adminMainMenu();
    }
    
    public static void importClosedTickets() {
        File file = new File("/workspaces/java-ticketing-system/data/closed_tickets.txt");
        String data = "";
        try (Scanner scanner = new Scanner(file)) {
            while (scanner.hasNextLine()) { 
                data = data + scanner.nextLine();
            }
        } catch (FileNotFoundException ex) {
            System.out.println("Error: File not found.");
        }

        String[] sampleTickets = data.split("\\#");

        for (int i = 0; i < sampleTickets.length; i++) {
            String[] ticketData = sampleTickets[i].split("\\~");
            submitNewTicket(ticketData[1], ticketData[2], ticketData[3], ticketData[4], LocalDateTime.parse(ticketData[5]), ticketData[6], "Open");

            String[] historyData = ticketData[8].split("\\$");
            for (int j = 0; j < historyData.length; j++) {
                String[] historyDetails = historyData[j].split("\\;");
                submitTicketUpdate(tickets.get(tickets.size() - 1), historyDetails[0], LocalDateTime.parse(historyDetails[1]), historyDetails[2]);
            }
        }
    }
}
