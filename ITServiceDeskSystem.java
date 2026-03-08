import java.util.Scanner;

public class ITServiceDeskSystem {

    static Scanner input = new Scanner(System.in);

    // CONSTANTS
    static final int MAX_USERS = 100;

    // USER ARRAYS
    static String[] usernames = new String[MAX_USERS];
    static String[] passwords = new String[MAX_USERS];
    static String[] roles = new String[MAX_USERS];// REQUESTER or TECHNICIAN
    static String[] requesterIDs = new String[MAX_USERS];
    static int totalUsers = 0;

    // TICKET ARRAYS
    static String[] ticketIDs = new String[MAX_USERS];
    static String[] ticketDescriptions = new String[MAX_USERS];
    static String[] ticketRequesterIDs = new String[MAX_USERS];
    static String[] ticketStatus = new String[100];
    static int totalTickets = 0;

    // SESSION VARIABLES
    static boolean isLoggedIn = false;
    static String currentUsername = "";
    static String currentUserRole = "";
    static String currentRequesterID = "";

    // MAIN METHOD
    public static void main(String[] args) {
        initializeTechnicians();   // Preload IT staff accounts

        while (true) {
            if (!isLoggedIn) {
                displayAuthMenu();
            } else {
                displayLoggedInMenu();
            }
        }
    }

    // FIND USER (LINEAR SEARCH)
    static int findUserIndex(String username) {
        for (int i = 0; i < totalUsers; i++) {
            if (usernames[i].equals(username)) {
                return i;
            }
        }
        return -1;
    }

    // PRELOAD TECHNICIAN ACCOUNTS
    static void initializeTechnicians() {
        addUser("parth", "parth123", "TECHNICIAN", "N/A");
        addUser("kanayo", "kanayo123", "TECHNICIAN", "N/A");
        addUser("sahil", "sahil123", "TECHNICIAN", "N/A");
        addUser("li", "li123", "TECHNICIAN", "N/A");
        addUser("brain", "brain123", "TECHNICIAN", "N/A");
    }

    // ADD USER
    static void addUser(String username, String password, String role, String id) {
        usernames[totalUsers] = username;
        passwords[totalUsers] = password;
        roles[totalUsers] = role;
        requesterIDs[totalUsers] = id;
        totalUsers++;
    }

    // AUTHENTICATION MENU
    static void displayAuthMenu() {
        System.out.println("\n===== AUTH MENU =====");
        System.out.println("1. Sign Up (Student/Faculty)");
        System.out.println("2. Login");
        System.out.println("3. Exit");
        System.out.print("Select option: ");

    if (input.hasNextInt()) {
    int choice = input.nextInt();
    input.nextLine(); // Clear the newline buffer

    // Check range before entering the switch
    if (choice < 1 || choice > 3) {
        System.out.println("Invalid option. Please choose 1, 2, or 3.");
    } else {
        switch (choice) {
            case 1:
                signUp();
                break;
            case 2:
                login();
                break;
            case 3:
                System.out.println("Goodbye!");
                System.exit(0);
                break;
        }
    }
    } else {
    System.out.println("Invalid input. Please enter a number only.");
    input.nextLine(); // Clear the "junk" input from the buffer
    }
    }

    // SIGN UP (Requester Only)
    static void signUp() {
        if (totalUsers >= MAX_USERS) {
            System.out.println("User limit reached.");
            return;
        }

        System.out.print("Enter username: ");
        String username = input.nextLine();
        if (findUserIndex(username) != -1) {
            System.out.println("Username already exists.");
            return;
        }

        System.out.print("Enter password: ");
        String password = input.nextLine();

        System.out.print("Enter requester type (Student/Faculty): ");
        String type = input.nextLine();
        if (!type.equalsIgnoreCase("Student") && !type.equalsIgnoreCase("Faculty")) {
            System.out.println("Invalid type. Must be Student or Faculty.");
            return;
        }

        System.out.print("Enter Humber ID: ");
        String requesterID = input.nextLine();

        addUser(username, password, "REQUESTER", requesterID);

        System.out.println("Sign up successful! You may now login.");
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

        System.out.println("Login successful!");
    }

    // LOGGED IN MENU
    static void displayLoggedInMenu() {
        System.out.println("\nLogged in as: " + currentUsername + " (" + currentUserRole + ")");

        if (currentUserRole.equalsIgnoreCase("REQUESTER")) {
            requesterMenu();
        } else { // TECHNICIAN menu (placeholder)
            System.out.println("1. Logout");
            System.out.println("2. Exit");
            System.out.print("Select option: ");
            int choice = input.nextInt();
            input.nextLine();

            if (choice == 1) logout();
            else if (choice == 2) { System.out.println("System shutting down..."); System.exit(0); }
            else System.out.println("Invalid choice.");
        }
    }

    // ===== REQUESTER MENU =====
    static void requesterMenu() {
        int choice;
        do {
            System.out.println("\n=== REQUESTER MENU ===");
            System.out.println("1. Create Ticket");
            System.out.println("2. View My Tickets");
            System.out.println("3. Search Ticket");
            System.out.println("4. Logout");
            System.out.print("Select option: ");
            choice = input.nextInt();
            input.nextLine(); // consume newline

            switch(choice) {
                case 1: createTicket(currentRequesterID); 
                break;
                case 2: viewMyTickets(currentRequesterID); 
                break;
                case 3: searchTicket(currentRequesterID); 
                break;
                case 4: logout(); 
                break;
                default: System.out.println("Invalid choice!");
            }
        } while(choice != 4 && isLoggedIn);
    }

    // ===== REQUESTER FUNCTIONS =====
    static void createTicket(String requesterID) {
        System.out.print("Enter issue description: ");
        String desc = input.nextLine();

        String ticketID = "TICK" + (totalTickets + 1);

        ticketIDs[totalTickets] = ticketID;
        ticketDescriptions[totalTickets] = desc;
        ticketRequesterIDs[totalTickets] = requesterID;
        ticketStatus[totalTickets] = "Open";
        totalTickets++;

        System.out.println("Ticket created successfully! Ticket ID: " + ticketID);
    }

    static void viewMyTickets(String requesterID) {
        boolean found = false;
        System.out.println("\n=== Your Tickets ===");
        for (int i = 0; i < totalTickets; i++) {
            if (ticketRequesterIDs[i].equals(requesterID)) {
                found = true;
                System.out.println("Ticket ID: " + ticketIDs[i]);
                System.out.println("Description: " + ticketDescriptions[i]);
                System.out.println("Status: " + ticketStatus[i]);
                System.out.println("-------------------");
            }
        }
        if (!found) {
            System.out.println("You have no tickets.");
        }
    }

    static void searchTicket(String requesterID) {
        System.out.print("Enter Ticket ID to search: ");
        String searchID = input.nextLine();

        boolean found = false;
        for (int i = 0; i < totalTickets; i++) {
            if (ticketIDs[i].equalsIgnoreCase(searchID) &&
                ticketRequesterIDs[i].equals(requesterID)) {
                found = true;
                System.out.println("\nTicket Found!");
                System.out.println("Ticket ID: " + ticketIDs[i]);
                System.out.println("Description: " + ticketDescriptions[i]);
                System.out.println("Status: " + ticketStatus[i]);
                break;
            }
        }

        if (!found) {
            System.out.println("No ticket found with ID " + searchID + " for your account.");
        }
    }

    // LOGOUT
    static void logout() {
        isLoggedIn = false;
        currentUsername = "";
        currentUserRole = "";
        currentRequesterID = "";
        System.out.println("Logged out successfully.");
    }
}

// Kelvin's commit