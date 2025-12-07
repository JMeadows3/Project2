import java.io.*;
import java.util.*;

public class PatientManager {
    private ArrayList<Patient> patients;
    private User currentUser;
    private Patient viewedPatient;

//============================== patientManager METHOD ( Initialization ) ==============================================

    public PatientManager(User user, ArrayList<Patient> patients) {
        this.patients = patients;
        this.currentUser = user;
        // Sort by ID
        sortPatients("ID"); // automatically sorts patients by ID making binary and all sorting easier and effiecient

        // If Patient is logged in, automatically set as currently viewed
        if (currentUser instanceof Patient) {
            viewedPatient = (Patient) currentUser;
        }
    }

//================================  VIEW PROFILE (getUserInfo) =========================================================

    public void getUserInfo() {

        System.out.println("\n       PROFILE     ");
        System.out.println("----------------------");
        System.out.println("     "+currentUser+"    ");
        System.out.println("-----------------------\n");
    }

//================================  updateUserInfo METHOD (updateUserInfo) =============================================

    public boolean updateUserInfo(Scanner scnr) { // for updating currently viewed / logged in profile

        if (viewedPatient == null) { // checks if it's a patient
            System.out.println("No current patient -- Please search for a patient first.");
            return true;
        }
        // if not a staff member and is a patient than it stops as only staff can update other patients information
        if (currentUser instanceof Patient && viewedPatient.getId() != currentUser.getId()) {
            System.out.println("\n         ** ACCESS DENIED: STAFF ONLY **\n");
            return true;
        }
        System.out.println("\n  ** UPDATING: " + viewedPatient.getFullName() + " **\n");
        System.out.println("(1) Full Name\n(2) Email\n(3) Password\n(4) Treatment Notes\n(5) Main Menu\n");
        System.out.print("Please Enter (1-5) for Update Choice: ");

        try {
            int option = scnr.nextInt();
            scnr.nextLine();

            return editChoice(option, scnr);

        } catch (Exception e) {
            System.out.println("Input error");
            return true;
        }
    }

//======================================== editChoice Method ( edit profile info )======================================

    private boolean editChoice(int option, Scanner scnr) { // Helper method for Edit Switch Case

        switch (option) { // lets the logged in person update their information and saves it to the CSV file

            case 1:
                System.out.print("\nNew Name: ");
                viewedPatient.setFullName(scnr.nextLine().trim());
                saveToFile();
                return true;

            case 2:
                System.out.print("\nNew Email: ");
                viewedPatient.setEmail(scnr.nextLine().trim());
                saveToFile();
                return true;

            case 3:
                System.out.print("\nNew Password: ");
                viewedPatient.setPassword(scnr.nextLine().trim());
                saveToFile();
                return true;

            case 4:
                System.out.print("\nNew Notes: ");
                viewedPatient.setNotes(scnr.nextLine().trim());
                saveToFile();
                return true;

            case 5:
                System.out.println("\nExiting Edit Options");
                return false;

            default:
                System.out.println("\n** Invalid choice **");
                return true;
        }
    }

//======================================  lookupPatient METHOD =========================================================

    public void lookupPatient(Scanner scnr) {

        if (currentUser instanceof Patient) { // if not a staff member then returned to menu
            System.out.println("\n        ** Access Denied: STAFF ONLY **\n");
            return;
        }
        System.out.print("\nPlease Enter Patients ID for search: ");

        try {
            int targetId = scnr.nextInt();
            sortPatients("ID");
            int index = binarySearch(targetId);

            if (index != -1) { // if binarySearch didn't return -1 ( failed input ) search for patient by id then get the index
                viewedPatient = patients.get(index);
                System.out.println("\n       ** Patient Found **");
                System.out.println(viewedPatient);
            } else {
                System.out.println("Patient ID: " + targetId + " ** not found **"); // safety net , if the return was not -1 but no patient found
                viewedPatient = null;
            }
        } catch (Exception e) {
            System.out.println("Invalid input format.");
        }
    }

//========================================  generateReports METHOD =====================================================

    public void generateReport(Scanner scnr) {

        if (currentUser instanceof Patient) { // if the current user is NOT staff then they are returned to menu
            System.out.println("\n         ACCESS DENIED: ** STAFF ONLY **\n");
            return;
        }

        System.out.print("ENTER FILE NAME FOR REPORT: ");
        String filename = scnr.next();

        if (filename == null) { // If filename is null, the user made an invalid choice
            return;
        }

        System.out.print("""
                   
                         ** Report Options **
                        
                     (1) Patients sorted by ID
                     (2) Patients sorted by Name
                     (3) All Emails sorted alphabetically
                     (4) Current User Information

                    Please enter (1-4) for the Above Options:""" +" ");

        // checks for valid option input before creating the new file and saving Patients information to that file
        try {
            int option = scnr.nextInt();

            try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {

                reportOptions(option, writer);
                System.out.println("\nSUCCESSFULLY SAVED TO -> " + filename);
            }
        } catch (IOException e) {
            System.out.println("File write error: " + e.getMessage());
        } catch (InputMismatchException e) {
            System.out.println("\n     ** Invalid input. Please enter a number **\n");
        }
    }

//======================================== reportOptions METHOD ========================================================

    private void reportOptions(int option, PrintWriter writer) {

        switch (option) {

            case 1:
                // List of Patients, sorted ascending by id
                sortPatients("ID");
                writer.println("     ** PATIENTS BY ID **");
                for (Patient p : patients) {
                    writer.println("ID: " + p.getId() + ", Name: " + p.getFullName() + ", Email: " + p.getEmail());
                }
                break;

            case 2:
                // List of Patients, sorted ascending by name
                sortPatients("NAME");
                writer.println("      ** PATIENTS BY NAME **");
                for (Patient p : patients) {
                    writer.println("Name: " + p.getFullName() + ", ID: " + p.getId() + ", Email: " + p.getEmail());
                }
                break;

            case 3:
                // List of all emails, sorted ascending alphabetically
                sortPatients("EMAIL");
                writer.println("      ** PATIENT EMAILS **");
                for (Patient p : patients) {
                    writer.println("Email: " + p.getEmail() + ", ID: " + p.getId() + ", Name: " + p.getFullName());
                }
                break;

            case 4:
                // get the current user Information
                writer.println("     ** Current User Information **");
                writer.println(currentUser.toString());
                break;

            default:
                writer.println("Invalid report option");
        }
    }

//========================================= binarySearch METHOD ========================================================

    private int binarySearch(int targetId) {

        int low = 0; // starting index position for search
        int high = patients.size() - 1; // end of arraylist for search

        while (low <= high) {

            int mid = (low + high) / 2; // gets the middle index number
            int midId = patients.get(mid).getId(); // ^ then gets the ID number of that index for comparison

            if (midId == targetId) { // if midID and the target ID are the same, return the target ID
                return mid;
            }
            else if (midId < targetId) { // if the Target ID is greater than our mid , we search the right half of the list
                low = mid + 1;
            }
            else { // ^ if the Target ID is less than our mid , we search the left half of the list
                high = mid - 1;
            }
        }
        return -1; // returns upon failure
    }

//========================================== saveToFile METHOD =========================================================

    private void saveToFile() {
        // saves over the original CSV file ( probably should make a back-up file ), replacing old with the updated changes
        try (PrintWriter writer = new PrintWriter(new FileWriter("resources/patient.csv"))) {

            for (Patient p : patients) writer.println(p.toCSV());
            System.out.println("** UPDATED DATABASE **");

        } catch (IOException e) {
            System.out.println("** Could not save to database **");
        }
    }

//=========================================== sortPatients METHOD ======================================================

    private void sortPatients(String criteria) { //rename criteria ..confusing me

        for (int i = 0; i < patients.size() - 1; i++) {
            int minIndex = i; // updates the lowest index checked with i

            for (int j = i + 1; j < patients.size(); j++) { // checks the index in front of i

                if (swapIndex(patients.get(j), patients.get(minIndex), criteria)) {
                    minIndex = j;  // if the value is of the index at j is smaller than i, minIndex because js index
                }
            }
            Patient temp = patients.get(minIndex); // temp to save min index for changing values
            patients.set(minIndex, patients.get(i)); // sets the new minIndex ( j ) with ( i )
            patients.set(i, temp); // swaps index i with minIndex ( j )
        }
    }

//====================================== swapIndex METHOD ==============================================================

    private boolean swapIndex(Patient p1, Patient p2, String criteria) {

        switch (criteria.toUpperCase()) {  // checks if the values of the patient we want to sort for sort Patient
            // if p1 = 2 and p2 = 3 than their index in patient will swap places
            case "ID":
                return p1.getId() < p2.getId();

            case "NAME":
                return p1.getFullName().compareToIgnoreCase(p2.getFullName()) < 0;

            case "EMAIL":
                return p1.getEmail().compareToIgnoreCase(p2.getEmail()) < 0;

            default:
                return false; // returns to menu if invalid input
        }
    }
}
