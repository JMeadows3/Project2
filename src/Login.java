import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class Login {

    private ArrayList<Patient> patientList = new ArrayList<>();
    private ArrayList<Staff> staffList = new ArrayList<>();

//================================== getData METHOD ====================================================================

    public void getData(String file) {

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            // if lines not empty, spit the line by a "," and remove "empty" strings to parse data and update correct arraylists
            while ((line = br.readLine()) != null ) {
                if(!line.trim().isEmpty()) {
                    String[] data = line.split(",");

                    if (file.contains("patient.csv")) {
                        Patient patient = parsePatient(data);
                        if (patient != null) {
                            patientList.add(patient);
                        }
                    } else if (file.contains("medicalstaff.csv")){
                        Staff staff = parseStaff(data);
                        if (staff != null) {
                            staffList.add(staff);
                        }
                    }
                }
            }
        } catch ( IOException e) { System.out.println("Error reading File: " + file); }
    }

//================================ parsePatient METHOD =================================================================

    private Patient parsePatient(String[] data) {
        // parses the patient CSV and creates new index position with the correct information
        try {
            return new Patient(
                    Integer.parseInt(data[0].trim()),
                    data[1].trim(), data[2].trim(), data[3].trim(), data[4].trim(), data[5].trim());
        } catch (Exception e) { return null;}
    }

//================================ parseStaff METHOD ===================================================================

    private Staff parseStaff(String[] data) {
        // parses the staff CSV and creates new index position with the correct information
        try {
            return new Staff(
                    Integer.parseInt(data[0]),
                    data[1], data[2], data[3], data[4], data[5] );
        } catch (Exception e) { return null; }
    }

//=============================== validUser METHOD =====================================================================

    public PatientManager validUser(Scanner scnr) {

        while (true) { // login loop, to check valid account information

            System.out.println("\n\t WELCOME TO DR.PROJECTS CLINIC \n");
            System.out.print(" Enter Username - OR - \"Exit\" to Quit: ");
            String user = scnr.next();

            if(user.equalsIgnoreCase("exit")) { // exits program
                return null;
            }
            System.out.print("\n Enter Password: ");
            String pass = scnr.next();

            User validUser = checkUser(user, pass);

            if (validUser != null) { // validates user login
                return new PatientManager(validUser, patientList);
            }
            System.out.println("Invalid Username or Password");
        }
    }

//==================================== checkUser METHOD ( VALIDATES USER LOGIN )========================================

    private User checkUser(String user, String pass) {

        for ( Patient patient : patientList) { // if patient, updates the current user as a patient

            if (patient.getUsername().equals(user) && patient.getPassword().equals(pass)) {
                System.out.println("\n\t  Welcome " + patient.getFullName());
                return patient;
            }
        }
        for ( Staff staff : staffList) { // if staff member, updates the current user as staff member / privileges

            if (staff.getUsername().equals(user) && staff.getPassword().equals(pass)) {
                System.out.println("Welcome " + staff.getFullName());
                return staff;
            }
        }
        return null;
    }


}
