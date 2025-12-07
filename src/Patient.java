public class Patient extends User {
    private String treatmeant_notes;

    public Patient (int id, String username, String password, String fullName, String email, String treatmeant_notes) {

        super(id, username, password, fullName, email);
        this.treatmeant_notes = treatmeant_notes;
    }

    public String getNotes() {
        return treatmeant_notes;
    }

    public void setNotes(String notes) {
        this.treatmeant_notes = notes;
    }

    @Override
    public String toString() {
        return super.toString() + "Treatmeant Notes: " + treatmeant_notes;
    }

    @Override
    public String toCSV() {
        return id + "," + username + "," + password + "," + fullName + "," +
                email + "," + treatmeant_notes;
    }
}
//