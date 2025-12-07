public class Staff extends User {
    private String department;

    public Staff (int id, String username, String password, String fullName, String email, String department) {

        super(id, username, password, fullName, email);
        this.department = department;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment() {
        this.department = department;
    }

    @Override
    public String toString() {
        return super.toString() + "Department: " + department;
    }

    @Override
    public String toCSV() {
        return id + "," + username + "," + password + "," + fullName + "," +
                email + "," + department;
    }
}
//