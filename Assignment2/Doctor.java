/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Assignment2;

/**
 *
 * @author MSI
 */
public class Doctor {
    private static int idCounter = 100;
    private String DoctorId; 
    private String DoctorName;
    private String DoctorGender;
    private String DoctorContact;
    private String DoctorSpeciality;
    
    //for doctor already registered
    public Doctor(String name, String gender, String contact, String speciality) {
        this.DoctorId = generateNextId();
        this.DoctorName = name; 
        this.DoctorGender = gender; 
        this.DoctorContact = contact;
        this.DoctorSpeciality = speciality;
    }
    
    //for new doctor
    public Doctor(String id, String name, String gender, String contact, String speciality){
         this.DoctorId = id;
         this.DoctorName = name; 
         this.DoctorGender = gender; 
         this.DoctorContact = contact;
         this.DoctorSpeciality = speciality;
    }
    
    //to obtain id like d102
    private static String generateNextId() {
        return "D" + (idCounter++);
    }
    public String getId() { return DoctorId; }
    public String getName() { return DoctorName; }
    public String getGender() { return DoctorGender; }
    public String getContact() { return DoctorContact; }
    public String getSpeciality() { return DoctorSpeciality; }


    public void setName(String name) { this.DoctorName = name; }
    public void setGender(String gender) { this.DoctorGender = gender; }
    public void setContact(String contact) { this.DoctorContact = contact; }
    public void setSpeciality(String speciality) { this.DoctorSpeciality = speciality; }

    
    public String toFileString() {
        return DoctorId + "," + DoctorName + "," + DoctorGender + "," + DoctorContact +"," + DoctorSpeciality;
    }
    
     public static Doctor fromFileString(String line) {
        String[] parts = line.split(",");
        if(parts.length == 5) {
            return new Doctor(parts[0], parts[1], parts[2], parts[3], parts[4]);
        }
        return null;
    }
}
