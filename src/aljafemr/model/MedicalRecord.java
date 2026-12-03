package aljafemr.model;

// Class Imports
import aljafemr.exception.InvalidDataException;

// Util Imports
import java.time.LocalDate;
import static aljafemr.model.Person.isAllDigitsFrom;
import static aljafemr.model.Person.validateStringInput;
import static aljafemr.model.Person.objectNullCheck;

/**
 * A Medical Record creates and stores record information, and produces a formatted record summary for console display.
 */

public class MedicalRecord {
    // Fields
    private final String recordId;
    private final LocalDate entryDate;
    private final Doctor author;
    private final String diagnosis;
    private final String notes;

    // Constants
    static final int DIAGNOSIS_LIMIT = 50;
    static final int NOTES_LIMIT = 100;

    // Parameterized constructor
    /**
     * Constructor creates a medical record object after validating all input fields.
     * @param recordId Required, prefix 'R', 4 characters long, last 3 must be digits.
     * @param entryDate Required, cannot be future date.
     * @param author Required.
     * @param diagnosis Required, limit of 50 characters.
     * @param notes Required, limit of 100 characters.
     *
     * @throws InvalidDataException if any fields above fail their rules. No object is created.
     */
    public MedicalRecord(String recordId, LocalDate entryDate, Doctor author, String diagnosis, String notes) throws InvalidDataException {
        validateRecordId(recordId);
        validateEntryDate(entryDate);
        objectNullCheck(author, "Author");
        validateStringInput(diagnosis, "Diagnosis", DIAGNOSIS_LIMIT);
        validateStringInput(notes, "Notes", NOTES_LIMIT);

        this.recordId = recordId;
        this.entryDate = entryDate;
        this.author = author;
        this.diagnosis = diagnosis;
        this.notes = notes;
    }

    // Getters
    public String getRecordId() { return this.recordId; }
    public LocalDate getEntryDate() { return this.entryDate; }
    public Doctor getAuthor() { return this.author; }
    public String getDiagnosis() { return this.diagnosis; }
    public String getNotes() { return this.notes; }

    // Private helper methods
    private void validateRecordId(String value) throws InvalidDataException {
        if (value == null || value.isBlank()){
            throw new InvalidDataException("Record ID is required.");
        }
        if(value.length() != 4 || value.charAt(0) != 'R'){
            throw new InvalidDataException("Invalid Record ID format: Must be 4 characters long beginning with 'R'.");
        }
        if (!isAllDigitsFrom(value, 1)) {
            throw new InvalidDataException("Invalid Record ID format: Last 3 characters must be digits.");
        }
    }
    private void validateEntryDate(LocalDate value) throws InvalidDataException {
        if (value == null){
            throw new InvalidDataException("Entry date is required.");
        }
        LocalDate now = LocalDate.now();
        if (value.isAfter(now)){
            throw new InvalidDataException("Entry date cannot be in the future.");
        }
    }

    // Public Methods
    /**
     * @return A summary of medical record as a formatted string.
     */
    public String getSummary(){
        return "Record Summary\n" +
                "ID: " + getRecordId() + "\n" +
                "Entry Date: " + getEntryDate() + "\n" +
                "Doctor: " + getAuthor().getFullName() + " " + getAuthor().getSpecialty() + "\n" +
                "Diagnosis: " + getDiagnosis() + "\n" +
                "Notes: " + getNotes() + "\n";
    }
}
