package aljafemr.ui;

// Class Imports
import aljafemr.exception.AppointmentConflictException;
import aljafemr.exception.InvalidDataException;
import aljafemr.exception.RecordNotFoundException;
import java.time.format.DateTimeParseException;

import aljafemr.application.EMRSystem;
import aljafemr.model.*;

// Utility Imports
import java.time.LocalDateTime;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Scanner;

/**
 * Displays main menu, reads input, calls EMRSystem, and presents results.
 */
public class MenuManager {
    // Fields
    private final Scanner scanner = new Scanner(System.in);
    private final EMRSystem emrSystem;

    // Parameterized constructor
    /**
     * Contains the EMR System and runs the main menu loop.
     * @param emrSystem Required, not null.
     */
    public MenuManager(EMRSystem emrSystem){
        this.emrSystem = emrSystem;
    }

    // Private Helpers
    /**
     * Prints the menu options.
     */
    private void printMenu(){
        System.out.println("=================================================================");
        System.out.println("                      EMR MANAGEMENT SYSTEM                      ");
        System.out.println("=================================================================");
        System.out.printf("%-30s %s%n", "1.  Add patient",          "8.  View patient's appointments");
        System.out.printf("%-30s %s%n", "2.  View all patients",    "9.  View doctor's schedule");
        System.out.printf("%-30s %s%n", "3.  Find patient by ID",   "10. Cancel appointment");
        System.out.printf("%-30s %s%n", "4.  Add doctor",           "11. Complete appointment");
        System.out.printf("%-30s %s%n", "5.  View all doctors",     "12. Add medical record");
        System.out.printf("%-30s %s%n", "6.  Find doctor by ID",    "13. View patient's medical history");
        System.out.printf("%-30s %s%n", "7.  Schedule appointment", "0.  Save and exit");
        System.out.println("=================================================================");
    }

    // Private Helpers
    private int readMenuChoice() {
        while (true){
            System.out.print("Enter Choice: ");
            String line = scanner.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e){
                System.out.println("Please enter a number.");
            }
        }
    }
    private String readText(String prompt) {
        while (true){
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            if (line.isEmpty()){
                System.out.println("This field is required.");
            } else if (line.contains("|")){
                System.out.println("The | character is not allowed.");
            } else {
                return line;
            }
        }
    }
    private LocalDate readDate(String prompt) {
        while (true){
            System.out.print(prompt + " (yyyy-MM-dd): ");
            String line = scanner.nextLine().trim();
            try {
                return LocalDate.parse(line);
            } catch (DateTimeParseException e) {
                System.out.println("Invalid date. Example: 2026-12-20");
            }
        }
    }
    private LocalTime readTime() {
        while (true){
            System.out.print("Time (HH:mm): ");
            String line = scanner.nextLine().trim();
            try {
                return LocalTime.parse(line);
            } catch (DateTimeParseException e) {
                System.out.println("Invalid time. Example: 14:30");
            }
        }
    }
    private String formatAppointment(Appointment appointment) {
        return "Appointment ID: " + appointment.getAppointmentId() + " | " +
                "Date/Time: " + appointment.getDateTime() + " | " +
                "Patient: " + appointment.getPatient().getFullName() + " | " +
                "Doctor: " + appointment.getDoctor().getFullName() + " | " +
                "Status: " + appointment.getStatus() + " | " +
                "Reason: " + appointment.getReason();
    }

    // Private Handler Methods
    // 1.
    private void handleAddPatient() throws InvalidDataException {
        String id = emrSystem.formatId("patients");
        System.out.println("New patient ID: " + id);
        String first = readText("First name: ");
        String last = readText("Last name: ");
        LocalDate dob = readDate("Date of birth");
        String phone = readText("Phone (10 digits): ");
        String contact = readText("Emergency contact: ");
        Patient patient = new Patient(id, first, last, dob, phone, contact);
        emrSystem.addPatient(patient);
        System.out.println("Patient " + id + " added.");
    }
    // 2.
    private void handleViewPatients() {
        if (emrSystem.listPatients().isEmpty()){
            System.out.println("Patient list is empty.");
        } else {
            System.out.println("◽️".repeat(20));
            for (Person person: emrSystem.listPatients()) {
                System.out.println(person.displayDetails());
                System.out.println("◽️".repeat(20));
            }
        }
    }
    // 3.
    private void handleFindPatient() throws InvalidDataException, RecordNotFoundException {
        String id = readText("Patient ID: ");
        Patient patient = emrSystem.findPatientById(id);
        System.out.println("◽️".repeat(20));
        System.out.println(patient.displayDetails());
        System.out.println("◽️".repeat(20));
    }
    // 4.
    private void handleAddDoctor() throws InvalidDataException {
        String id = emrSystem.formatId("doctors");
        System.out.println("New doctor ID: " + id);
        String first = readText("First name: ");
        String last = readText("Last name: ");
        LocalDate dob = readDate("Date of birth");
        String specialty = readText("Specialty: ");
        String license = readText("License #: ");
        Doctor doctor = new Doctor(id, first, last, dob, specialty, license);
        emrSystem.addDoctor(doctor);
        System.out.println("Doctor " + id + " added.");
    }
    //5.
    private void handleViewDoctors() {
        if (emrSystem.listDoctors().isEmpty()){
            System.out.println("Doctors list is empty.");
        } else {
            System.out.println("◽️".repeat(20));
            for (Person person : emrSystem.listDoctors()){
                System.out.println(person.displayDetails());
                System.out.println("◽️".repeat(20));
            }
        }
    }
    // 6.
    private void handleFindDoctor() throws InvalidDataException, RecordNotFoundException {
        String id = readText("Doctor ID: ");
        Doctor doctor = emrSystem.findDoctorById(id);
        System.out.println("◽️".repeat(20));
        System.out.println(doctor.displayDetails());
        System.out.println("◽️".repeat(20));
    }
    // 7.
    private void handleScheduleAppointment() throws InvalidDataException, AppointmentConflictException, RecordNotFoundException {
        String patientId = readText("Patient ID: ");
        String doctorId = readText("Doctor ID: ");
        LocalDate date = readDate("Date");
        LocalTime time = readTime();
        LocalDateTime dateTime = LocalDateTime.of(date, time);
        String reason = readText("Reason: ");
        Appointment returnedAppointment = emrSystem.scheduleAppointment(patientId, doctorId, dateTime, reason);
        System.out.println("Scheduled " + returnedAppointment.getAppointmentId() + " at " + returnedAppointment.getDateTime());
    }
    // 8.
    private void handleViewPatientAppointments() throws InvalidDataException, RecordNotFoundException {
        String id = readText("Patient ID: ");
        List<Appointment> appointments = emrSystem.findPatientAppointments(id);
        if (appointments.isEmpty()){
            System.out.println("Patient " + id + " has no appointments.");
        } else {
            System.out.println("◽️".repeat(20));
            for (Appointment appointment : appointments){
                System.out.println(formatAppointment(appointment));
                System.out.println("◽️".repeat(20));
            }
        }
    }
    // 9.
    private void handleViewDoctorSchedule() throws InvalidDataException, RecordNotFoundException {
        String id = readText("Doctor ID: ");
        List<Appointment> appointments = emrSystem.findDoctorAppointments(id);
        if (appointments.isEmpty()){
            System.out.println("Doctor " + id + " has no appointments.");
        } else {
            System.out.println("◽️".repeat(20));
            for (Appointment appointment : appointments){
                System.out.println(formatAppointment(appointment));
                System.out.println("◽️".repeat(20));
            }
        }
    }
    // 10.
    private void handleCancelAppointment() throws InvalidDataException, RecordNotFoundException {
        String id = readText("Appointment ID: ");
        emrSystem.cancelAppointment(id);
        System.out.println("Appointment " + id + " cancelled.");
    }
    // 11.
    private void handleCompleteAppointment() throws InvalidDataException, RecordNotFoundException {
        String id = readText("Appointment ID: ");
        emrSystem.completeAppointment(id);
        System.out.println("Appointment " + id + " completed.");
    }
    // 12.
    private void handleAddMedicalRecord() throws InvalidDataException, RecordNotFoundException {
        String patientId = readText("Patient ID: ");
        String doctorId = readText("Doctor ID: ");
        String diagnosis = readText("Diagnosis: ");
        String notes = readText("Notes: ");
        LocalDate entryDate = LocalDate.now();
        MedicalRecord returnedRecord = emrSystem.addMedicalRecord(patientId, doctorId, diagnosis, notes, entryDate);
        System.out.println("Record " + returnedRecord.getRecordId() + " added to " + patientId);
    }
    // 13.
    private void handleViewPatientMedicalHistory() throws InvalidDataException, RecordNotFoundException {
        String patientId = readText("Patient ID: ");
        List<MedicalRecord> medicalHistory = emrSystem.findPatientById(patientId).getMedicalHistory();
        if (medicalHistory.isEmpty()){
            System.out.println("Patient " + patientId + " has no records.");
        } else {
            System.out.println("◽️".repeat(20));
            for (MedicalRecord record : medicalHistory){
                System.out.println(record.getSummary());
                System.out.println("◽️".repeat(20));
            }
        }
    }

    // Public methods
    /**
     * Runs the menu loop until the user chooses 0.
     */
    public void start(){
        boolean running = true;
        while (running){
            printMenu();
            int choice = readMenuChoice();
            try {
                switch (choice){
                    case 1 -> handleAddPatient();
                    case 2 -> handleViewPatients();
                    case 3 -> handleFindPatient();
                    case 4 -> handleAddDoctor();
                    case 5 -> handleViewDoctors();
                    case 6 -> handleFindDoctor();
                    case 7 -> handleScheduleAppointment();
                    case 8 -> handleViewPatientAppointments();
                    case 9 -> handleViewDoctorSchedule();
                    case 10 -> handleCancelAppointment();
                    case 11 -> handleCompleteAppointment();
                    case 12 -> handleAddMedicalRecord();
                    case 13 -> handleViewPatientMedicalHistory();
                    case 0 -> {
                        running = false;
                        System.out.println("Saving and exiting...");
                    }
                    default -> System.out.println("Invalid option");
                }
            } catch (InvalidDataException | RecordNotFoundException | AppointmentConflictException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}
