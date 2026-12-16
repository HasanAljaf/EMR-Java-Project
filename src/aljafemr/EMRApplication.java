package aljafemr;

// Class Imports
import aljafemr.application.EMRSystem;
import aljafemr.exception.InvalidDataException;
import aljafemr.model.Person;
import aljafemr.model.Patient;
import aljafemr.model.Doctor;
import aljafemr.ui.MenuManager;

// Utility Imports
import java.time.LocalDate;

public class EMRApplication {
    public static void main(String[] args) {
        // Startup Message
        System.out.println("EMR: Starting session...");
        EMRSystem emrSystem = new EMRSystem();
        MenuManager menuManager = new MenuManager(emrSystem);
        menuManager.start();
        // Exit Message
        System.out.println("EMR: ...shut down.");
    }
}
