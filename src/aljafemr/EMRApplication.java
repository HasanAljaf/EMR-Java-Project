package aljafemr;

// Class Imports
import aljafemr.application.EMRSystem;
import aljafemr.exception.InvalidDataException;
import aljafemr.exception.RecordNotFoundException;
import aljafemr.model.Person;
import aljafemr.model.Patient;
import aljafemr.model.Doctor;
import aljafemr.storage.FileManager;
import aljafemr.ui.MenuManager;

// Utility Imports
import java.io.IOException;
import java.time.LocalDate;

public class EMRApplication {
    public static void main(String[] args) {
        // Startup Message
        System.out.println("EMR: Starting session...");
        FileManager fileManager = new FileManager();
        EMRSystem emrSystem;
        try {
            emrSystem = fileManager.loadData();
        } catch (IOException | InvalidDataException | RecordNotFoundException e){
            System.out.println("Could not load data: " + e.getMessage());
            System.out.println("Exiting without saving to protect existing files.");
            return;
        }
        MenuManager menu = new MenuManager(emrSystem);
        menu.start();
        try {
            fileManager.saveData(emrSystem);
            System.out.println("Data saved.");
        } catch (IOException e) {
            System.out.println("Could not save data: " + e.getMessage());
        }
        // Exit Message
        System.out.println("EMR: ...shut down.");
    }
}
