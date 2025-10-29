package controller;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import model.School;
import model.SchoolManager;
import ui.MainForm;  

 
public class SchoolController {
    private final SchoolManager model;
    private MainForm view;  

    public SchoolController(SchoolManager model) {
        this.model = model;
    }

    public void setView(MainForm view) {
        this.view = view;
    }      
    
    public void handleSchool(String name, String in, String out){ 
    if (name == null || name.trim().isEmpty() || in == null || in.trim().isEmpty()){
        return;
    }

    School school = new School();
    school.setName(name);
    school.setIn(in);
    
    if (out != null && !out.trim().isEmpty()) {
        school.setOut(out);
        school.setRole("Clocked Out");
    } else {
        school.setOut("");
        school.setRole("Student");
    }
    
    this.model.addSchool(school);
    this.model.saveRecords();
    
    if (this.view != null){
        this.view.refreshSchoolList();  
    }
}
    public boolean handleDeleteSchool(String id){
        
        School school = this.model.deleteSchool(id); 
        if (school != null){
            this.model.saveRecords();
            System.out.println("Deleted Record: " + school);
            if (view != null) {
                this.view.refreshSchoolList();
            }
            return true;
        }else{
            System.out.println("Record not found");
            return  false;
        }
    }

    
    public boolean handleUpdateSchool(String id, String name, String in, String out, String role){
        if (id == null || id.trim().isEmpty() || name == null || in == null || out == null || role == null) {
             return false;
        }
        
        School school = this.model.findSchool(id);
        if (school == null) { 
            System.out.println("Update failed: Record ID not found: " + id);
            return false;
        }
        
        school.setName(name);
        school.setIn(in);
        school.setOut(out);
        school.setRole(role);

        boolean updated = this.model.updateSchool(school);
        
        if (updated) {
            this.model.saveRecords();
            
            if (this.view != null) {
                this.view.refreshSchoolList();
            }
            return true;
        }
        return false;
    }

    public List<School> getAllSchool(){
        Collection<School> schoolsFromMap = this.model.findAll().values();
        return new ArrayList<>(schoolsFromMap);
    }
    
    public School getSchoolDetails(String id){
        return this.model.findSchool(id);
    }
}
