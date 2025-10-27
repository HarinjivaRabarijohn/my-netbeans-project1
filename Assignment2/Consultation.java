/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Assignment2;

/**
 *
 * @author MSI
 */
public class Consultation {
    private static int idCounter = 1; 
    private String consultationId;  
    private String patientId;       
    private String doctorId;       
    private String date;            
    private String notes;           

    //for new consultation
    public Consultation(String patientId, String doctorId, String date, String notes) {
        this.consultationId = generateNextId();
        this.patientId = patientId;
        this.doctorId = doctorId;
        this.date = date;
        this.notes = notes;
    }
    
    //for old consultation
    public Consultation(String consultationId, String patientId, String doctorId, String date, String notes) {
        this.consultationId = consultationId;
        this.patientId = patientId;
        this.doctorId = doctorId;
        this.date = date;
        this.notes = notes;
    }
    
    private static String generateNextId() {
        return "C" + (idCounter++);
    }

    
   public String getConsultationId() { return consultationId; }
    public String getPatientId() { return patientId; }
    public String getDoctorId() { return doctorId; }
    public String getDate() { return date; }
    public String getNotes() { return notes; }

    
    public void setPatientId(String patientId) { this.patientId = patientId; }
    public void setDoctorId(String doctorId) { this.doctorId = doctorId; }
    public void setDate(String date) { this.date = date; }
    public void setNotes(String notes) { this.notes = notes; }


    // Convert object to a line in text file
    public String toFileString() {
        return consultationId + "," + patientId + "," + doctorId + "," + date + "," + notes.replace(",", ";");
    }

    // to Load object from line in text file
    public static Consultation fromFileString(String line) {
        String[] parts = line.split(",", 5); 
        if (parts.length == 5) {
            return new Consultation(
                parts[0], 
                parts[1],
                parts[2], 
                parts[3], 
                parts[4].replace(";", ",") 
            );
        }
        return null;
    }
}
