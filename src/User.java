import java.io.*;
import java.util.*;

public abstract class User {
    protected final int id;
    protected final String username;
    protected String password, fullName, email;

    public User(int id, String username, String password, String fullName, String email) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.fullName = fullName;
        this.email = email;
    }

//=========================== Getter METHODS ===========================================================================

    public int getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public String getFullName() {
        return fullName;
    }

    public String getEmail() {
        return email;
    }

//============================= Setter METHODS =========================================================================

    public void setPassword(String password) {
        this.password = password;
    }

    public void setFullName(String name) {
        this.fullName = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

//============================ Obj to String METHOD=====================================================================

    @Override
    public String toString() { // return memory locations with their names EX: ( jimmy ) and not the memory location name EX: ( @uu4hsghoiwg )
        return String.format("\nID: %d\n\nName: %s\nEmail: %s\n\nUsername: %s\nPassword: %s\n\n", id, fullName, email, username, password);
    }

//============================= toCSV METHOD ===========================================================================

    public abstract String toCSV(); // makes sure it correctly saves any new/current files
}
