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
    static String[] ticketRequesterType = new String[MAX_TICKETS]; // Student or Faculty
    static String[] ticketStatus = new String[MAX_TICKETS]; // Open / InProgress / Closed
    static String[] ticketTechnician = new String[MAX_TICKETS];
    static String[] ticketShortDescription = new String[MAX_TICKETS];
    static String[] ticketCategory = new String[MAX_TICKETS]; // Password/Network/Software/Hardware/Other
    static int[] ticketPriority = new int[MAX_TICKETS]; // 1=Critical 5=Low

    static int totalTickets = 0;
    static int nextTicketID = 100; // starts at 100 as per requirements

    // ================= DEVICE ARRAYS =================
    static String[] deviceIDs = new String[MAX_DEVICES]; // DEV-001 format
    static String[] deviceType = new String[MAX_DEVICES]; // Laptop / Charger / Hotspot
    static String[] deviceStatus = new String[MAX_DEVICES]; // Available / CheckedOut
    static String[] deviceCheckedOutTo = new String[MAX_DEVICES]; // requesterID of borrower
    static int[] deviceLinkedTicket = new int[MAX_DEVICES]; // linked ticket ID

    static int totalDevices = 0;
    static int nextDeviceNumber = 1;

    // ================= SESSION VARIABLES =================
    static boolean isLoggedIn = false;
    static String currentUsername = "";
    static String currentUserRole = "";
    static String currentRequesterID = "";
    static String currentUserType = "";

    // ================= MAIN METHOD =================
    public static void main(String[] args) {

        initializeUsers();
        initializeDevices();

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
        addUser("sahil", "sahil", "TECHNICIAN", "N/A", "N/A");
        addUser("lien", "lien", "TECHNICIAN", "N/A", "N/A");
        addUser("brian", "brian", "TECHNICIAN", "N/A", "N/A");
        addUser("sas", "sas", "TECHNICIAN", "N/A", "N/A");
        addUser("hassana", "hassana", "TECHNICIAN", "N/A", "N/A");
        addUser("boss", "boss", "MANAGER", "N/A", "N/A");
    }

    static void initializeDevices() {
        addDevice("Laptop");
        addDevice("Laptop");
        addDevice("Charger");
        addDevice("Mouse");
        addDevice("Mouse+"); // 5th device as required
    }

    static void addDevice(String type) {
        String id = "DEV-";
        if (nextDeviceNumber < 10)
            id += "00" + nextDeviceNumber;
        else if (nextDeviceNumber < 100)
            id += "0" + nextDeviceNumber;
        else
            id += nextDeviceNumber;

        nextDeviceNumber++;

        deviceIDs[totalDevices] = id;
        deviceType[totalDevices] = type;
        deviceStatus[totalDevices] = "Available";
        deviceCheckedOutTo[totalDevices] = "";
        deviceLinkedTicket[totalDevices] = -1;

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
            case 1:
                signUp();
                break;
            case 2:
                login();
                break;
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

        System.out.print("Humber ID (e.g. N01234567): ");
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
        currentUserType = userType[index];

        System.out.println("Login successful! Welcome, " + currentUsername +
                (roles[index].equals("REQUESTER") ? " (" + userType[index] + ")" : " [" + roles[index] + "]"));
    }

    // ================= LOGOUT =================

    static void logout() {
        isLoggedIn = false;
        currentUsername = "";
        currentUserRole = "";
        currentRequesterID = "";
        currentUserType = "";
        System.out.println("Logged out successfully.");
    }

    // ================= REQUESTER MENU =================

    static void displayRequesterMenu() {

        System.out.println("\n===== REQUESTER MENU =====");
        System.out.println("1 Create Ticket");
        System.out.println("2 View My Tickets");
        System.out.println("3 Logout");

        int choice = getValidIntInput(1, 3);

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
        }
    }

    // ================= CREATE TICKET =================

    static void createTicket() {

        System.out.print("Enter short description of the problem: ");
        String desc = input.nextLine();

        System.out.println("Select category:");
        System.out.println("  1 Password");
        System.out.println("  2 Network");
        System.out.println("  3 Software");
        System.out.println("  4 Hardware");
        System.out.println("  5 Other");

        int catChoice = getValidIntInput(1, 5);
        String category = "";
        switch (catChoice) {
            case 1:
                category = "Password";
                break;
            case 2:
                category = "Network";
                break;
            case 3:
                category = "Software";
                break;
            case 4:
                category = "Hardware";
                break;
            case 5:
                category = "Other";
                break;
        }

        int priority = getPriorityByCategory(category);

        ticketIDs[totalTickets] = nextTicketID++;
        ticketRequesterID[totalTickets] = currentRequesterID;
        ticketRequesterType[totalTickets] = currentUserType;
        ticketShortDescription[totalTickets] = desc;
        ticketCategory[totalTickets] = category;
        ticketPriority[totalTickets] = priority;
        ticketStatus[totalTickets] = "Open";
        ticketTechnician[totalTickets] = "Unassigned";

        System.out.println("\n--- Ticket Created Successfully ---");
        System.out.println("Ticket ID:   " + ticketIDs[totalTickets]);
        System.out.println("Category:    " + category);
        System.out.println("Priority:    " + priority + " (" + getPriorityLabel(priority) + ")");
        System.out.println("Status:      Open");

        autoAssignTechnician(totalTickets);

        totalTickets++;
    }

    // ================= PRIORITY HELPERS =================

    static int getPriorityByCategory(String category) {
        if (category.equalsIgnoreCase("Password"))
            return 1;
        if (category.equalsIgnoreCase("Network"))
            return 2;
        if (category.equalsIgnoreCase("Software"))
            return 3;
        if (category.equalsIgnoreCase("Hardware"))
            return 4;
        return 5;
    }

    static String getPriorityLabel(int priority) {
        switch (priority) {
            case 1:
                return "Critical";
            case 2:
                return "High";
            case 3:
                return "Medium";
            case 4:
                return "Low";
            case 5:
                return "Very Low";
            default:
                return "Unknown";
        }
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

        if (techCount == 0) {
            System.out.println("No technicians available for assignment.");
            return;
        }

        int random = (int) (Math.random() * techCount);
        ticketTechnician[ticketIndex] = techList[random];

        System.out.println("Assigned Technician: " + techList[random]);
    }

    // ================= MANAGER MENU =================

    static void displayManagerMenu() {

        System.out.println("\n===== MANAGER MENU =====");
        System.out.println("1 View All Tickets");
        System.out.println("2 Reassign Technician");
        System.out.println("3 View Reports");
        System.out.println("4 Logout");

        int choice = getValidIntInput(1, 4);

        switch (choice) {
            case 1:
                viewAllTickets();
                break;
            case 2:
                managerAssignTechnician();
                break;
            case 3:
                viewReport();
                break;
            case 4:
                logout();
                break;
        }
    }

    // ================= MANAGER ASSIGN =================

    static void managerAssignTechnician() {

        System.out.print("Enter Ticket ID: ");
        int id = input.nextInt();
        input.nextLine();

        int index = findTicketIndexByID(id);

        if (index == -1) {
            System.out.println("Ticket #" + id + " not found.");
            return;
        }

        // Cannot modify closed tickets
        if (ticketStatus[index].equals("Closed")) {
            System.out.println("Ticket #" + id + " is Closed and cannot be modified.");
            return;
        }

        System.out.print("Enter technician username: ");
        String tech = input.nextLine();

        int techIndex = findUserIndex(tech);

        if (techIndex == -1 || !roles[techIndex].equals("TECHNICIAN")) {
            System.out.println("Invalid technician username.");
            return;
        }

        ticketTechnician[index] = tech;
        System.out.println("Technician reassigned to: " + tech);
    }

    // ================= TECHNICIAN MENU =================

    static void displayTechnicianMenu() {

        System.out.println("\n===== TECHNICIAN MENU =====");
        System.out.println("1 View All Tickets");
        System.out.println("2 Update Ticket Status");
        System.out.println("3 Device Checkout");
        System.out.println("4 Device Return");
        System.out.println("5 Search Ticket by ID");
        System.out.println("6 View Reports");
        System.out.println("7 Logout");

        int choice = getValidIntInput(1, 7);

        switch (choice) {
            case 1:
                viewAllTickets();
                break;
            case 2:
                updateTicketStatus();
                break;
            case 3:
                deviceCheckout();
                break;
            case 4:
                deviceReturn();
                break;
            case 5:
                searchTicketByID();
                break;
            case 6:
                viewReport();
                break;
            case 7:
                logout();
                break;
        }
    }

    // ================= VIEW ALL TICKETS =================

    static void viewAllTickets() {

        if (totalTickets == 0) {
            System.out.println("No tickets in the system.");
            return;
        }

        System.out.println("\n========== ALL TICKETS ==========");
        for (int i = 0; i < totalTickets; i++) {

            System.out.println("Ticket ID:    " + ticketIDs[i]);
            System.out.println("Requester:    " + ticketRequesterID[i] + " (" + ticketRequesterType[i] + ")");
            System.out.println("Description:  " + ticketShortDescription[i]);
            System.out.println("Category:     " + ticketCategory[i]);
            System.out.println("Priority:     " + ticketPriority[i] + " - " + getPriorityLabel(ticketPriority[i]));
            System.out.println("Status:       " + ticketStatus[i]);
            System.out.println("Technician:   " + ticketTechnician[i]);

            boolean deviceFound = false;
            for (int j = 0; j < totalDevices; j++) {
                if (deviceLinkedTicket[j] == ticketIDs[i]) {
                    System.out.println("Device:       " + deviceIDs[j] + " (" + deviceType[j] + ") given to "
                            + deviceCheckedOutTo[j]);
                    deviceFound = true;
                }
            }
            if (!deviceFound) {
                System.out.println("Device:       None assigned");
            }

            System.out.println("----------------------------------");
        }
    }

    // ================= VIEW MY TICKETS =================

    static void viewMyTickets() {

        boolean found = false;

        System.out.println("\n========== MY TICKETS ==========");
        for (int i = 0; i < totalTickets; i++) {

            if (ticketRequesterID[i].equals(currentRequesterID)) {
                found = true;
                System.out.println("Ticket ID:   " + ticketIDs[i]);
                System.out.println("Description: " + ticketShortDescription[i]);
                System.out.println("Category:    " + ticketCategory[i]);
                System.out.println("Priority:    " + ticketPriority[i] + " - " + getPriorityLabel(ticketPriority[i]));
                System.out.println("Status:      " + ticketStatus[i]);
                System.out.println("Technician:  " + ticketTechnician[i]);
                System.out.println("----------------------------------");
            }
        }

        if (!found) {
            System.out.println("You have no tickets.");
        }
    }

    // ================= SEARCH TICKET BY ID =================

    static void searchTicketByID() {

        System.out.print("Enter Ticket ID to search: ");
        int id = input.nextInt();
        input.nextLine();

        int index = findTicketIndexByID(id);

        if (index == -1) {
            System.out.println("Ticket #" + id + " not found.");
            return;
        }

        System.out.println("\n--- Ticket Found ---");
        System.out.println("Ticket ID:    " + ticketIDs[index]);
        System.out.println("Requester:    " + ticketRequesterID[index] + " (" + ticketRequesterType[index] + ")");
        System.out.println("Description:  " + ticketShortDescription[index]);
        System.out.println("Category:     " + ticketCategory[index]);
        System.out.println("Priority:     " + ticketPriority[index] + " - " + getPriorityLabel(ticketPriority[index]));
        System.out.println("Status:       " + ticketStatus[index]);
        System.out.println("Technician:   " + ticketTechnician[index]);
        System.out.println("--------------------");
    }

    // ================= UPDATE TICKET STATUS =================

    static void updateTicketStatus() {

        System.out.print("Enter Ticket ID: ");
        int id = input.nextInt();
        input.nextLine();

        int index = findTicketIndexByID(id);

        if (index == -1) {
            System.out.println("Ticket #" + id + " not found.");
            return;
        }

        // Only assigned technician OR manager can update
        if (!currentUserRole.equals("MANAGER") && !ticketTechnician[index].equals(currentUsername)) {
            System.out.println("Access denied. You are not assigned to this ticket.");
            return;
        }

        // Cannot modify closed tickets
        if (ticketStatus[index].equals("Closed")) {
            System.out.println("Ticket #" + id + " is Closed and cannot be modified.");
            return;
        }

        System.out.println("Current status: " + ticketStatus[index]);
        System.out.println("Select new status:");

        // Enforce status flow: Open -> InProgress -> Closed
        if (ticketStatus[index].equals("Open")) {
            System.out.println("  1 InProgress");
            System.out.println("  2 Closed");
            int choice = getValidIntInput(1, 2);
            ticketStatus[index] = (choice == 1) ? "InProgress" : "Closed";

        } else if (ticketStatus[index].equals("InProgress")) {
            System.out.println("  1 Closed");
            getValidIntInput(1, 1);
            ticketStatus[index] = "Closed";
        }

        System.out.println("Ticket #" + id + " status updated to: " + ticketStatus[index]);
    }

    // ================= DEVICE CHECKOUT =================

    static void deviceCheckout() {

        System.out.print("Enter Ticket ID this device is for: ");
        int ticketID = input.nextInt();
        input.nextLine();

        int ticketIndex = findTicketIndexByID(ticketID);

        if (ticketIndex == -1) {
            System.out.println("Ticket #" + ticketID + " not found.");
            return;
        }

        // Cannot checkout device for a closed ticket
        if (ticketStatus[ticketIndex].equals("Closed")) {
            System.out.println("Cannot checkout device — Ticket #" + ticketID + " is Closed.");
            return;
        }

        // Only assigned technician can checkout
        if (!ticketTechnician[ticketIndex].equals(currentUsername)) {
            System.out.println("Access denied. You are not assigned to Ticket #" + ticketID + ".");
            return;
        }

        // Show available devices
        System.out.println("\nAvailable Devices:");
        boolean anyAvailable = false;
        for (int i = 0; i < totalDevices; i++) {
            if (deviceStatus[i].equals("Available")) {
                System.out.println("  " + deviceIDs[i] + " | " + deviceType[i]);
                anyAvailable = true;
            }
        }

        if (!anyAvailable) {
            System.out.println("No devices currently available.");
            return;
        }

        System.out.print("Enter Device ID to checkout (e.g. DEV-001): ");
        String devID = input.nextLine();

        int devIndex = findDeviceIndexByID(devID);

        if (devIndex == -1) {
            System.out.println("Device " + devID + " not found.");
            return;
        }

        if (deviceStatus[devIndex].equals("CheckedOut")) {
            System.out.println("Device " + devID + " is already checked out.");
            return;
        }

        deviceStatus[devIndex] = "CheckedOut";
        deviceCheckedOutTo[devIndex] = ticketRequesterID[ticketIndex];
        deviceLinkedTicket[devIndex] = ticketID;

        System.out.println("Device " + deviceIDs[devIndex] + " (" + deviceType[devIndex] +
                ") checked out to " + deviceCheckedOutTo[devIndex] +
                " for Ticket #" + ticketID + ".");
    }

    // ================= DEVICE RETURN =================

    static void deviceReturn() {

        System.out.print("Enter Device ID to return (e.g. DEV-001): ");
        String devID = input.nextLine();

        int devIndex = findDeviceIndexByID(devID);

        if (devIndex == -1) {
            System.out.println("Device " + devID + " not found.");
            return;
        }

        if (deviceStatus[devIndex].equals("Available")) {
            System.out.println("Device " + devID + " is already available — not checked out.");
            return;
        }

        deviceStatus[devIndex] = "Available";
        deviceCheckedOutTo[devIndex] = "";
        deviceLinkedTicket[devIndex] = -1;

        System.out.println("Device " + deviceIDs[devIndex] + " (" + deviceType[devIndex] + ") returned successfully.");
    }

    // ================= VIEW REPORT =================

    static void viewReport() {

        System.out.println("\n============ SYSTEM REPORT ============");

        // --- Ticket count by status ---
        int open = 0, inProgress = 0, closed = 0;
        for (int i = 0; i < totalTickets; i++) {
            if (ticketStatus[i].equals("Open"))
                open++;
            else if (ticketStatus[i].equals("InProgress"))
                inProgress++;
            else if (ticketStatus[i].equals("Closed"))
                closed++;
        }

        System.out.println("--- Tickets by Status ---");
        System.out.println("Open:        " + open);
        System.out.println("In Progress: " + inProgress);
        System.out.println("Closed:      " + closed);
        System.out.println("Total:       " + totalTickets);

        // --- Ticket count by category ---
        int password = 0, network = 0, software = 0, hardware = 0, other = 0;
        for (int i = 0; i < totalTickets; i++) {
            if (ticketCategory[i] == null)
                continue;
            if (ticketCategory[i].equalsIgnoreCase("Password"))
                password++;
            else if (ticketCategory[i].equalsIgnoreCase("Network"))
                network++;
            else if (ticketCategory[i].equalsIgnoreCase("Software"))
                software++;
            else if (ticketCategory[i].equalsIgnoreCase("Hardware"))
                hardware++;
            else
                other++;
        }

        System.out.println("\n--- Tickets by Category ---");
        System.out.println("Password: " + password);
        System.out.println("Network:  " + network);
        System.out.println("Software: " + software);
        System.out.println("Hardware: " + hardware);
        System.out.println("Other:    " + other);

        // --- Device availability ---
        int available = 0, checkedOut = 0;
        for (int i = 0; i < totalDevices; i++) {
            if (deviceStatus[i].equals("Available"))
                available++;
            else
                checkedOut++;
        }

        System.out.println("\n--- Device Availability ---");
        System.out.println("Total:       " + totalDevices);
        System.out.println("Available:   " + available);
        System.out.println("Checked Out: " + checkedOut);

        for (int i = 0; i < totalDevices; i++) {
            if (deviceStatus[i].equals("CheckedOut")) {
                System.out.println("  " + deviceIDs[i] + " (" + deviceType[i] +
                        ") -> Ticket #" + deviceLinkedTicket[i] +
                        " -> Requester: " + deviceCheckedOutTo[i]);
            }
        }

        // --- Technician workload ---
        System.out.println("\n--- Technician Workload (Open Tickets) ---");
        for (int i = 0; i < totalUsers; i++) {
            if (roles[i].equals("TECHNICIAN")) {
                int count = 0;
                for (int j = 0; j < totalTickets; j++) {
                    if (ticketTechnician[j] != null &&
                            ticketTechnician[j].equals(usernames[i]) &&
                            !ticketStatus[j].equals("Closed")) {
                        count++;
                    }
                }
                System.out.println(usernames[i] + ": " + count + " open ticket(s)");
            }
        }

        System.out.println("=======================================");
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

    static int findDeviceIndexByID(String id) {
        for (int i = 0; i < totalDevices; i++) {
            if (deviceIDs[i].equalsIgnoreCase(id))
                return i;
        }
        return -1;
    }
}