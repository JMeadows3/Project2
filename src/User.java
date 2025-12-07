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

//=========================== Getter Methods ==================================================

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
//
//============================= Setter Methods ==============================================

    public void setPassword(String password) {
        this.password = password;
    }
    public void setFullName(String name) {
        this.fullName = name;
    }
    public void setEmail(String email) {
        this.email = email;
    }

//============================ Obj to String Method ==========================================

    @Override
    public String toString() {
        return String.format("\nID: %d\nName: %s\nEmail: %s\n\n", id, username, fullName, email);
    }

    public String toCSV() {
        return null;
    }
}
