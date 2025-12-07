import java.util.Scanner;

public class Driver {
    public static void main(String[] args) {

        Scanner scnr = new Scanner(System.in);
        Login login = new Login();
        login.getData("resources/patient.csv");
        login.getData("resources/medicalstaff.csv");

        PatientManager manager = login.validUser(scnr); // runs the login sequence in Login class before giving menu option

        if (manager != null) {
            boolean online = true;
            while (online) { // loops while menuOption is True and ends program on False

                printMenu();
                if (!scnr.hasNextInt()) {
                    System.out.println("Invalid input. Please enter a number (1-5)");
                    scnr.next();
                    continue;
                }
                int option = scnr.nextInt();
                scnr.nextLine();
                online = menuOption(option, manager, scnr); // loop controller
            }
        }
        System.out.println("\nTHANK YOU FOR VISITING DR.PROJECTS CLINIC!\n");
        scnr.close();
    }

//===================================== PrintMenu METHOD ===============================================================

    private static void printMenu() {

        System.out.print("""
                    
                         ** MAIN MENU **
                         
                     (1) View Profile
                     (2) Edit Patient Information
                     (3) Lookup Patient ( Medical Staff Only )
                     (4) Generate Report ( Medical Staff Only )
                     (5) Logout
                     
                    Please enter (1-5) for the Above Options:""" +" ");

    }

//========================================= menuOption METHOD ==========================================================

    private static boolean menuOption(int option, PatientManager manager, Scanner scnr) {

        try { // loop to continue program as long as "exit" is not entered in login section or 5 for option
            boolean showPrompt = true;
            switch (option) {
                case 1:
                    manager.getUserInfo();
                    break;
                case 2:
                    showPrompt = manager.updateUserInfo(scnr);
                    break;
                case 3:
                    manager.lookupPatient(scnr);
                    break;
                case 4:
                    manager.generateReport(scnr);
                    break;
                case 5:
                    return false;
                default:
                    System.out.println("Not a Valid Option (1-5) -- Please Try again --\n");
                    return true;
            }
            if (showPrompt) {
                return menuPrompt(scnr);
            } else {
                return true; // Skip prompt and loop back to menu immediately
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            return true;
        }
    }

//======================================== menuPrompt METHOD ===========================================================

    private static boolean menuPrompt(Scanner scnr) { // lets them view their option, while instantly returning to menu
        System.out.println("-----------------------------------------------");
        System.out.print("   Enter -- (1) Menu | ' OR ' | (3) Logout -- : ");
        try {
            int option = scnr.nextInt();
            scnr.nextLine();
            System.out.println("-----------------------------------------------");

            if (option == 1) {
                return true;
            } else if (option == 3) {
                return false;
            } else {
                System.out.println("\n Invalid input  ** Returning to Menu **");
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            scnr.nextLine();
        }
        return true;
    }
}


