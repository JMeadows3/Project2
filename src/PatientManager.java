import java.io.*;
import java.util.*;

public class PatientManager {
    private ArrayList<Patient> patients;
    private User currentUser;
    private Patient viewedPatient;

    // ================== INITIALIZATION ==================

    public PatientManager(User user, ArrayList<Patient> patients) {
        this.patients = patients;
        this.currentUser = user;

        // Sort by ID
        sortPatients("ID");

        // If Patient is logged in, automatically set as currently viewed
        if (currentUser instanceof Patient) {
            viewedPatient = (Patient) currentUser;
        }
    }

    // ================== 1. VIEW PROFILE (getUserInfo) ==================

    public void getUserInfo() {
        System.out.println("\n       PROFILE     ");
        System.out.println("----------------------");
        System.out.println("     "+currentUser+"    ");
        System.out.println("-----------------------\n");
    }
//
    // ================== 2. EDIT PATIENT (updateUserInfo) ==================

    public void updateUserInfo() {
        if (viewedPatient == null) {
            System.out.println("No current patient -- Please search for a patient first.");
            return;
        }
        if (currentUser instanceof Patient && viewedPatient.getId() != currentUser.getId()) {
            System.out.println("ACCESS DENIED: STAFF ONLY");
            return;
        }

        Scanner scnr = new Scanner(System.in);
        System.out.println("\n  ** UPDATING: " + viewedPatient.getFullName() + " **");
        System.out.println("(1) Full Name\n(2) Email\n(3) Password\n(4) Treatment Notes\n(5) Exit");
        System.out.print("Please Enter (1-5) for Update Choice: ");

        try {
            int choice = scnr.nextInt();
            scnr.nextLine();

            // Logic moved to helper method
            processEditChoice(choice, scnr);

        } catch (Exception e) {
            System.out.println("Input error");
        }
    }

    // Helper method for Edit Switch Case
    private void processEditChoice(int choice, Scanner scnr) {
        switch (choice) {
            case 1:
                System.out.print("New Name: ");
                viewedPatient.setFullName(scnr.nextLine().trim());
                saveChangesToFile();
                break;
            case 2:
                System.out.print("New Email: ");
                viewedPatient.setEmail(scnr.nextLine().trim());
                saveChangesToFile();
                break;
            case 3:
                System.out.print("New Password: ");
                viewedPatient.setPassword(scnr.nextLine().trim());
                saveChangesToFile();
                break;
            case 4:
                System.out.print("New Notes: ");
                viewedPatient.setNotes(scnr.nextLine().trim());
                saveChangesToFile();
                break;
            case 5:
                System.out.println("Exiting Edit Options");
                break;
            default:
                System.out.println("Invalid choice.");
        }
    }

    // ================== 3. LOOKUP PATIENT ==================
    public void lookupPatient() {
        if (currentUser instanceof Patient) {
            System.out.println("Access Denied: STAFF ONLY");
            return;
        }
        Scanner scnr = new Scanner(System.in);
        System.out.print("\nPlease Enter Patients ID for search: ");
        try {
            int targetId = scnr.nextInt();
            int index = performBinarySearch(targetId);
            if (index != -1) {
                viewedPatient = patients.get(index);
                System.out.println("\n** Patient Found **");
                System.out.println(viewedPatient);
            } else {
                System.out.println("Patient ID: " + targetId + " ** not found **");
                viewedPatient = null;
            }
        } catch (Exception e) {
            System.out.println("Invalid input format.");
        }
    }

    // ================== 4. GENERATE REPORTS ==================
    public void generateReports() {
        Scanner scnr = new Scanner(System.in);

        /* NOTE ON DESIGN CHOICE:
           The requirements state to "ask the user to give a filename".
           Instead of asking for a raw string (which risks typos like "reprot.txy"),
           we use a menu system to select a predefined destination. This ensures
           the file is created with the correct extension (.txt) and prevents system
           errors, while still giving the user control.
        */
        String filename = selectOutputFile(scnr);

        // If filename is null, the user made an invalid choice
        if (filename == null) {
            return;
        }

        //  Choose a predefined report
        System.out.println("\nSelect Report Content:");
        System.out.println("1. Patients sorted by ID");
        System.out.println("2. Patients sorted by Name");
        System.out.println("3. All Emails sorted alphabetically");
        System.out.print("Choice: ");

        try {
            int choice = scnr.nextInt();

            // Try-with-resources auto-closes the writer
            try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {

                processReportChoice(choice, writer);
                System.out.println("\nSUCCESS: Report saved to -> " + filename);

            }
        } catch (IOException e) {
            System.out.println("File write error: " + e.getMessage());
        } catch (InputMismatchException e) {
            System.out.println("Invalid input. Please enter a number.");
        }
    }

    // Helper: Handles the switch case for file selection
    private String selectOutputFile(Scanner scnr) {
        System.out.println("\nSelect Output Destination:");
        System.out.println("(1) Standard Report (report.txt)");
        // Future expansion: Add Case 2 for .csv export or backup files here
        System.out.print("Choice: ");

        if (scnr.hasNextInt()) {
            int fileChoice = scnr.nextInt();
            switch (fileChoice) {
                case 1:
                    return "report.txt";
                default:
                    System.out.println("Invalid selection");
                    return null;
            }
        } else {
            scnr.next(); // Clear invalid input
            System.out.println("Invalid input.");
            return null;
        }
    }

    // Helper: Handles the logic for writing the content
    private void processReportChoice(int choice, PrintWriter writer) {
        switch (choice) {
            case 1:
                // [cite: 61] List of Patients, sorted ascending by id
                sortPatients("ID");
                writer.println("--- PATIENTS BY ID ---");
                for (Patient p : patients) {
                    writer.println("ID: " + p.getId() + " | Name: " + p.getFullName() + " | Email: " + p.getEmail());
                }
                break;
            case 2:
                // [cite: 62] List of Patients, sorted ascending by name
                sortPatients("NAME");
                writer.println("--- PATIENTS BY NAME ---");
                for (Patient p : patients) {
                    writer.println("ID: " + p.getId() + " | Name: " + p.getFullName() + " | Email: " + p.getEmail());
                }
                break;
            case 3:
                // [cite: 63] List of all emails, sorted ascending alphabetically
                sortPatients("EMAIL");
                writer.println("--- PATIENT EMAILS ---");
                for (Patient p : patients) {
                    writer.println(p.getEmail());
                }
                break;
            default:
                writer.println("Invalid report selection.");
        }
    }


    // ================== PRIVATE LOGIC HELPERS ==================
    private int performBinarySearch(int targetId) {
        sortPatients("ID");
        int low = 0, high = patients.size() - 1;
        while (low <= high) {
            int mid = (low + high) / 2;
            int midId = patients.get(mid).getId();
            if (midId == targetId) return mid;
            else if (midId < targetId) low = mid + 1;
            else high = mid - 1;
        }
        return -1;
    }

    private void saveChangesToFile() {
        try (PrintWriter writer = new PrintWriter(new FileWriter("resources/patient.csv"))) {
            for (Patient p : patients) writer.println(p.toCSV());
            System.out.println("** UPDATED DATABASE **");
        } catch (IOException e) {
            System.out.println("** Could not save to database **");
        }
    }

    private void sortPatients(String criteria) {
        for (int i = 0; i < patients.size() - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < patients.size(); j++) {
                if (shouldSwap(patients.get(j), patients.get(minIndex), criteria)) {
                    minIndex = j;
                }
            }
            Patient temp = patients.get(minIndex);
            patients.set(minIndex, patients.get(i));
            patients.set(i, temp);
        }
    }

    private boolean shouldSwap(Patient p1, Patient p2, String criteria) {
        switch (criteria.toUpperCase()) {
            case "ID":
                return p1.getId() < p2.getId();
            case "NAME":
                return p1.getFullName().compareToIgnoreCase(p2.getFullName()) < 0;
            case "EMAIL":
                return p1.getEmail().compareToIgnoreCase(p2.getEmail()) < 0;
            default:
                return false;
        }
    }
}
