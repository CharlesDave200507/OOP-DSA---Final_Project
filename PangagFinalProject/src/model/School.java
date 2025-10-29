package model;

import java.io.Serializable;

public class School implements Serializable {

    private String id;
    private String name;
    private String in; 
    private String out; 
    private String role; 
    private static final long serialVersionUID = 1L;
    
    public School() {
        this.role = "Student";
        this.out = ""; 
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getIn() {
        return in;
    }

    public void setIn(String in) {
        this.in = in;
    }

    public String getOut() {
        return out;
    }

    public void setOut(String out) {
        this.out = out;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    @Override
    public String toString() {
        return "School{" + "id=" + id + ", name=" + name + ", in=" + in + ", out=" + out + ", role=" + role + '}';
    }
}
