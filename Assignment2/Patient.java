/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Assignment2;

/**
 *
 * @author MSI
 */
public class Patient {
    private static int idCounter = 100;
    private String PatientId; 
    private String PatientName;
    private String PatientGender;
    private String PatientContact;
    
    
    //for new patient
    public Patient(String name, String gender, String contact) {
        this.PatientId = generateNextId();
        this.PatientName = name;
        this.PatientGender = gender;
        this.PatientContact = contact;
    }
    
    //for patient already registered
    public Patient(String id, String name, String gender, String contact){
         this.PatientId = id; 
         this.PatientName = name; 
         this.PatientGender = gender; 
         this.PatientContact = contact;
    }

    // to generate the id like p101
    private static String generateNextId() {
        return "P" + (idCounter++);
    }

    public String getId() { return PatientId; }
    public String getName() { return PatientName; }
    public String getGender() { return PatientGender; }
    public String getContact() { return PatientContact; }

    public String toFileString() {
        return PatientId + "," + PatientName + "," + PatientGender + "," + PatientContact;
    }
    
    public static Patient fromFileString(String line) {
        String[] parts = line.split(",");
        if(parts.length == 4) {
            return new Patient(parts[0], parts[1], parts[2], parts[3]);
        }
        return null;
    }
    
public void setName(String name) {this.PatientName = name;}
public void setGender(String gender) {this.PatientGender = gender;}
public void setContact(String contact) {this.PatientContact = contact;}


}
