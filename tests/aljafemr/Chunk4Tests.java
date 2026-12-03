package aljafemr;

import aljafemr.model.Doctor;
import aljafemr.model.MedicalRecord;
import aljafemr.exception.InvalidDataException;
import aljafemr.model.Patient;

import java.time.LocalDate;
import java.util.List;

public class Chunk4Tests {
    public static void main(String[] args){
        try {
            System.out.println("Chunk Four Unit Tests");
            System.out.println("---------------------------");
            System.out.println("MedicalRecord: Testing invalid inputs using the constructor for each parameter.");
            System.out.println("----------------------------");
            System.out.println("TEST: Invalid ID");
            System.out.println("creating medical record with every invalid ID case...");
            Doctor doctorOne = new Doctor("D001", "Mary", "Jane", LocalDate.of(2006,7,4), "Primary Care", "12-38577");
            LocalDate now = LocalDate.now();
            try {
                MedicalRecord r1 = new MedicalRecord(null, now, doctorOne, "This is a fake diagnosis", "These notes are fictitious");
                System.out.println("❌Bug Accepted; invalid record id");
            } catch (InvalidDataException e){
                System.out.println("✅Rejected as expected; null ID: " + e.getMessage());
            }
            try {
                MedicalRecord r1 = new MedicalRecord(" ", now, doctorOne, "This is a fake diagnosis", "These notes are fictitious");
                System.out.println("❌Bug Accepted; invalid record id");
            } catch (InvalidDataException e){
                System.out.println("✅Rejected as expected; blank ID: " + e.getMessage());
            }
            try {
                MedicalRecord r1 = new MedicalRecord("D001", now, doctorOne, "This is a fake diagnosis", "These notes are fictitious");
                System.out.println("❌Bug Accepted: invalid record id");
            } catch (InvalidDataException e){
                System.out.println("✅Rejected as expected; wrong prefix: " + e.getMessage());
            }
            try {
                MedicalRecord r1 = new MedicalRecord("R03E", now, doctorOne, "This is a fake diagnosis", "These notes are fictitious");
                System.out.println("❌Bug Accepted; invalid  record id");
            } catch (InvalidDataException e){
                System.out.println("✅Rejected as expected; letter as digit: " + e.getMessage());
            }
            try {
                MedicalRecord r1 = new MedicalRecord("R0001", now, doctorOne, "This is a fake diagnosis", "These notes are fictitious");
                System.out.println("❌Bug Accepted; invalid record id");
            } catch (InvalidDataException e){
                System.out.println("✅Rejected as expected; too long: " + e.getMessage());
            }
            try {
                MedicalRecord r1 = new MedicalRecord("R01", now, doctorOne, "This is a fake diagnosis", "These notes are fictitious");
                System.out.println("❌Bug Accepted; invalid record id");
            } catch (InvalidDataException e){
                System.out.println("✅Rejected as expected; too short: " + e.getMessage());
            }
            System.out.println("----------------------------");
            System.out.println("TEST: Invalid entryDate");
            System.out.println("creating medical record with every invalid entryDate case...");
            try {
                MedicalRecord r1 = new MedicalRecord("R001", null, doctorOne, "This is a fake diagnosis", "These notes are fictitious");
                System.out.println("❌Bug Accepted; invalid entry date");
            } catch (InvalidDataException e){
                System.out.println("✅Rejected as expected; null date: " + e.getMessage());
            }
            try {
                MedicalRecord r1 = new MedicalRecord("R001", now.plusDays(1), doctorOne, "This is a fake diagnosis", "These notes are fictitious");
                System.out.println("❌Bug Accepted; invalid entry date");
            } catch (InvalidDataException e){
                System.out.println("✅Rejected as expected; future date: " + e.getMessage());
            }
            System.out.println("----------------------------");
            System.out.println("TEST: Invalid author");
            System.out.println("creating medical record with invalid author case...");
            try {
                MedicalRecord r1 = new MedicalRecord("R001", now, null, "This is a fake diagnosis", "These notes are fictitious");
                System.out.println("❌Bug Accepted; invalid author");
            } catch (InvalidDataException e){
                System.out.println("✅Rejected as expected; null author: " + e.getMessage());
            }
            System.out.println("----------------------------");
            System.out.println("TEST: Invalid diagnosis");
            System.out.println("creating medical record with every invalid diagnosis case...");
            try {
                MedicalRecord r1 = new MedicalRecord("R001", now, doctorOne, null, "These notes are fictitious");
                System.out.println("❌Bug Accepted; invalid diagnosis");
            } catch (InvalidDataException e){
                System.out.println("✅Rejected as expected; null diagnosis: " + e.getMessage());
            }
            try {
                MedicalRecord r1 = new MedicalRecord("R001", now, doctorOne, " ", "These notes are fictitious");
                System.out.println("❌Bug Accepted; invalid diagnosis");
            } catch (InvalidDataException e){
                System.out.println("✅Rejected as expected; blank diagnosis: " + e.getMessage());
            }
            try {
                MedicalRecord r1 = new MedicalRecord("R001", now, doctorOne, "-".repeat(51), "These notes are fictitious");
                System.out.println("❌Bug Accepted; invalid diagnosis");
            } catch (InvalidDataException e){
                System.out.println("✅Rejected as expected; exceed 50 characters: " + e.getMessage());
            }
            System.out.println("----------------------------");
            System.out.println("TEST: Invalid notes");
            System.out.println("creating medical record with every invalid notes case...");
            try {
                MedicalRecord r1 = new MedicalRecord("R001", now, doctorOne, "This is a fake diagnosis", null);
                System.out.println("❌Bug Accepted; invalid notes");
            } catch (InvalidDataException e){
                System.out.println("✅Rejected as expected; null notes: " + e.getMessage());
            }
            try {
                MedicalRecord r1 = new MedicalRecord("R001", now, doctorOne, "This is a fake diagnosis", " ");
                System.out.println("❌Bug Accepted; invalid notes");
            } catch (InvalidDataException e){
                System.out.println("✅Rejected as expected; blank notes: " + e.getMessage());
            }
            try {
                MedicalRecord r1 = new MedicalRecord("R001", now, doctorOne, "This is a fake diagnosis", "-".repeat(101));
                System.out.println("❌Bug Accepted; invalid notes");
            } catch (InvalidDataException e){
                System.out.println("✅Rejected as expected; exceeds 100 characters: " + e.getMessage());
            }
            System.out.println("----------------------------");
            System.out.println("TEST: getSummary()");
            System.out.println("calling getSummary()...");
            try {
                String expectedRecordId = "R001";
                String expectedDiagnosis = "This is a fake diagnosis";
                String expectedNotes = "These notes are fictitious";
                MedicalRecord r1 = new MedicalRecord(expectedRecordId, now, doctorOne, expectedDiagnosis, expectedNotes);
                if (r1.getSummary().contains(expectedRecordId) && r1.getSummary().contains(doctorOne.getFullName()) && r1.getSummary().contains(expectedDiagnosis) && r1.getSummary().contains(expectedNotes)) {
                    System.out.println(r1.getSummary());
                    System.out.println("✅Returns formatted String as expected.");
                } else {
                    System.out.println("❌ Summary missing expected values.");
                }
            } catch (InvalidDataException e) {
                System.out.println("❌ Rejected unexpectedly: " + e.getMessage());
            }
            System.out.println("----------------------------");
            System.out.println("TEST: Valid MedicalRecord");
            try {
                String expectedID = "R123";
                String expectedDiagnosis = "This is a fake diagnosis";
                String expectedNotes = "These notes are fictitious";
                System.out.println("creating valid medical record...");
                MedicalRecord r1 = new MedicalRecord(expectedID, now, doctorOne, expectedDiagnosis, expectedNotes);
                if (r1.getRecordId().equals(expectedID)){
                    System.out.println("Record ID stored correctly ✅");
                } else {
                    System.out.println("❌Record ID was " + r1.getRecordId());
                }
                if (r1.getEntryDate().equals(now)){
                    System.out.println("Entry date stored correctly ✅");
                } else {
                    System.out.println("❌Entry date was " + r1.getEntryDate());
                }
                if (r1.getAuthor().equals(doctorOne)){
                    System.out.println("Author stored correctly ✅");
                } else {
                    System.out.println("❌Author was " + r1.getAuthor());
                }
                if (r1.getDiagnosis().equals(expectedDiagnosis)){
                    System.out.println("Diagnosis stored correctly ✅");
                } else {
                    System.out.println("❌Diagnosis was " + r1.getDiagnosis());
                }
                if (r1.getNotes().equals(expectedNotes)){
                    System.out.println("Notes stored correctly ✅");
                } else {
                    System.out.println("❌Notes was " + r1.getNotes());
                }
            } catch (InvalidDataException e){
                System.out.println("❌BUG: valid record rejected; " + e.getMessage() );
            }
            System.out.println("----------------------------");
            System.out.println("Patient: Testing medicalHistory Array List");
            try {
                System.out.println("TEST: Creating records and printing the order.");
                System.out.println("creating patient...");
                Patient johnDoe = new Patient("P100", "John", "Doe", LocalDate.of(2002, 7, 13), "8027341190", "Mary Doe");
                System.out.println("creating 3 medical records...");
                MedicalRecord r1 = new MedicalRecord("R001", now, doctorOne, "Diagnosis 1.", "You broke your arm.");
                MedicalRecord r2 = new MedicalRecord("R002", now, doctorOne, "Diagnosis 2", "You have dementia.");
                MedicalRecord r3 = new MedicalRecord("R003", now, doctorOne, "Diagnosis 3.", "Arthritis.");
                System.out.println("adding records to patient's medicalHistory...");
                johnDoe.addMedicalRecord(r1);
                johnDoe.addMedicalRecord(r2);
                johnDoe.addMedicalRecord(r3);
                System.out.println("check: medicalHistory's size is 3 records...");
                if (johnDoe.getMedicalHistory().size() == 3){
                    System.out.println("✅ confirmed.");
                } else {
                    System.out.println("❌ medicalHistory's size is " + johnDoe.getMedicalHistory().size());
                }
                System.out.println("check: medicalHistory prints records in order...");
                for (MedicalRecord r : johnDoe.getMedicalHistory()){
                    System.out.println(r.getRecordId());
                }
                if (johnDoe.getMedicalHistory().getFirst().getRecordId().equals("R001") && johnDoe.getMedicalHistory().get(1).getRecordId().equals("R002") && johnDoe.getMedicalHistory().get(2).getRecordId().equals("R003")){
                    System.out.println("✅ confirmed.");
                } else {
                    System.out.println("❌ BUG: records not ordered correctly.");
                }
                System.out.println("----------------------------");
                System.out.println("TEST: Creating a null record.");
                try {
                    System.out.println("adding null record...");
                    johnDoe.addMedicalRecord(null);
                    System.out.println("BUG: accepted, null record added.");
                } catch (InvalidDataException e) {
                    System.out.println("✅ rejected as expected: " + e.getMessage());
                    if (johnDoe.getMedicalHistory().size() == 3){
                        System.out.println("✅ Medical history size is unchanged - " + johnDoe.getMedicalHistory().size());
                    } else {
                        System.out.println("❌ BUG: medical history size changed - " + johnDoe.getMedicalHistory().size());
                    }
                }
                System.out.println("----------------------------");
                System.out.println("TEST: Adding a record with an existing ID.");
                try {
                    System.out.println("creating record...");
                    MedicalRecord duplicateId = new MedicalRecord("R003", now, doctorOne, "Diagnosis 4.", "Psychosis.");
                    System.out.println("adding record...");
                    johnDoe.addMedicalRecord(duplicateId);
                    System.out.println("BUG: accepted, record with duplicate ID added.");
                } catch (InvalidDataException e) {
                    System.out.println("✅ rejected as expected: " + e.getMessage());
                    if (johnDoe.getMedicalHistory().size() == 3){
                        System.out.println("✅ Medical history size is unchanged - " + johnDoe.getMedicalHistory().size());
                    } else {
                        System.out.println("❌ BUG: medical history size changed - " + johnDoe.getMedicalHistory().size());
                    }
                }
                System.out.println("----------------------------");
                System.out.println("TEST: getMedicalHistory() mutation.");
                System.out.println("calling getMedicalHistory() and storing value in variable...");
                List<MedicalRecord> mutationHistory = johnDoe.getMedicalHistory();
                System.out.println("adding record to retrieved medical history...");
                MedicalRecord r4 = new MedicalRecord("R004", now, doctorOne, "Diagnosis 4.", "Obesity.");
                mutationHistory.add(r4);
                System.out.println("checking that original medicalHistory array is unchanged...");
                if (johnDoe.getMedicalHistory().size() == 3){
                    System.out.println("✅ confirmed.");
                } else {
                    System.out.println("❌ BUG: original array changed - " + johnDoe.getMedicalHistory().size());
                }
                System.out.println("----------------------------");
                System.out.println("Looping through medicalHistory and printing summary.");
                for (MedicalRecord record : johnDoe.getMedicalHistory()){
                    System.out.println(record.getSummary());
                }
            } catch (InvalidDataException e){
                System.out.println("Error: adding 3 records to medical history of patient; " + e.getMessage());
            }

        } catch (InvalidDataException e) {
            System.out.println("General Error: "  + e.getMessage());
        }
    }
}
