package aljafemr.application;

// Class Imports
import aljafemr.model.Patient;
import aljafemr.model.Doctor;
import aljafemr.model.Appointment;
import aljafemr.exception.InvalidDataException;
import aljafemr.exception.RecordNotFoundException;

// Util Imports
import java.util.ArrayList;
import java.util.List;

/**
 * EMR System owns lists of patients, doctors, and appointments. While coordinating all system operations and business rules.
 */
public class EMRSystem {
    // Fields
    private final ArrayList<Patient> patients = new ArrayList<Patient>();
    private final ArrayList<Doctor> doctors = new ArrayList<Doctor>();
    private final ArrayList<Appointment> appointments = new ArrayList<Appointment>();
    private int nextPatientId;
    private int nextDoctorId;
    private int nextAppointmentId;
    private int nextRecordId;

    // Constructor (No-Arguments)
    /**
     * Constructor creates an EMR System containing Patient, Doctor, and Appointment Lists.
     */
    public EMRSystem() {
        this.nextPatientId = 1;
        this.nextDoctorId = 1;
        this.nextAppointmentId = 1;
        this.nextRecordId = 1;
    }

    // Helper methods
    private static void objectNullCheck(Object value, String fieldName) throws InvalidDataException {
        if (value == null){
            throw new InvalidDataException(fieldName + " is required; cannot be null");
        }
    }

    /**
     * Formats ID of given fieldName into a string.
     * @param fieldName Required, must be 'patients', 'doctors', 'appointments', or 'records'.
     * @return A formatted string of the matching ID.
     * @throws InvalidDataException If fieldName is null, blank, or does not match provided options above.
     */
    public String formatId(String fieldName) throws InvalidDataException {
        if (fieldName == null || fieldName.isBlank()) {
            throw new InvalidDataException("Error: fieldName is required.");
        }
        char prefix;
        int nextId = switch (fieldName.toLowerCase()) {
            case "patients" -> {
                prefix = 'P';
                yield this.nextPatientId;
            }
            case "doctors" -> {
                prefix = 'D';
                yield this.nextDoctorId;
            }
            case "appointments" -> {
                prefix = 'A';
                yield this.nextAppointmentId;
            }
            case "records" -> {
                prefix = 'R';
                yield this.nextRecordId;
            }
            default -> throw new InvalidDataException("Unknown fieldName: " + fieldName);
        };
        return String.format("%c%03d", prefix, nextId);
    }

    // Public methods
    // PATIENT OPERATIONS //
    /**
     * Adds a patient to patients array list, then moves nextPatientId counter.
     * @param value Required, must not already exist in the list.
     * @throws InvalidDataException If value is null, or a duplicate patient.
     */
    public void addPatient(Patient value) throws InvalidDataException {
        objectNullCheck(value, "Patient");
        for (Patient patient : patients){
            if (patient.getId().equals(value.getId())){
                throw new InvalidDataException("Failed to add patient; patient already exists.");
            }
        }
        patients.add(value);
        String digitsOfId = value.getId().substring(1);
        nextPatientId = Integer.parseInt(digitsOfId) + 1;
    }
    /**
     * Finds and returns a patient from patients array list.
     * @param id Required.
     * @throws InvalidDataException If value is null or blank.
     * @throws RecordNotFoundException If value does not match a patient.
     * @return Patient object.
     */
    public Patient findPatientById(String id) throws InvalidDataException, RecordNotFoundException {
        if (id == null || id.isBlank()) {
            throw new InvalidDataException("ID input is required.");
        }
        for (Patient patient : patients) {
            if (patient.getId().equals(id)){
                return patient;
            }
        }
        throw new RecordNotFoundException("No patient found with ID: " + id);
    }
    /**
     * @return A copy of patients list.
     */
    public List<Patient> listPatients() {
        return new ArrayList<Patient>(patients);
    }

    // DOCTOR OPERATIONS
    /**
     * Adds a doctor to doctors array list, then moves nextDoctorId counter.
     * @param value Required, must not already exist in the list.
     * @throws InvalidDataException If value is null, or a duplicate doctor.
     */
    public void addDoctor(Doctor value) throws InvalidDataException {
        objectNullCheck(value, "Doctor");
        for (Doctor doctor : doctors) {
            if (doctor.getId().equals(value.getId())) {
                throw new InvalidDataException("Failed to add doctor. Doctor already exists; duplicate ID.");
            }
            if (doctor.getLicenseNumber().equals(value.getLicenseNumber())) {
                throw new InvalidDataException("Failed to add doctor. Doctor already exists; duplicate Licence Number.");
            }
        }
        doctors.add(value);
        String digitsOfId = value.getId().substring(1);
        nextDoctorId = Integer.parseInt(digitsOfId) + 1;
    }
    /**
     * Finds and returns a doctor from doctors array list.
     * @param id Required.
     * @throws InvalidDataException If value is null or blank.
     * @throws RecordNotFoundException If value does not match a doctor.
     * @return Doctor object.
     */
    public Doctor findDoctorById(String id) throws InvalidDataException, RecordNotFoundException {
        if (id == null || id.isBlank()) {
            throw new InvalidDataException("ID input is required");
        }
        for (Doctor doctor : doctors) {
            if (doctor.getId().equals(id)) {
                return doctor;
            }
        }
        throw new RecordNotFoundException("No doctor found with ID: " + id);
    }
    /**
     * @return A copy of doctors list.
     */
    public List<Doctor> listDoctors() {
        return new ArrayList<Doctor>(doctors);
    }
}

