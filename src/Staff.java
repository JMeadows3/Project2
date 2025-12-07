public class Staff extends User {
    private String department;

    public Staff (int id, String username, String password, String fullName, String email, String department) {

        super(id, username, password, fullName, email);
        this.department = department;
    }

//================================= Getter METHODS =====================================================================

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

//============================ Obj to String METHODS ===================================================================

    @Override
    public String toString() {
        return super.toString() + "Department: " + department;
    }

//============================ String to save to CSV METHOD ============================================================

    @Override
    public String toCSV() {
        return id + "," + username + "," + password + "," + fullName + "," +
                email + "," + department;
    }
}
