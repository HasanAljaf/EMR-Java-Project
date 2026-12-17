package aljafemr.application;

// Class Imports
import aljafemr.model.*;
import aljafemr.exception.InvalidDataException;
import aljafemr.exception.RecordNotFoundException;
import aljafemr.exception.AppointmentConflictException;

// Util Imports
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * EMR System owns lists of patients, doctors, and appointments. While coordinating all system operations and business rules.
 */
public class EMRSystem {
    // Fields
    private final ArrayList<Patient> patients = new ArrayList<>();
    private final ArrayList<Doctor> doctors = new ArrayList<>();
    private final ArrayList<Appointment> appointments = new ArrayList<>();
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
    private static void validateIdInput(String value, String fieldName) throws InvalidDataException {
        if (value == null || value.isBlank()){
            throw new InvalidDataException("Error: " + fieldName + " is required.");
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
            throw new InvalidDataException("Error: input is required.");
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
        validateIdInput(id, "patient ID");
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
        return new ArrayList<>(patients);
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
        validateIdInput(id, "doctor ID");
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
        return new ArrayList<>(doctors);
    }

    // APPOINTMENT OPERATIONS
    /**
     * Resolves patient and doctor, validates the date/time, checks for conflict, then adds a new appointment.
     * @param patientId Required, not null.
     * @param doctorId Required, not null.
     * @param dateTime Required, not null, must be in the future.
     * @param reason Required, not null.
     * @return The appointment that was added.
     * @throws InvalidDataException When any arguments above fail their rules.
     * @throws RecordNotFoundException When either patient or doctor does not exist.
     * @throws AppointmentConflictException When there is an existing appointment with the same doctor, date/time, and isOccupyingSlot().
     */
    public Appointment scheduleAppointment(String patientId, String doctorId, LocalDateTime dateTime, String reason) throws InvalidDataException, RecordNotFoundException, AppointmentConflictException{
        objectNullCheck(dateTime, "date/time");
        Patient patient = findPatientById(patientId);
        Doctor doctor = findDoctorById(doctorId);
        String appointmentId = formatId("Appointments");
        Appointment newAppointment = new Appointment(appointmentId, patient, doctor, dateTime, reason);
        if (newAppointment.getDateTime().isBefore(LocalDateTime.now())){
            throw new InvalidDataException("Error: date/time must be in the future.");
        }
        if (hasSchedulingConflict(doctor, newAppointment.getDateTime())){
            throw new AppointmentConflictException("Error: doctor " + doctorId + " already has an appointment at " + dateTime);
        }
        appointments.add(newAppointment);
        String digitsOfId = newAppointment.getAppointmentId().substring(1);
        nextAppointmentId = Integer.parseInt(digitsOfId) + 1;
        return newAppointment;
    }
    /**
     * Finds and returns appointment of given ID
     * @param id Required, not null.
     * @throws InvalidDataException When ID is null or blank.
     * @throws RecordNotFoundException When no appointment with the given ID exists.
     * @return Appointment object of the given ID.
     */
    public Appointment findAppointmentById(String id) throws InvalidDataException, RecordNotFoundException {
        validateIdInput(id, "appointment ID");
        for (Appointment appointment : appointments){
            if (appointment.getAppointmentId().equals(id)){
                return appointment;
            }
        }
        throw new RecordNotFoundException("No appointment found with ID: " + id);
    }
    /**
     * Returns appointments associated with given patient.
     * @param patientId Required, not null.
     * @throws InvalidDataException When patient is null.
     * @throws RecordNotFoundException When no patient with the given ID is found.
     * @return List of Appointments associated with the given patient.
     */
    public List<Appointment> findPatientAppointments(String patientId) throws InvalidDataException, RecordNotFoundException {
        Patient patient = findPatientById(patientId);
        ArrayList<Appointment> patientAppointments = new ArrayList<>();
        for (Appointment appointment : appointments){
            if (appointment.getPatient().equals(patient)){
                patientAppointments.add(appointment);
            }
        }
        return patientAppointments;
    }
    /**
     * Returns appointments associated with given doctor.
     * @param doctorId Required, not null.
     * @throws InvalidDataException When doctor is null.
     * @throws RecordNotFoundException When no doctor with the given ID is found.
     * @return List of appointments associated with the given doctor, sorted by date/time.
     */
    public List<Appointment> findDoctorAppointments(String doctorId) throws InvalidDataException, RecordNotFoundException {
        Doctor doctor = findDoctorById(doctorId);
        ArrayList<Appointment> doctorAppointments = new ArrayList<>();
        for (Appointment appointment : appointments){
            if (appointment.getDoctor().equals(doctor)){
                doctorAppointments.add(appointment);
            }
        }
        doctorAppointments.sort(Comparator.comparing(Appointment::getDateTime));
        return doctorAppointments;
    }
    /**
     * @return A copy of appointments list.
     */
    public List<Appointment> listAppointments() {
        return new ArrayList<>(appointments);
    }
    /**
     * Detects another scheduled appointment for the doctor at the exact same dateTime - will be truncated to minutes.
     * @param doctor Required, not null.
     * @param dateTime Required, not null; truncated to minutes by this method.
     * @return True if there's an appointment with the same doctor, at the same date/time, that isOccupyingSlot(). False otherwise.
     * @throws InvalidDataException If doctor or dateTime is null.
     */
    public boolean hasSchedulingConflict(Doctor doctor, LocalDateTime dateTime) throws InvalidDataException {
        objectNullCheck(doctor, "Doctor");
        objectNullCheck(dateTime, "Date/Time");
        LocalDateTime truncatedDateTime = dateTime.truncatedTo(ChronoUnit.MINUTES);
        for (Appointment appointment : appointments){
            if (appointment.getDoctor().equals(doctor) && appointment.getDateTime().equals(truncatedDateTime) && appointment.isOccupyingSlot()){
                return true;
            }
        }
        return false;
    }
    /**
     * Delegates the valid state change to Appointment.
     * @param appointmentId Required, not null.
     * @throws InvalidDataException When appointmentId is null, and invalid status transitions (already canceled or completed appointment).
     * @throws RecordNotFoundException When no appointment with the given ID is found.
     */
    public void cancelAppointment(String appointmentId) throws InvalidDataException, RecordNotFoundException {
        Appointment appointmentToCancel = findAppointmentById(appointmentId);
        appointmentToCancel.cancel();
    }
    /**
     * Delegates the valid state change to Appointment.
     * @param appointmentId Required, not null.
     * @throws InvalidDataException When appointmentId is null, and invalid status transitions (already completed or canceled appointment).
     * @throws RecordNotFoundException When no appointment with the given ID is found.
     */
    public void completeAppointment(String appointmentId) throws InvalidDataException, RecordNotFoundException {
        Appointment appointmentToComplete = findAppointmentById(appointmentId);
        appointmentToComplete.complete();
    }
    /**
     * Finds the patient and doctor, creates the record, and adds it to patient's history.
     * @param patientId Required, not null.
     * @param doctorId Required, not null.
     * @param diagnosis Required, not null, validated inside MedicalRecord.
     * @param notes Required, not null, validated inside MedicalRecord.
     * @param entryDate Required, not null.
     * @return The medical record that was added.
     * @throws InvalidDataException When any param above fails its rules.
     * @throws RecordNotFoundException When no patient or doctor found with the given IDs.
     */
    public MedicalRecord addMedicalRecord(String patientId, String doctorId, String diagnosis, String notes, LocalDate entryDate) throws InvalidDataException, RecordNotFoundException {
        Patient recordPatient = findPatientById(patientId);
        Doctor recordAuthor = findDoctorById(doctorId);
        String recordId = formatId("records");
        MedicalRecord newMedicalRecord = new MedicalRecord(recordId, entryDate, recordAuthor, diagnosis, notes);
        recordPatient.addMedicalRecord(newMedicalRecord);
        String digitsOfId = newMedicalRecord.getRecordId().substring(1);
        nextRecordId = Integer.parseInt(digitsOfId) + 1;
        return newMedicalRecord;
    }

    /**
     * For loading saved data only. Does not check future time or conflicts.
     * @param id
     * @param patientId
     * @param doctorId
     * @param dateTime
     * @param reason
     * @param status
     * @throws InvalidDataException When arguments provided are invalid.
     * @throws RecordNotFoundException When a specified patient or doctor does not exist.
     */
    public void loadAppointment(String id, String patientId, String doctorId, LocalDateTime dateTime, String reason, AppointmentStatus status) throws InvalidDataException, RecordNotFoundException {
        Patient patient = findPatientById(patientId);
        Doctor doctor = findDoctorById(doctorId);
        objectNullCheck(status, "appointment status");
        for (Appointment appointment : appointments){
            if (appointment.getAppointmentId().equals(id)){
                throw new InvalidDataException("Duplicate appointment ID: " + id);
            }
        }
        Appointment loadedAppointment = new Appointment(id, patient, doctor, dateTime, reason);
        if (status.equals(AppointmentStatus.CANCELLED)){
            loadedAppointment.cancel();
        }
        if (status.equals(AppointmentStatus.COMPLETED)){
            loadedAppointment.complete();
        }
        appointments.add(loadedAppointment);
        int digitsOfId = Integer.parseInt(loadedAppointment.getAppointmentId().substring(1));
        nextAppointmentId = Math.max(nextAppointmentId, digitsOfId + 1);
    }

    /**
     * For loading saved data only. Does not check future time or conflicts.
     * @param recordId
     * @param patientId
     * @param doctorId
     * @param entryDate
     * @param diagnosis
     * @param notes
     * @throws InvalidDataException When arguments provided are invalid.
     * @throws RecordNotFoundException When a specified patient or doctor does not exist.
     */
    public void loadMedicalRecord(String recordId, String patientId, String doctorId, LocalDate entryDate, String diagnosis, String notes) throws InvalidDataException, RecordNotFoundException {
        Patient patient = findPatientById(patientId);
        Doctor author = findDoctorById(doctorId);
        MedicalRecord loadedRecord = new MedicalRecord(recordId, entryDate, author, diagnosis, notes);
        patient.addMedicalRecord(loadedRecord);
        int digitsOfId = Integer.parseInt(loadedRecord.getRecordId().substring(1));
        nextRecordId = Math.max(nextRecordId, digitsOfId + 1);
    }
}