import java.util.Scanner;

public class Driver {
    public static void main(String[] args) {
        Scanner scnr = new Scanner(System.in);
        Login login = new Login();

        // 1. Setup Phase
        login.getData("resources/patient.csv");
        login.getData("resources/medicalstaff.csv");

        // 2. Login Phase
        PatientManager manager = login.validUser();
        if (manager != null) {
            boolean sessionActive = true;
            while (sessionActive) {

                printMenu(); // Calling your helper method

                if (!scnr.hasNextInt()) {
                    System.out.println("Invalid input. Please enter a number (1-5).");
                    scnr.next();
                    continue;
                }
                int choice = scnr.nextInt();
                scnr.nextLine();

                sessionActive = menuChoice(choice, manager);
            }
        }
//
        // 4. EXIT MESSAGE
        System.out.println("\nTHANK YOU FOR VISITING DR.PROJECTS CLINIC!");
        scnr.close();
    }

    private static void printMenu() {

        System.out.print("""
                    
                         ** MAIN MENU **
                         
                     (1) View Profile
                     (2) Edit Patient Information
                     (3) Lookup Patient (Medical Staff Only)
                     (4) Generate Report
                     (5) Exit
                     
                    Please enter (1-5) for the Above Options:  """);

    }

    private static boolean menuChoice(int choice, PatientManager manager) {

        try {
            switch (choice) {
                case 1:
                    manager.getUserInfo();       // Original Name
                    break;
                case 2:
                    manager.updateUserInfo();    // Original Name
                    break;
                case 3:
                    manager.lookupPatient();     // Original Name
                    break;
                case 4:
                    manager.generateReports();   // Original Name
                    break;
                case 5:
                    return false;
                default:
                    System.out.println("Not a Valid Option (1-5) -- Please Try again --\n");
                    return true;
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            return true;
        }
        return false;
    }
}


