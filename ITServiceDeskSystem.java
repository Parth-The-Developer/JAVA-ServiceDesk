import java.util.Scanner;

public class ITServiceDeskSystem {

    static Scanner input = new Scanner(System.in);

    // ================= CONSTANTS =================
    static final int MAX_USERS = 100;
    static final int MAX_TICKETS = 200;
    static final int MAX_DEVICES = 20;

    // ================= USER ARRAYS =================
    static String[] usernames = new String[MAX_USERS];
    static String[] passwords = new String[MAX_USERS];
    static String[] roles = new String[MAX_USERS]; // REQUESTER / TECHNICIAN / MANAGER
    static String[] requesterIDs = new String[MAX_USERS];
    static String[] userType = new String[MAX_USERS]; // Student or Faculty

    static int totalUsers = 0;

    // ================= TICKET ARRAYS =================
    static int[] ticketIDs = new int[MAX_TICKETS];
    static String[] ticketRequesterID = new String[MAX_TICKETS];
    static String[] ticketStatus = new String[MAX_TICKETS];
    static String[] ticketTechnician = new String[MAX_TICKETS]; // fixed: unified name
    static String[] ticketShortDescription = new String[MAX_TICKETS];
    static String[] ticketCategory = new String[MAX_TICKETS];
    static int[] ticketPriority = new int[MAX_TICKETS];

    static int totalTickets = 0;
    static int nextTicketID = 1000;

    // ================= DEVICE ARRAYS =================
    static int[] deviceIDs = new int[MAX_DEVICES];
    static String[] deviceType = new String[MAX_DEVICES];
    static boolean[] deviceAvailable = new boolean[MAX_DEVICES];
    static int[] deviceTicketLink = new int[MAX_DEVICES];
    static String[] deviceCheckedOutBy = new String[MAX_DEVICES];

    static int totalDevices = 0;
    static int nextDeviceID = 500;

    // ================= SESSION VARIABLES =================
    static boolean isLoggedIn = false;
    static String currentUsername = "";
    static String currentUserRole = "";
    static String currentRequesterID = "";

    // ================= MAIN METHOD =================
    public static void main(String[] args) {

        initializeUsers();
        initializeDevices();

        // Dummy ticket for testing
        ticketIDs[totalTickets] = nextTicketID++;
        ticketRequesterID[totalTickets] = "N01779255";
        ticketStatus[totalTickets] = "Open";
        ticketTechnician[totalTickets] = "Unassigned";
        ticketShortDescription[totalTickets] = "Test ticket";
        ticketCategory[totalTickets] = "Other";
        ticketPriority[totalTickets] = 3;
        totalTickets++;

        while (true) {
            if (!isLoggedIn) {
                displayAuthMenu();
            } else {
                if (currentUserRole.equals("MANAGER"))
                    displayManagerMenu();
                else if (currentUserRole.equals("TECHNICIAN"))
                    displayTechnicianMenu();
                else
                    displayRequesterMenu();
            }
        }
    }

    // ================= INPUT VALIDATION =================
    static int getValidIntInput(int min, int max) {
        int choice = 0;
        boolean validChoice = false;

        while (!validChoice) {
            System.out.print("Enter your choice (" + min + "-" + max + "): ");

            if (input.hasNextInt()) {
                choice = input.nextInt();
                input.nextLine();

                if (choice >= min && choice <= max) {
                    validChoice = true;
                } else {
                    System.out.println("Error: Please enter a number between " + min + " and " + max + ".");
                }
            } else {
                System.out.println("Invalid input. Please enter a whole number.");
                input.nextLine();
            }
        }
        return choice;
    }

    // ================= INITIALIZATION =================

    static void initializeUsers() {
        addUser("parth", "parth", "TECHNICIAN", "N/A", "N/A");
        addUser("sahil", "sahil", "TECHNICIAN", "N/A", "N/A");
        addUser("li", "li", "TECHNICIAN", "N/A", "N/A");
        addUser("boss", "boss", "MANAGER", "N/A", "N/A");
    }

    static void initializeDevices() {
        addDevice("Laptop");
        addDevice("Laptop");
        addDevice("Charger");
        addDevice("Hotspot");
    }

    static void addDevice(String type) {
        deviceIDs[totalDevices] = nextDeviceID++;
        deviceType[totalDevices] = type;
        deviceAvailable[totalDevices] = true;
        deviceTicketLink[totalDevices] = -1;
        deviceCheckedOutBy[totalDevices] = "None";
        totalDevices++;
    }

    static void addUser(String username, String password, String role, String id, String type) {
        usernames[totalUsers] = username;
        passwords[totalUsers] = password;
        roles[totalUsers] = role;
        requesterIDs[totalUsers] = id;
        userType[totalUsers] = type;
        totalUsers++;
    }

    // ================= AUTH MENU =================

    static void displayAuthMenu() {
        System.out.println("\n===== AUTH MENU =====");
        System.out.println("1 Sign Up");
        System.out.println("2 Login");
        System.out.println("3 Exit");

        int choice = getValidIntInput(1, 3);

        switch (choice) {
            case 1: signUp();  break;
            case 2: login();   break;
            case 3:
                System.out.println("Exiting program...");
                System.exit(0);
        }
    }

    // ================= SIGNUP =================

    static void signUp() {

        System.out.print("Username: ");
        String username = input.nextLine();

        if (findUserIndex(username) != -1) {
            System.out.println("Username already exists.");
            return;
        }

        System.out.print("Password: ");
        String password = input.nextLine();

        System.out.print("Are you a Student or Faculty? ");
        String type = input.nextLine();

        if (!type.equalsIgnoreCase("Student") && !type.equalsIgnoreCase("Faculty")) {
            System.out.println("Invalid type. Must be Student or Faculty.");
            return;
        }

        System.out.print("Humber ID: ");
        String id = input.nextLine();

        addUser(username, password, "REQUESTER", id, type);

        System.out.println("Sign up successful as " + type + ".");
    }

    // ================= LOGIN =================

    static void login() {

        System.out.print("Username: ");
        String username = input.nextLine();

        System.out.print("Password: ");
        String password = input.nextLine();

        int index = findUserIndex(username);

        if (index == -1 || !passwords[index].equals(password)) {
            System.out.println("Invalid login.");
            return;
        }

        isLoggedIn = true;
        currentUsername = usernames[index];
        currentUserRole = roles[index];
        currentRequesterID = requesterIDs[index];

        System.out.println("Login successful! Logged in as " + currentUsername +
                (roles[index].equals("REQUESTER") ? " (" + userType[index] + ")" : ""));
    }

    // ================= LOGOUT =================

    static void logout() {
        isLoggedIn = false;
        currentUsername = "";
        currentUserRole = "";
        currentRequesterID = "";
        System.out.println("Logged out.");
    }

    // ================= REQUESTER MENU =================

    static void displayRequesterMenu() {

        System.out.println("\n===== REQUESTER MENU =====");
        System.out.println("1 Create Ticket");
        System.out.println("2 View My Tickets");
        System.out.println("3 Logout");

        int choice = getValidIntInput(1, 3);

        switch (choice) {
            case 1: createTicket();    break;
            case 2: viewMyTickets();   break;
            case 3: logout();          break;
        }
    }

    // ================= CREATE TICKET =================

    static void createTicket() {

        System.out.print("Enter description: ");
        String desc = input.nextLine();

        System.out.print("Enter category (Password/Network/Software/Hardware/Other): ");
        String category = input.nextLine();

        int priority = getPriorityByCategory(category);

        ticketIDs[totalTickets] = nextTicketID++;
        ticketRequesterID[totalTickets] = currentRequesterID;
        ticketShortDescription[totalTickets] = desc;
        ticketCategory[totalTickets] = category;
        ticketPriority[totalTickets] = priority;
        ticketStatus[totalTickets] = "Open";
        ticketTechnician[totalTickets] = "Unassigned";

        System.out.println("\nTicket Created!");
        System.out.println("Ticket ID: " + ticketIDs[totalTickets]);
        System.out.println("Category: " + category);
        System.out.println("Priority: " + priority);

        autoAssignTechnician(totalTickets);

        totalTickets++;
    }

    // ================= PRIORITY BY CATEGORY =================

    static int getPriorityByCategory(String category) {
        if (category.equalsIgnoreCase("Password"))  return 1;
        if (category.equalsIgnoreCase("Network"))   return 2;
        if (category.equalsIgnoreCase("Software"))  return 3;
        if (category.equalsIgnoreCase("Hardware"))  return 4;
        return 5;
    }

    // ================= AUTO ASSIGN =================

    static void autoAssignTechnician(int ticketIndex) {

        int techCount = 0;
        String[] techList = new String[MAX_USERS];

        for (int i = 0; i < totalUsers; i++) {
            if (roles[i].equals("TECHNICIAN")) {
                techList[techCount++] = usernames[i];
            }
        }

        int random = (int) (Math.random() * techCount);
        ticketTechnician[ticketIndex] = techList[random];

        System.out.println("System auto assigned technician: " + techList[random]);
    }

    // ================= MANAGER MENU =================

    static void displayManagerMenu() {

        System.out.println("\n===== MANAGER MENU =====");
        System.out.println("1 View All Tickets");
        System.out.println("2 Change Technician Assignment");
        System.out.println("3 Logout");

        int choice = getValidIntInput(1, 3);

        switch (choice) {
            case 1: viewAllTickets();          break;
            case 2: managerAssignTechnician(); break;
            case 3: logout();                  break;
        }
    }

    // ================= MANAGER ASSIGN =================

    static void managerAssignTechnician() {

        System.out.print("Enter Ticket ID: ");
        int id = input.nextInt();
        input.nextLine();

        int index = findTicketIndexByID(id);

        if (index == -1) {
            System.out.println("Ticket not found.");
            return;
        }

        System.out.print("Enter technician username: ");
        String tech = input.nextLine();

        int techIndex = findUserIndex(tech);

        if (techIndex == -1 || !roles[techIndex].equals("TECHNICIAN")) {
            System.out.println("Invalid technician.");
            return;
        }

        ticketTechnician[index] = tech;
        System.out.println("Manager reassigned technician to: " + tech);
    }

    // ================= TECHNICIAN MENU =================

    static void displayTechnicianMenu() {

        System.out.println("\n===== TECHNICIAN MENU =====");
        System.out.println("1 View All Tickets");
        System.out.println("2 Update Ticket Status");
        System.out.println("3 Device Checkout");
        System.out.println("4 Device Return");
        System.out.println("5 Search Ticket by ID");
        System.out.println("6 View Report");
        System.out.println("7 Logout");

        int choice = getValidIntInput(1, 7);

        switch (choice) {
            case 1: viewAllTickets();     break;
            case 2: updateTicketStatus(); break;
            case 3: deviceCheckout();     break;
            case 4: deviceReturn();       break;
            case 5: searchTicketByID();   break;
            case 6: viewReport();         break;
            case 7: logout();             break;
        }
    }

    // ================= VIEW TICKETS =================

    static void viewAllTickets() {

        for (int i = 0; i < totalTickets; i++) {

            System.out.println("Ticket ID:    " + ticketIDs[i]);
            System.out.println("Description:  " + ticketShortDescription[i]);
            System.out.println("Category:     " + ticketCategory[i]);
            System.out.println("Priority:     " + ticketPriority[i]);
            System.out.println("Status:       " + ticketStatus[i]);
            System.out.println("Technician:   " + ticketTechnician[i]);

            boolean deviceFound = false;
            for (int j = 0; j < totalDevices; j++) {
                if (deviceTicketLink[j] == ticketIDs[i]) {
                    System.out.println("Device:       " + deviceIDs[j] + " (" + deviceType[j] + ") given to " + deviceCheckedOutBy[j]);
                    deviceFound = true;
                }
            }
            if (!deviceFound) {
                System.out.println("Device:       None assigned");
            }

            System.out.println("----------------------");
        }
    }

    static void viewMyTickets() {

        for (int i = 0; i < totalTickets; i++) {

            if (ticketRequesterID[i].equals(currentRequesterID)) {

                System.out.println("Ticket ID:   " + ticketIDs[i]);
                System.out.println("Description: " + ticketShortDescription[i]);
                System.out.println("Category:    " + ticketCategory[i]);
                System.out.println("Priority:    " + ticketPriority[i]);
                System.out.println("Status:      " + ticketStatus[i]);
                System.out.println("Technician:  " + ticketTechnician[i]);
                System.out.println("----------------------");
            }
        }
    }

    // ================= UPDATE STATUS =================

    static void updateTicketStatus() {

        System.out.print("Ticket ID: ");
        int id = input.nextInt();
        input.nextLine();

        int index = findTicketIndexByID(id);

        if (index == -1) {
            System.out.println("Ticket not found.");
            return;
        }

        // Only assigned technician OR manager can update
        if (!currentUserRole.equals("MANAGER") && !ticketTechnician[index].equals(currentUsername)) {
            System.out.println("Access denied. You are not assigned to this ticket.");
            return;
        }

        if (ticketStatus[index].equals("Closed")) {
            System.out.println("Closed tickets cannot be modified.");
            return;
        }

        System.out.println("1 Open");
        System.out.println("2 In Progress");
        System.out.println("3 Closed");

        int choice = getValidIntInput(1, 3);

        if (choice == 1) ticketStatus[index] = "Open";
        if (choice == 2) ticketStatus[index] = "In Progress";
        if (choice == 3) ticketStatus[index] = "Closed";

        System.out.println("Ticket status updated to: " + ticketStatus[index]);
    }

    // ================= DEVICE CHECKOUT =================

    static void deviceCheckout() {

        System.out.print("Enter Ticket ID this device is for: ");
        int ticketID = input.nextInt();
        input.nextLine();

        int ticketIndex = findTicketIndexByID(ticketID);

        if (ticketIndex == -1) {
            System.out.println("Ticket not found.");
            return;
        }

        // Only the assigned technician can checkout for this ticket
        if (!ticketTechnician[ticketIndex].equals(currentUsername)) {
            System.out.println("Access denied. You are not assigned to ticket #" + ticketID);
            return;
        }

        System.out.println("Available Devices:");
        boolean anyAvailable = false;

        for (int i = 0; i < totalDevices; i++) {
            if (deviceAvailable[i]) {
                System.out.println("  ID: " + deviceIDs[i] + " | Type: " + deviceType[i]);
                anyAvailable = true;
            }
        }

        if (!anyAvailable) {
            System.out.println("No devices available.");
            return;
        }

        System.out.print("Enter Device ID to checkout: ");
        int devID = input.nextInt();
        input.nextLine();

        for (int i = 0; i < totalDevices; i++) {
            if (deviceIDs[i] == devID && deviceAvailable[i]) {
                deviceAvailable[i] = false;
                deviceTicketLink[i] = ticketID;
                deviceCheckedOutBy[i] = ticketRequesterID[ticketIndex];
                System.out.println("Device " + deviceIDs[i] + " (" + deviceType[i] + ") given to requester " + deviceCheckedOutBy[i] + " for Ticket #" + ticketID);
                return;
            }
        }

        System.out.println("Device not found or not available.");
    }

    // ================= DEVICE RETURN =================

    static void deviceReturn() {

        System.out.print("Enter Device ID: ");
        int id = input.nextInt();
        input.nextLine();

        for (int i = 0; i < totalDevices; i++) {
            if (deviceIDs[i] == id) {
                if (deviceAvailable[i]) {
                    System.out.println("Device is already available (not checked out).");
                    return;
                }
                deviceAvailable[i] = true;
                deviceTicketLink[i] = -1;
                deviceCheckedOutBy[i] = "None";
                System.out.println("Device " + deviceIDs[i] + " (" + deviceType[i] + ") returned.");
                return;
            }
        }

        System.out.println("Device ID not found.");
    }

    // ================= SEARCH TICKET BY ID =================

    static void searchTicketByID() {

        System.out.print("Enter Ticket ID to search: ");
        int id = input.nextInt();
        input.nextLine();

        int index = findTicketIndexByID(id);

        if (index == -1) {
            System.out.println("Ticket not found.");
            return;
        }

        System.out.println("Ticket ID:    " + ticketIDs[index]);
        System.out.println("Requester ID: " + ticketRequesterID[index]);
        System.out.println("Description:  " + ticketShortDescription[index]);
        System.out.println("Category:     " + ticketCategory[index]);
        System.out.println("Priority:     " + ticketPriority[index]);
        System.out.println("Status:       " + ticketStatus[index]);
        System.out.println("Technician:   " + ticketTechnician[index]);
        System.out.println("----------------------");
    }

    // ================= VIEW REPORT =================

    static void viewReport() {

        System.out.println("\n===== SYSTEM REPORT =====");

        int open = 0, inProgress = 0, closed = 0;
        for (int i = 0; i < totalTickets; i++) {
            if (ticketStatus[i].equals("Open"))            open++;
            else if (ticketStatus[i].equals("In Progress")) inProgress++;
            else if (ticketStatus[i].equals("Closed"))     closed++;
        }

        System.out.println("--- Tickets ---");
        System.out.println("Total:       " + totalTickets);
        System.out.println("Open:        " + open);
        System.out.println("In Progress: " + inProgress);
        System.out.println("Closed:      " + closed);

        int available = 0, checkedOut = 0;
        for (int i = 0; i < totalDevices; i++) {
            if (deviceAvailable[i]) available++;
            else checkedOut++;
        }

        System.out.println("--- Devices ---");
        System.out.println("Total:        " + totalDevices);
        System.out.println("Available:    " + available);
        System.out.println("Checked Out:  " + checkedOut);

        for (int i = 0; i < totalDevices; i++) {
            if (!deviceAvailable[i]) {
                System.out.println("  Device " + deviceIDs[i] + " (" + deviceType[i] + ") -> Ticket #" + deviceTicketLink[i] + " -> Requester: " + deviceCheckedOutBy[i]);
            }
        }

        System.out.println("=========================");
    }

    // ================= HELPERS =================

    static int findUserIndex(String username) {
        for (int i = 0; i < totalUsers; i++) {
            if (usernames[i].equals(username))
                return i;
        }
        return -1;
    }

    static int findTicketIndexByID(int id) {
        for (int i = 0; i < totalTickets; i++) {
            if (ticketIDs[i] == id)
                return i;
        }
        return -1;
    }
}