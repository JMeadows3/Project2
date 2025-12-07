import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class Login {

    Scanner scnr = new Scanner(System.in);
    private ArrayList<Patient> patientList = new ArrayList<>();
    private ArrayList<Staff> staffList = new ArrayList<>();

//================================== getData Method ============================================================

    public void getData(String file) {
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;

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

//================================ parsePatient METHOD ======================================================

    private Patient parsePatient(String[] data) {
        try {
            return new Patient(
                    Integer.parseInt(data[0].trim()),
                    data[1].trim(), data[2].trim(), data[3].trim(), data[4].trim(), data[5].trim());
        } catch (Exception e) { return null;}
    }

//================================ parseStaff METHOD ============================================================

    private Staff parseStaff(String[] data) {
        try {
            return new Staff(
                    Integer.parseInt(data[0]),
                    data[1], data[2], data[3], data[4], data[5] );
        } catch (Exception e) { return null; }
    }

//=============================== validUser METHOD ==============================================================

    public PatientManager validUser() {

        while (true) {// make a while loop in driver

            System.out.println(" WELCOME TO DR.PROJECTS CLINIC ");
            System.out.print(" Enter Username - OR - \"Exit\" to Quite: \n");
            String user = scnr.next();

            if(user.equalsIgnoreCase("exit")) {
                return null;
            }

            System.out.print(" Enter Password - OR - \"Exit\" to Quite: \n");
            String pass = scnr.next();

            //checkUser(user, pass);
            if (checkUser(user, pass) != null) {
                return new PatientManager(checkUser(user, pass), patientList);
            }
            System.out.println("Invalid Username or Password");
        }
    }
//
//==================================== checkUser METHOD ==========================================================

    private User checkUser(String user, String pass) {
        for ( Patient patient : patientList) {
            if (patient.getUsername().equals(user) && patient.getPassword().equals(pass)) {
                System.out.println("Welcome " + patient.getFullName());
                return patient;
            }
        }
        for ( Staff staff : staffList) {
            if (staff.getUsername().equals(user) && staff.getPassword().equals(pass)) {
                System.out.println("Welcome " + staff.getFullName());
                return staff;
            }
        }
        return null;
    }


}
