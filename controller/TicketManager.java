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

        System.out.println("Create a new ticket.");
        String confirmation = "y";

        do {
            System.out.println("Please provide a clear title for your issue.");
            System.out.println();
    
            String title = Validation.validateString("Title");
    
            System.out.println("Please select a category for your issue.");
    
            for (int i = 0; i < categories.length; i++) {
                System.out.println((i + 1) + ". " + categories[i]);
            }
    
            System.out.println();
            String category = categories[(Validation.validateInt(1, categories.length) - 1)];
    
            System.out.println("Please select a priority for your issue.");
            for (int i = 0; i < priorities.length; i++) {
                System.out.println((i + 1) + ". " + priorities[i]);
            }
    
            System.out.println();
            String priority = priorities[(Validation.validateInt(1, priorities.length) - 1)];
            
            System.out.println("Please provide a detailed description of your issue.");
            System.out.println();
            String description = Validation.validateString("Description");
    
            System.out.print("Confirm submission? (Y/N)");
            System.out.println();
            confirmation = Validation.validateYesNo();
    
            if (confirmation.equals("y")) {
                LocalDateTime date = LocalDateTime.now();
                String status = "Open";
                submitNewTicket(title, category, priority, description, date, user, status);
    
                System.out.println("Thank you. Your ticket has been submitted successfully.");
                System.out.println("A member of the support team will review your case and get in touch within the next 48 hours.");
                System.out.println();
                System.out.println("Submit another ticket? (Y/N)");
                System.out.println();
                confirmation = Validation.validateYesNo();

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
        addHistoryUpdate(newTicket, "Open", date, "Ticket created.");
        ticketCounter++;
    }

    public static void updateTicket(Ticket ticket, String status, LocalDateTime date, String comment) {
        ticket.setStatus(status);
        addHistoryUpdate(ticket, status, date, comment);
    }

    public static void addHistoryUpdate(Ticket ticket, String status, LocalDateTime date, String comment) {
        TicketHistory history = new TicketHistory(status, date, comment);
        ticket.getTicketHistory().add(history);
    }

    public static void viewTicket(Ticket ticket) {
        System.out.println("Here are the ticket details for Ticket: " + ticket.getID());
        System.out.println();
        System.out.println(ticket.toString());
        viewTicketHistory(ticket);
    }

    public static void viewTicketHistory(Ticket ticket) {
        System.out.println("Ticket history: ");
        System.out.println();
        for (int i = 0; i < ticket.getTicketHistory().size(); i++) {
            System.out.println(ticket.getTicketHistory().get(i).toString());
        }
    }

    public static void viewUserTickers(String user) {
        ArrayList<Ticket> userTickets = new ArrayList<>();

        for (int i = 0; i < tickets.size(); i++) {
            if (tickets.get(i).getCreatedBy().equals(user)) {
                userTickets.add(tickets.get(i));
            }
        }
        
        if (userTickets.size() == 0) {
            System.out.println("You have no tickets.");
            System.out.println();
            UserManager.userMainMenu(user);
        } else {
            int exitInt = userTickets.size() + 1;
            int userChoice;
            String userConfirmation = "y";

            do { 
                System.out.println("Here are your tickets.");
                System.out.println("Please select a ticket to view:");
                
                for (int i = 0; i < userTickets.size(); i++) {
                    System.out.println((i + 1) + ". " + userTickets.get(i).getID() + " - " + userTickets.get(i).getStatus());
                }
                System.out.println((exitInt) + ". Return to user menu");
                System.out.println();

                userChoice = Validation.validateInt(1, exitInt);

                if (!(userChoice == exitInt)) {
                    viewTicket(userTickets.get(userChoice - 1));
                    System.out.println();

                    if (userTickets.size() > 1){
                        System.out.println("View another ticket? (Y/N)");
                        userConfirmation = Validation.validateYesNo();
                    }
                }
            } while (!(userChoice == exitInt) || !(userConfirmation.equals("n")));

            UserManager.userMainMenu(user);
        }


    }

    public static void viewTicketSummary() {
        System.out.println("Ticket Summary:");
        System.out.println();
        System.out.println("There are currently no open tickets");
    }

    public static String[] splitString(String data, String delimiter) {
        String[] array = data.split(delimiter);
        return array;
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

        String[] sampleTickets = splitString(data, "#");

        for (int i = 0; i < sampleTickets.length; i++) {
            String[] ticketData = splitString(sampleTickets[i], "\\~");
            submitNewTicket(ticketData[1], ticketData[2], ticketData[3], ticketData[4], LocalDateTime.parse(ticketData[5]), ticketData[6], "Open");


            String[] historyData = splitString(ticketData[8], "\\$");
            for (int j = 0; j < historyData.length; j++) {
                String[] historyDetails = splitString(historyData[j], ";");
                updateTicket(tickets.get(tickets.size() - 1), historyDetails[0], LocalDateTime.parse(historyDetails[1]), historyDetails[2]);
            }
        }
    }
}
