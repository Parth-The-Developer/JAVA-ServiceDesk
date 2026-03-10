import java.util.Scanner;

public class ITServiceDeskSystem {

    static Scanner input = new Scanner(System.in);

    static final int MAX_USERS = 100;

    // USER ARRAYS
    static String[] usernames = new String[MAX_USERS];
    static String[] passwords = new String[MAX_USERS]; // User passwords
    static String[] roles = new String[MAX_USERS]; // REQUESTER or TECHNICIAN
    static String[] requesterIDs = new String[MAX_USERS]; // Humber ID
    static String[] userType = new String[MAX_USERS]; // Student or Faculty
    static int totalUsers = 0;

    // TICKET ARRAYS
    static String[] ticketIDs = new String[MAX_USERS];
    static String[] ticketCategory = new String[MAX_USERS];
    static int[] ticketPriority = new int[MAX_USERS];
    static String[] ticketStatus = new String[MAX_USERS];
    static String[] ticketAssignedTech = new String[MAX_USERS];
    static String[] ticketShortDescription = new String[MAX_USERS];
    static String[] ticketRequesterIDs = new String[MAX_USERS];

    static int totalTickets = 0;
    static int ticketIDCounter = 1001;

    // SESSION VARIABLES
    static boolean isLoggedIn = false;
    static String currentUsername = "";
    static String currentUserRole = "";
    static String currentRequesterID = "";

    public static void main(String[] args) {
        initializeTechnicians();
        while (true) {
            if (!isLoggedIn)
                displayAuthMenu();
            else
                displayLoggedInMenu();
        }
    }

    // Preload technicians
    static void initializeTechnicians() {
        addUser("parth", "123", "TECHNICIAN", "N/A");
        addUser("kanayo", "123", "TECHNICIAN", "N/A");
        addUser("sahil", "123", "TECHNICIAN", "N/A");
        addUser("li", "123", "TECHNICIAN", "N/A");
        addUser("brain", "123", "TECHNICIAN", "N/A");
    }

    static void addUser(String username, String password, String role, String id) {
        usernames[totalUsers] = username;
        passwords[totalUsers] = password;
        roles[totalUsers] = role;
        requesterIDs[totalUsers] = id;
        totalUsers++;
    }

    static int findUserIndex(String username) {
        for (int i = 0; i < totalUsers; i++) {
            if (usernames[i].equals(username))
                return i;
        }
        return -1;
    }

    // Authentication menu
    static void displayAuthMenu() {
        System.out.println("\n===== AUTH MENU =====");
        System.out.println("1. Sign Up");
        System.out.println("2. Login");
        System.out.println("3. Exit");
        System.out.print("Select option: ");
        int choice = input.nextInt();
        input.nextLine();
        switch (choice) {
            case 1:
                signUp();
                break;
            case 2:
                login();
                break;
            case 3:
                System.exit(0);
            default:
                System.out.println("Invalid choice");
        }
    }

    // SIGN UP
    static void signUp() {
        System.out.print("Enter username: ");
        String username = input.nextLine();
        if (findUserIndex(username) != -1) {
            System.out.println("Username exists.");
            return;
        }

        System.out.print("Enter password: ");
        String password = input.nextLine();

        System.out.print("Are you a Student or Faculty? ");
        String type = input.nextLine();
        if (!type.equalsIgnoreCase("Student") && !type.equalsIgnoreCase("Faculty")) {
            System.out.println("Invalid type. Must be Student or Faculty.");
            return;
        }

        System.out.print("Enter Humber ID: ");
        String requesterID = input.nextLine();

        // Save user
        addUser(username, password, "REQUESTER", requesterID);
        userType[totalUsers - 1] = type;

        System.out.println("Sign up successful as " + type + ". You may now login.");
    }

    // LOGIN
    static void login() {
        System.out.print("Enter username: ");
        String username = input.nextLine();

        System.out.print("Enter password: ");
        String password = input.nextLine();

        int index = findUserIndex(username);
        if (index == -1) {
            System.out.println("User not found.");
            return;
        }

        if (!passwords[index].equals(password)) {
            System.out.println("Incorrect password.");
            return;
        }

        isLoggedIn = true;
        currentUsername = usernames[index];
        currentUserRole = roles[index];
        currentRequesterID = requesterIDs[index];

        System.out.println("Login successful! Logged in as " + currentUsername +
                (roles[index].equals("REQUESTER") ? " (" + userType[index] + ")" : ""));
    }

    static void displayLoggedInMenu() {
        if (currentUserRole.equals("REQUESTER"))
            requesterMenu();
        else
            technicianMenu();
    }

    // REQUESTER MENU
    static void requesterMenu() {
        int choice;
        do {
            System.out.println("\n=== REQUESTER MENU ===");
            System.out.println("1. Create Ticket");
            System.out.println("2. View My Tickets");
            System.out.println("3. Logout");
            System.out.print("Enter Input: ");
            choice = input.nextInt();
            input.nextLine();
            switch (choice) {
                case 1:
                    createTicket(currentRequesterID);
                    break;
                case 2:
                    viewMyTickets(currentRequesterID);
                    break;
                case 3:
                    logout();
                    break;
                default:
                    System.out.println("Invalid choice");
            }
        } while (choice != 3);
    }

    // PRIORITY: Password=1, Network=2, Software=3, Hardware=4, Other=5
    static int getPriorityByCategory(String category) {
        if (category.equalsIgnoreCase("Password"))
            return 1;
        else if (category.equalsIgnoreCase("Network"))
            return 2;
        else if (category.equalsIgnoreCase("Software"))
            return 3;
        else if (category.equalsIgnoreCase("Hardware"))
            return 4;
        else
            return 5;
    }

    // TECHNICIAN ASSIGNMENT
    static String getTechnicianByCategory(String category) {
        if (category.equalsIgnoreCase("Network"))
            return "parth";
        else if (category.equalsIgnoreCase("Software"))
            return "sahil";
        else if (category.equalsIgnoreCase("Hardware"))
            return "kanayo";
        else if (category.equalsIgnoreCase("Password"))
            return "li";
        else
            return "brain";
    }

    // CREATE TICKET
    static void createTicket(String requesterID) {
        System.out.print("Enter description: ");
        String desc = input.nextLine();

        System.out.print("Enter category (Password/Network/Software/Hardware/Other): ");
        String category = input.nextLine();

        int priority = getPriorityByCategory(category);
        String technician = getTechnicianByCategory(category);

        String status = "Open"; // Always Open at creation

        String ticketID = String.valueOf(ticketIDCounter++);
        ticketIDs[totalTickets] = ticketID;
        ticketShortDescription[totalTickets] = desc;
        ticketCategory[totalTickets] = category;
        ticketPriority[totalTickets] = priority;
        ticketAssignedTech[totalTickets] = technician;
        ticketStatus[totalTickets] = status;
        ticketRequesterIDs[totalTickets] = requesterID;

        totalTickets++;

        System.out.println("\nTicket Created!");
        System.out.println("Ticket ID: " + ticketID);
        System.out.println("Category: " + category);
        System.out.println("Assigned Technician: " + technician);
        System.out.println("Priority: " + priority);
        System.out.println("Status: " + status);
    }

    static void viewMyTickets(String requesterID) {
        for (int i = 0; i < totalTickets; i++) {
            if (ticketRequesterIDs[i].equals(requesterID)) {
                System.out.println("\nTicket ID: " + ticketIDs[i]);
                System.out.println("Category: " + ticketCategory[i]);
                System.out.println("Priority: " + ticketPriority[i]);
                System.out.println("Technician: " + ticketAssignedTech[i]);
                System.out.println("Status: " + ticketStatus[i]);
                System.out.println("Description: " + ticketShortDescription[i]);
            }
        }
    }

    // TECHNICIAN MENU
    static void technicianMenu() {
        int choice;
        do {
            System.out.println("\n=== TECHNICIAN MENU ===");
            System.out.println("1. View Tickets");
            System.out.println("2. Close Ticket");
            System.out.println("3. Logout");
            choice = input.nextInt();
            input.nextLine();
            switch (choice) {
                case 1:
                    viewAllTickets();
                    break;
                case 2:
                    closeTicket();
                    break;
                case 3:
                    logout();
                    break;
                default:
                    System.out.println("Invalid choice");
            }
        } while (choice != 3);
    }

    static void viewAllTickets() {
        System.out.println("\nID   Category   Priority   Technician   Status");
        for (int i = 0; i < totalTickets; i++) {
            System.out.println(ticketIDs[i] + "   " + ticketCategory[i] + "   " +
                    ticketPriority[i] + "   " + ticketAssignedTech[i] + "   " +
                    ticketStatus[i]);
        }
    }

    static void closeTicket() {
        System.out.print("Enter Ticket ID: ");
        String id = input.nextLine();
        for (int i = 0; i < totalTickets; i++) {
            if (ticketIDs[i].equals(id)) {
                if (ticketStatus[i].equals("Closed")) {
                    System.out.println("Ticket already closed.");
                    return;
                }
                ticketStatus[i] = "Closed";
                System.out.println("Ticket closed.");
                return;
            }
        }
        System.out.println("Ticket not found.");
    }

    static void logout() {
        isLoggedIn = false;
        currentUsername = "";
        currentUserRole = "";
        currentRequesterID = "";
    }
}

//kanayo's comment