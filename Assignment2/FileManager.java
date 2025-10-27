
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


package Assignment2;

import java.io.*;
import java.util.LinkedList;

public class FileManager {

    public static <T> void saveListToFile(LinkedList<T> list, String filename) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {
            for (T item : list) {
                writer.println(item.toString()); // assumes toFileString() is implemented
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static LinkedList<Patient> loadPatients(String filename) {
        LinkedList<Patient> list = new LinkedList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                Patient p = Patient.fromFileString(line);
                if (p != null) list.add(p);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return list;
    }

    public static LinkedList<Doctor> loadDoctors(String filename) {
        LinkedList<Doctor> list = new LinkedList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                Doctor d = Doctor.fromFileString(line);
                if (d != null) list.add(d);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return list;
    }

    public static LinkedList<Consultation> loadConsultations(String filename) {
        LinkedList<Consultation> list = new LinkedList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                Consultation c = Consultation.fromFileString(line);
                if (c != null) list.add(c);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return list;
    }
}
