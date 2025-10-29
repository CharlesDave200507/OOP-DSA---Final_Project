package model;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.logging.Level;
import java.util.logging.Logger;
import util.IdGenerator;


public class SchoolManager {
    
    private static final String FILE_NAME = "school_management.ser";
    private HashMap<String, School> schools;

    public SchoolManager() {
        schools = new HashMap<>();  
        loadSchools();  
    }

   public void addSchool(School school) {
    if (school == null) {
        return;
    }

    int year = LocalDate.now().getYear(); 
    String id = IdGenerator.generateNewId(year);
    while (schools.containsKey(id)) {
        id = IdGenerator.generateNewId(year);
    }
    
    school.setId(id);   
    schools.put(id, school);
}
    
    public School deleteSchool(String id){
        return schools.remove(id);  
    }

    public School findSchool(String id) {
        return schools.get(id);
    }
    
    public HashMap<String, School> findAll(){
        return schools;
    }
    
    public boolean updateSchool(School updatedSchool) {
        if (schools.containsKey(updatedSchool.getId())) {
            schools.put(updatedSchool.getId(), updatedSchool);
            return true;
        }
        return false;
    }
    
   @SuppressWarnings("unchecked")
   public void loadSchools() {
        FileInputStream fis = null;
        try {
            fis = new FileInputStream(FILE_NAME);
            try (ObjectInputStream ois = new ObjectInputStream(fis)) {
                Object readObj = ois.readObject();
                this.schools = (HashMap<String, School>) readObj; 
            }
            fis.close();
        } catch (java.io.FileNotFoundException e) {
             Logger.getLogger(SchoolManager.class.getName()).log(Level.INFO, "No existing data file found. Starting fresh.");
        } catch (IOException | ClassNotFoundException e) {
            Logger.getLogger(SchoolManager.class.getName()).log(Level.SEVERE, "Error loading records.", e);
        }
    }

    
    public int saveRecords(){
        int errorCode = 0;
        try(FileOutputStream fos = new FileOutputStream(this.FILE_NAME);
            ObjectOutputStream oos = new ObjectOutputStream(fos)){
            
            oos.writeObject(schools);   
            
        }catch(IOException e){
            errorCode = 1;
            Logger.getLogger(SchoolManager.class.getName()).log(Level.SEVERE, "Error saving records.", e);
        }
        return errorCode;
    }
}
