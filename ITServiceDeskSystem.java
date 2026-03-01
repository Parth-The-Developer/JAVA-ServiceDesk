import java.util.Scanner;

public class ITServiceDeskSystem {

    static Scanner input = new Scanner(System.in);

     
    // CONSTANTS
    
    static final int MAX_USERS = 100;

   
    // USER ARRAYS (Parallel Arrays)
    
    static String[] usernames = new String[MAX_USERS];
    static String[] passwords = new String[MAX_USERS];
    static String[] roles = new String[MAX_USERS];        // REQUESTER or TECHNICIAN
    static String[] requesterIDs = new String[MAX_USERS];

    static int totalUsers = 0;

    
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
        addUser("parth",   "parth123",   "TECHNICIAN", "N/A");
        addUser("kanayo",  "kanayo123",  "TECHNICIAN", "N/A");
        addUser("sahil",   "sahil123",   "TECHNICIAN", "N/A");
        addUser("li",      "li123",      "TECHNICIAN", "N/A");
        addUser("brain",   "brain123",   "TECHNICIAN", "N/A");
    }

    
     // One helper method to add any user — keeps code DRY (no repetition)
    static void addUser(String username, String password, String role, String id) {
        usernames[totalUsers]    = username;
        passwords[totalUsers]    = password;
        roles[totalUsers]        = role;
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

        int choice = input.nextInt();
        input.nextLine(); // clear buffer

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
            default:
                System.out.println("Invalid option. Try again.");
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
        totalUsers++;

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

    
    
}
//learning branch in git hub. Parth the developer