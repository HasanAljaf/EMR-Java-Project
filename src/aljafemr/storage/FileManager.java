package aljafemr.storage;

// Class Imports
import aljafemr.model.*;
import aljafemr.exception.InvalidDataException;
import aljafemr.exception.RecordNotFoundException;
import aljafemr.application.EMRSystem;

// Utility Imports
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Saves and reloads the system's data.
 */
public class FileManager {
    // Constants
    private static final String patientsPath = "data/patients.txt";
    private static final String doctorsPath = "data/doctors.txt";
    private static final String appointmentsPath = "data/appointments.txt";
    private static final String recordsPath = "data/records.txt";

    // Private helper methods
    private List<String> readLines(Path path) throws IOException {
        if (!Files.exists(path)){
            return new ArrayList<>();
        }
        return Files.readAllLines(path);
    }

    /**
     * Saves data of current system to files.
     * @param system Required.
     * @throws IOException
     */
    // Public methods
    public void saveData(EMRSystem system) throws IOException {
        Files.createDirectories(Paths.get("data")); // ensuring data folder exists
        // Save patients
        try (PrintWriter writer = new PrintWriter(new FileWriter(patientsPath))) {
            for (Patient patient : system.listPatients()) {
                writer.println(
                        patient.getId() + "|" +
                                patient.getFirstName() + "|" +
                                patient.getLastName() + "|" +
                                patient.getDateOfBirth() + "|" +
                                patient.getPhoneNumber() + "|" +
                                patient.getEmergencyContact()
                );
            }
        }
        // Save doctors
        try (PrintWriter writer = new PrintWriter(new FileWriter(doctorsPath))) {
            for (Doctor doctor : system.listDoctors()) {
                writer.println(
                        doctor.getId() + "|" +
                                doctor.getFirstName() + "|" +
                                doctor.getLastName() + "|" +
                                doctor.getDateOfBirth() + "|" +
                                doctor.getSpecialty() + "|" +
                                doctor.getLicenseNumber()
                );
            }
        }
        // Save appointments
        try (PrintWriter writer = new PrintWriter(new FileWriter(appointmentsPath))) {
            for (Appointment appointment : system.listAppointments()){
                writer.println(
                        appointment.getAppointmentId() + "|" +
                                appointment.getPatient().getId() + "|" +
                                appointment.getDoctor().getId() + "|" +
                                appointment.getDateTime() + "|" +
                                appointment.getReason() + "|" +
                                appointment.getStatus()
                );
            }
        }
        // Save medical records
        try (PrintWriter writer = new PrintWriter(new FileWriter(recordsPath))) {
            for (Patient patient : system.listPatients()){
                for (MedicalRecord record : patient.getMedicalHistory()){
                    writer.println(
                            record.getRecordId() + "|" +
                                    patient.getId() + "|" +
                                    record.getAuthor().getId() + "|" +
                                    record.getEntryDate() + "|" +
                                    record.getDiagnosis() + "|" +
                                    record.getNotes()
                    );
                }
            }
        }
    }

    /**
     * @return A new system with data loaded from files.
     * @throws IOException
     * @throws InvalidDataException
     * @throws RecordNotFoundException
     */
    public EMRSystem loadData() throws IOException, InvalidDataException, RecordNotFoundException {
        EMRSystem system = new EMRSystem();
        // Load patients
        for (String line : readLines(Path.of(patientsPath))) {
            if (line.isBlank()) {
                continue;
            }
            String[] fields = line.split("\\|", -1);
            if (fields.length != 6) {
                throw new InvalidDataException("Bad line in patients file: " + line);
            }
            Patient patient = new Patient(
                    fields[0],
                    fields[1],
                    fields[2],
                    LocalDate.parse(fields[3]),
                    fields[4],
                    fields[5]
            );
            system.addPatient(patient);
        }
        // Load doctors
        for (String line : readLines(Path.of(doctorsPath))) {
            if (line.isBlank()) {
                continue;
            }
            String[] fields = line.split("\\|", -1);
            if (fields.length != 6) {
                throw new InvalidDataException("Bad line in doctors file: " + line);
            }
            Doctor doctor = new Doctor(
                    fields[0],
                    fields[1],
                    fields[2],
                    LocalDate.parse(fields[3]),
                    fields[4],
                    fields[5]
            );
            system.addDoctor(doctor);
        }
        // Load appointments
        for (String line : readLines(Path.of(appointmentsPath))) {
            if (line.isBlank()) {
                continue;
            }
            String[] fields = line.split("\\|", -1);
            if (fields.length != 6) {
                throw new InvalidDataException("Bad line in appointments file: " + line);
            }
            system.loadAppointment(
                    fields[0],
                    fields[1],
                    fields[2],
                    LocalDateTime.parse(fields[3]),
                    fields[4],
                    AppointmentStatus.valueOf(fields[5])
            );
        }
        // Load medical records
        for (String line : readLines(Path.of(recordsPath))) {
            if (line.isBlank()) {
                continue;
            }
            String[] fields = line.split("\\|", -1);
            if (fields.length != 6) {
                throw new InvalidDataException("Bad line in records file: " + line);
            }
            system.loadMedicalRecord(
                    fields[0],
                    fields[1],
                    fields[2],
                    LocalDate.parse(fields[3]),
                    fields[4],
                    fields[5]
            );
        }
        return system;
    }
}
