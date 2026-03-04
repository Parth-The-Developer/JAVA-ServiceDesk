import java.util.Scanner;

public class ITServiceDeskSystem {

    static Scanner input = new Scanner(System.in);

    // CONSTANTS

    static final int MAX_USERS = 100;

    // USER ARRAYS (Parallel Arrays)

    static String[] usernames = new String[MAX_USERS];
    static String[] passwords = new String[MAX_USERS];
    static String[] roles = new String[MAX_USERS]; // REQUESTER or TECHNICIAN
    static String[] requesterIDs = new String[MAX_USERS];

    static int totalUsers = 0;

    // ================= TICKET DATA =================

    // Maximum number of tickets
    static final int MAX_TICKETS = 200;

    // Parallel arrays to store ticket information
    static int[] ticketIDs = new int[MAX_TICKETS];
    static String[] ticketRequesterID = new String[MAX_TICKETS];
    static String[] ticketStatus = new String[MAX_TICKETS];

    // Track total tickets and auto-generate ID
    static int totalTickets = 0;
    static int nextTicketID = 1000;

    // SESSION VARIABLES

    static boolean isLoggedIn = false;
    static String currentUsername = "";
    static String currentUserRole = "";
    static String currentRequesterID = "";

    // MAIN METHOD

    public static void main(String[] args) {

        initializeTechnicians(); // Preload IT staff accounts

        // Dummy ticket added for testing IT staff features
        ticketIDs[totalTickets] = nextTicketID++;
        ticketRequesterID[totalTickets] = "N01779255";
        ticketStatus[totalTickets] = "Open";
        totalTickets++;

        //Infinite loop to keep the program running until user chooses to exit
        while (true) {

        if (!isLoggedIn) {
            displayAuthMenu();
        } else {

            if (currentUserRole.equals("TECHNICIAN")) {
                displayTechnicianMenu();
            } else {
                displayRequesterMenu();
            }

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
        addUser("parth", "parth", "TECHNICIAN", "N/A");
        addUser("kanayo", "kanayo", "TECHNICIAN", "N/A");
        addUser("sahil", "sahil", "TECHNICIAN", "N/A");
        addUser("li", "li", "TECHNICIAN", "N/A");
        addUser("brain", "brain", "TECHNICIAN", "N/A");
    }

    // One helper method to add any user — keeps code DRY (no repetition)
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
    System.out.println("Invalid input. Please enter a  number only.");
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

        if (!type.equalsIgnoreCase("Student") &&
                !type.equalsIgnoreCase("Faculty")) {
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

        System.out.println("\nLogged in as: " + currentUsername +
                " (" + currentUserRole + ")");

        System.out.println("1. Logout");
        System.out.println("2. Exit");
        System.out.print("Select option: ");

        int choice = input.nextInt();
        input.nextLine();

        if (choice == 1) {
            logout();
        } else if (choice == 2) {
            System.out.println("System shutting down...");
            System.exit(0);
        } else {
            System.out.println("Invalid choice.");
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



static void displayRequesterMenu() {

    System.out.println("\n===== REQUESTER MENU =====");
    System.out.println("1. Create Ticket");
    System.out.println("2. View My Tickets");
    System.out.println("3. Logout");
    System.out.print("Select option: ");

    int choice = input.nextInt();
    input.nextLine();

    switch (choice) {
        case 1:
            createTicket();
            break;
        case 2:
            viewMyTickets();
            break;
        case 3:
            logout();
            break;
        default:
            System.out.println("Invalid option.");
    }
}

static void displayTechnicianMenu() {

    System.out.println("\n===== TECHNICIAN MENU =====");
    System.out.println("1. View All Tickets");
    System.out.println("2. Search Ticket by ID");
    System.out.println("3. Logout");
    System.out.print("Select option: ");

    int choice = input.nextInt();
    input.nextLine();

    switch (choice) {
        case 1:
            viewAllTickets();
            break;
        case 2:
            searchTicketByID();
            break;
        case 3:
            logout();
            break;
        default:
            System.out.println("Invalid option.");
    }
}


// ================= VIEW ALL TICKETS =================
static void viewAllTickets() {

    if (totalTickets == 0) {
        System.out.println("No tickets found.");
        return;
    }

    System.out.println("\n===== ALL TICKETS =====");

    for (int i = 0; i < totalTickets; i++) {
        System.out.println("Ticket ID: " + ticketIDs[i]);
        System.out.println("Requester ID: " + ticketRequesterID[i]);
        System.out.println("Status: " + ticketStatus[i]);
        System.out.println("----------------------");
    }
}



// ================= SEARCH TICKET BY ID =================
static void searchTicketByID() {

    System.out.print("Enter Ticket ID: ");
    int id = input.nextInt();
    input.nextLine();

    int index = findTicketIndexByID(id);

    if (index == -1) {
        System.out.println("Ticket not found.");
        return;
    }

    System.out.println("Ticket ID: " + ticketIDs[index]);
    System.out.println("Requester ID: " + ticketRequesterID[index]);
    System.out.println("Status: " + ticketStatus[index]);
}


// ================= LINEAR SEARCH =================
static int findTicketIndexByID(int id) {

    for (int i = 0; i < totalTickets; i++) {
        if (ticketIDs[i] == id) {
            return i;
        }
    }

    return -1;
}

// ================= CREATE TICKET =================
static void createTicket() {
    if (totalTickets >= MAX_TICKETS) {
        System.out.println("Ticket limit reached.");
        return;
    }

    System.out.println("Creating new ticket...");
    ticketIDs[totalTickets] = nextTicketID++;
    ticketRequesterID[totalTickets] = currentRequesterID;
    ticketStatus[totalTickets] = "Open";
    totalTickets++;

    System.out.println("Ticket created successfully!");
}

// ================= VIEW MY TICKETS =================
static void viewMyTickets() {
    boolean found = false;

    System.out.println("\n===== YOUR TICKETS =====");

    for (int i = 0; i < totalTickets; i++) {
        if (ticketRequesterID[i].equals(currentRequesterID)) {
            System.out.println("Ticket ID: " + ticketIDs[i]);
            System.out.println("Status: " + ticketStatus[i]);
            System.out.println("----------------------");
            found = true;
        }
    }

    if (!found) {
        System.out.println("You have no tickets.");
    }
}

}






// parth commit