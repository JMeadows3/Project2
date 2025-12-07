public class Patient extends User {
    private String treatment_notes;

    public Patient (int id, String username, String password, String fullName, String email, String treatment_notes) {

        super(id, username, password, fullName, email);
        this.treatment_notes = treatment_notes;
    }

//================================= Getter METHODS =====================================================================

    public String getNotes() {
        return treatment_notes;
    }

    public void setNotes(String notes) {
        this.treatment_notes = notes;
    }

//============================ Obj to String METHOD ====================================================================

    @Override
    public String toString() {
        return super.toString() + "Treatment Notes: " + treatment_notes;
    }

//============================ String to save to CSV METHOD ============================================================

    @Override
    public String toCSV() {
        return id + "," + username + "," + password + "," + fullName + "," +
                email + "," + treatment_notes;
    }
}
