package aljafemr;

import aljafemr.model.Appointment;
import aljafemr.model.Patient;
import aljafemr.model.Doctor;
import aljafemr.exception.InvalidDataException;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class Chunk3Tests {
    public static void main(String[] args){
        System.out.println("Using the constructor to test both valid and\ninvalid cases of Patient, Doctor, and Appointment objects.");
        try {
            System.out.println("Creating valid Patient...");
            Patient patientOne = new Patient("P001", "John", "Doe", LocalDate.of(2002, 10,15), "8021234567", "Bob Smith");
            System.out.println("Patient created successfully ✅");
        } catch (InvalidDataException e) {
            System.out.println("BUG: valid Patient rejected " + e.getMessage());
        }
        try {
            System.out.println("Creating valid Doctor...");
            Doctor doctorOne = new Doctor("D001", "Mary", "Jane", LocalDate.of(2006,7,4), "Primary Care", "12-38577");
            System.out.println("Doctor created successfully ✅");
        } catch (InvalidDataException e) {
            System.out.println("BUG: valid Doctor rejected " + e.getMessage());
        }
        System.out.println(" ");

        System.out.println("TEST: Valid future appointment.");
        try {
            System.out.println("Creating new Patient, Doctor, & Appointment objects...");
            Patient patientOne = new Patient("P001", "John", "Doe", LocalDate.of(2002, 10,15), "8021234567", "Bob Smith");
            Doctor doctorOne = new Doctor("D001", "Mary", "Jane", LocalDate.of(2006,7,4), "Primary Care", "12-38577");
            Appointment apptOne = new Appointment("A001", patientOne, doctorOne, LocalDateTime.of(2027, 12, 15, 8,15), "a".repeat(100));
            System.out.println("Patient, Doctor, & Appointment objects created successfully ✅");
            System.out.println("Printing getters, confirming 100 characters is accepted for reason, & confirming status is SCHEDULED...");
            System.out.println("ID: " + apptOne.getAppointmentId());
            System.out.println("Patient:\n" + apptOne.getPatient().displayDetails());
            System.out.println("Doctor:\n" + apptOne.getDoctor().displayDetails());
            System.out.println("Date/time: " + apptOne.getDateTime());
            System.out.println("Reason: " + apptOne.getReason());
            System.out.println("Status: " + apptOne.getStatus());
            System.out.println("Appointment getters behave as expected, reason of 100 characters accepted, status is SCHEDULED ✅");
        } catch (InvalidDataException e) {
            System.out.print("❌BUG: valid future appointment rejected " + e.getMessage());
        }
        System.out.println(" ");

        System.out.println("TEST: Valid past appointment.");
        try {
            System.out.println("Creating a past Appointment...");
            Patient patientOne = new Patient("P001", "John", "Doe", LocalDate.of(2002, 10,15), "8021234567", "Bob Smith");
            Doctor doctorOne = new Doctor("D001", "Mary", "Jane", LocalDate.of(2006,7,4), "Primary Care", "12-38577");
            Appointment pastAppt = new Appointment("A002", patientOne, doctorOne, LocalDateTime.of(2026, 9, 28, 9, 0), "this appointment is in the past.");
            System.out.println("Past Appointment created successfully ✅");
        } catch (InvalidDataException e){
            System.out.print("❌BUG: valid past appointment rejected " + e.getMessage());
        }
        System.out.println(" ");

        System.out.println("Using the constructor to test invalid input for each parameter.");
        try {
            Patient patientOne = new Patient("P001", "John", "Doe", LocalDate.of(2002, 10,15), "8021234567", "Bob Smith");
            Doctor doctorOne = new Doctor("D001", "Mary", "Jane", LocalDate.of(2006,7,4), "Primary Care", "12-38577");
            System.out.println("TEST: Invalid ID.");
            System.out.println("creating Appointment for every invalid ID case...");
            try {
                Appointment apptOne = new Appointment(null, patientOne, doctorOne, LocalDateTime.of(2027, 12, 15, 8,15), "a".repeat(100));
                System.out.println("BUG: accepted");
            }catch (InvalidDataException e){
                System.out.println("Rejected as expected; null ID: " + e.getMessage());
            }
            try {
                Appointment apptOne = new Appointment(" ", patientOne, doctorOne, LocalDateTime.of(2027, 12, 15, 8,15), "a".repeat(100));
                System.out.println("BUG: accepted");
            }catch (InvalidDataException e){
                System.out.println("Rejected as expected; blank ID: " + e.getMessage());
            }
            try {
                Appointment apptOne = new Appointment("P032", patientOne, doctorOne, LocalDateTime.of(2027, 12, 15, 8,15), "a".repeat(100));
                System.out.println("BUG: accepted");
            }catch (InvalidDataException e){
                System.out.println("Rejected as expected; wrong prefix: " + e.getMessage());
            }
            try {
                Appointment apptOne = new Appointment("A01", patientOne, doctorOne, LocalDateTime.of(2027, 12, 15, 8,15), "a".repeat(100));
                System.out.println("BUG: accepted");
            }catch (InvalidDataException e){
                System.out.println("Rejected as expected; too short: " + e.getMessage());
            }
            try {
                Appointment apptOne = new Appointment("A0001", patientOne, doctorOne, LocalDateTime.of(2027, 12, 15, 8,15), "a".repeat(100));
                System.out.println("BUG: accepted");
            }catch (InvalidDataException e){
                System.out.println("Rejected as expected; too long: " + e.getMessage());
            }
            try {
                Appointment apptOne = new Appointment("A00F", patientOne, doctorOne, LocalDateTime.of(2027, 12, 15, 8,15), "a".repeat(100));
                System.out.println("BUG: accepted");
            }catch (InvalidDataException e){
                System.out.println("Rejected as expected; letter as digit: " + e.getMessage());
            }
            System.out.println(" ");

            System.out.println("TEST: Null Patient, Doctor, Date/time.");
            System.out.println("creating Appointment with null Patient, Doctor, & Date/time...");
            try {
                Appointment apptOne = new Appointment("A001", null, doctorOne, LocalDateTime.of(2027, 12, 15, 8,15), "a".repeat(100));
                System.out.println("BUG: accepted");
            } catch (InvalidDataException e){
                System.out.println("Rejected as expected; null Patient: " + e.getMessage());
            }
            try {
                Appointment apptOne = new Appointment("A001", patientOne, null, LocalDateTime.of(2027, 12, 15, 8,15), "a".repeat(100));
                System.out.println("BUG: accepted");
            } catch (InvalidDataException e){
                System.out.println("Rejected as expected; null Doctor: " + e.getMessage());
            }
            try {
                Appointment apptOne = new Appointment("A001", patientOne, doctorOne, null, "a".repeat(100));
                System.out.println("BUG: accepted");
            } catch (InvalidDataException e){
                System.out.println("Rejected as expected; null Date/time: " + e.getMessage());
            }
            System.out.println(" ");

            System.out.println("TEST: Null, blank, characters more than 100 for reason.");
            System.out.println("creating Appointment for every invalid reason case...");
            try {
                Appointment apptOne = new Appointment("A032", patientOne, doctorOne, LocalDateTime.of(2027, 12, 15, 8,15), null);
                System.out.println("BUG: accepted");
            } catch (InvalidDataException e){
                System.out.println("Rejected as expected; null reason: " + e.getMessage());
            }
            try {
                Appointment apptOne = new Appointment("A032", patientOne, doctorOne, LocalDateTime.of(2027, 12, 15, 8,15), " ");
                System.out.println("BUG: accepted");
            } catch (InvalidDataException e){
                System.out.println("Rejected as expected; blank reason: " + e.getMessage());
            }
            try {
                Appointment apptOne = new Appointment("A032", patientOne, doctorOne, LocalDateTime.of(2027, 12, 15, 8,15), "a".repeat(101));
                System.out.println("BUG: accepted");
            } catch (InvalidDataException e){
                System.out.println("Rejected as expected; more than 100 characters: " + e.getMessage());
            }
            System.out.println(" ");

            System.out.println("TEST: Truncation.");
            try {
                System.out.println("Creating Appointment with date/time including seconds and nanoseconds...");
                Appointment apptOne = new Appointment("A167", patientOne, doctorOne, LocalDateTime.of(2027, 12, 15, 8,15, 36, 15), "a".repeat(100));
                System.out.println("Confirming Appointment truncated time...");
                System.out.println("date/time of Appointment: " + apptOne.getDateTime());
                System.out.println("Date/time truncated successfully ✅");
            } catch (InvalidDataException e){
                System.out.println("BUG: " + e.getMessage());
            }
            System.out.println(" ");

            System.out.println("Testing status changes between SCHEDULED, COMPLETED, & CANCELLED.");
            try {
                System.out.println("TEST: Rescheduling a scheduled appointment.");
                Appointment apptOne = new Appointment("A167", patientOne, doctorOne, LocalDateTime.of(2027, 12, 15, 8,15, 36, 15), "a".repeat(100));
                System.out.println("Created scheduled appointment.");
                System.out.println("Status before: " + apptOne.getStatus());
                apptOne.reschedule(LocalDateTime.of(2026,12,13,9,30));
                System.out.println("Appointment rescheduled.");
                System.out.println("Status after: " + apptOne.getStatus());
                System.out.println("State changed successfully ✅");
            } catch (InvalidDataException e){
                System.out.println("BUG: Rescheduling failed; " + e.getMessage());
            }
            System.out.println(" ");

            try {
                System.out.println("TEST: Cancelling a scheduled appointment.");
                Appointment apptOne = new Appointment("A167", patientOne, doctorOne, LocalDateTime.of(2027, 12, 15, 8,15, 36, 15), "a".repeat(100));
                System.out.println("Created scheduled appointment.");
                System.out.println("Status before: " + apptOne.getStatus());
                apptOne.cancel();
                System.out.println("Appointment cancelled.");
                System.out.println("Status after: " + apptOne.getStatus());
                System.out.println("State changed successfully ✅");
            } catch (InvalidDataException e) {
                System.out.println("BUG: Cancelling failed; " + e.getMessage());
            }
            System.out.println(" ");

            try {
                System.out.println("TEST: Completing a scheduled appointment.");
                Appointment apptOne = new Appointment("A167", patientOne, doctorOne, LocalDateTime.of(2025, 12, 15, 8,15, 36, 15), "a".repeat(100));
                System.out.println("Created scheduled appointment in the past.");
                System.out.println("Status before: " + apptOne.getStatus());
                apptOne.complete();
                System.out.println("Appointment completed.");
                System.out.println("Status after: " + apptOne.getStatus());
                System.out.println("State changed successfully ✅");
            } catch (InvalidDataException e){
                System.out.println("BUG: Completing failed; " + e.getMessage());
            }
            System.out.println(" ");

            Appointment completedAppt = new Appointment("A167", patientOne, doctorOne, LocalDateTime.of(2025, 12, 15, 8,15, 36, 15), "a".repeat(100));
            completedAppt.complete();
            try {
                System.out.println("TEST: Rescheduling a completed appointment.");
                System.out.println("Created completed appointment.");
                System.out.println("Status before: " + completedAppt.getStatus());
                completedAppt.reschedule(LocalDateTime.of(2026,12,13,9,30));
                System.out.println("BUG: accepted");
            } catch (InvalidDataException e){
                System.out.println("Rejected as expected: " + e.getMessage());
                System.out.println("Status after: " + completedAppt.getStatus());
                System.out.println("State is unchanged ✅");
            }
            System.out.println(" ");

            try {
                System.out.println("TEST: Cancelling a completed appointment.");
                System.out.println("Created completed appointment.");
                System.out.println("Status before: " + completedAppt.getStatus());
                completedAppt.cancel();
                System.out.println("BUG: accepted");
            } catch (InvalidDataException e){
                System.out.println("Rejected as expected: " + e.getMessage());
                System.out.println("Status after: " + completedAppt.getStatus());
                System.out.println("State is unchanged ✅");
            }
            System.out.println(" ");

            try {
                System.out.println("TEST: Completing a completed appointment.");
                System.out.println("Created completed appointment.");
                System.out.println("Status before: " + completedAppt.getStatus());
                completedAppt.complete();
                System.out.println("BUG: accepted");
            } catch (InvalidDataException e){
                System.out.println("Rejected as expected: " + e.getMessage());
                System.out.println("Status after: " + completedAppt.getStatus());
                System.out.println("State is unchanged ✅");
            }
            System.out.println(" ");

            Appointment cancelledAppt = new Appointment("A167", patientOne, doctorOne, LocalDateTime.of(2025, 12, 15, 8,15, 36, 15), "a".repeat(100));
            cancelledAppt.cancel();
            try {
                System.out.println("TEST: Rescheduling a cancelled appointment.");
                System.out.println("Created cancelled appointment.");
                System.out.println("Status before: " + cancelledAppt.getStatus());
                cancelledAppt.reschedule(LocalDateTime.of(2027, 7,13,9,30));
                System.out.println("BUG: accepted");
            } catch (InvalidDataException e){
                System.out.println("Rejected as expected: " + e.getMessage());
                System.out.println("Status after: " + cancelledAppt.getStatus());
                System.out.println("State is unchanged ✅");
            }
            System.out.println(" ");

            try {
                System.out.println("TEST: Cancelling a cancelled appointment.");
                System.out.println("Created cancelled appointment.");
                System.out.println("Status before: " + cancelledAppt.getStatus());
                cancelledAppt.cancel();
                System.out.println("BUG: accepted");
            } catch (InvalidDataException e){
                System.out.println("Rejected as expected: " + e.getMessage());
                System.out.println("Status after: " + cancelledAppt.getStatus());
                System.out.println("State is unchanged ✅");
            }
            System.out.println(" ");

            try {
                System.out.println("TEST: Completing a cancelled appointment.");
                System.out.println("Created cancelled appointment.");
                System.out.println("Status before: " + cancelledAppt.getStatus());
                cancelledAppt.complete();
                System.out.println("BUG: accepted");
            } catch (InvalidDataException e){
                System.out.println("Rejected as expected: " + e.getMessage());
                System.out.println("Status after: " + cancelledAppt.getStatus());
                System.out.println("State is unchanged ✅");
            }
            System.out.println(" ");

            try {
                System.out.println("TEST: Completing a future scheduled appointment.");
                Appointment apptOne = new Appointment("A167", patientOne, doctorOne, LocalDateTime.of(2027, 12, 15, 8,15, 36, 15), "a".repeat(100));
                System.out.println("Created future scheduled appointment.");
                System.out.println("completing future appointment...");
                apptOne.complete();
                System.out.println("BUG: accepted");
            } catch (InvalidDataException e){
                System.out.println("Rejected as expected: " + e.getMessage());
            }
            System.out.println(" ");

            System.out.println("Testing details of reschedule().");
            try {
                System.out.println("TEST: Two Appointment reschedules in a row.");
                Appointment apptOne = new Appointment("A167", patientOne, doctorOne, LocalDateTime.of(2027, 12, 15, 8,15, 36, 15), "a".repeat(100));
                System.out.println("Created scheduled appointment.\nCurrent date: " + apptOne.getDateTime());
                apptOne.reschedule(LocalDateTime.of(2026, 11, 28, 10,30, 36, 15));
                System.out.println("First reschedule complete;\nNew date: " + apptOne.getDateTime());
                apptOne.reschedule(LocalDateTime.of(2027, 12, 7, 11,0, 36, 15));
                System.out.println("Second reschedule complete;\nNew date: " + apptOne.getDateTime());
                System.out.println("Date changed both times successfully ✅");
            } catch (InvalidDataException e){
                System.out.println("BUG: " + e.getMessage());
            }
            System.out.println(" ");

            Appointment apptThree = new Appointment("A199", patientOne, doctorOne, LocalDateTime.of(2027, 12, 15, 8,15, 36, 15), "a".repeat(100));
            try {
                System.out.println("TEST: Rescheduling with null date.");
                System.out.println("Created scheduled appointment.\nDate before: " + apptThree.getDateTime());
                System.out.println("Rescheduling with null date...");
                apptThree.reschedule(null);
                System.out.println("BUG: accepted");
            } catch (InvalidDataException e){
                System.out.println("Rejected as expected: " + e.getMessage());
                System.out.println("Date after: " + apptThree.getDateTime());
                System.out.println("Date is unchanged ✅");
            }
            System.out.println(" ");

            try {
                System.out.println("TEST: Rescheduling with past date.");
                System.out.println("Created scheduled appointment.\nDate before: " + apptThree.getDateTime());
                System.out.println("Rescheduling with past date...");
                apptThree.reschedule(LocalDateTime.of(2024,4,20,9,0));
                System.out.println("BUG: accepted");
            } catch (InvalidDataException e){
                System.out.println("Rejected as expected: " + e.getMessage());
                System.out.println("Date after: " + apptThree.getDateTime());
                System.out.println("Date is unchanged ✅");
            }
            System.out.println(" ");

            try {
                System.out.println("TEST: Rescheduling future appointment with the same time.");
                Appointment apptOne = new Appointment("A167", patientOne, doctorOne, LocalDateTime.of(2027, 12, 15, 8,15, 36, 15), "a".repeat(100));
                System.out.println("Created scheduled appointment.\nCurrent date: " + apptOne.getDateTime());
                apptOne.reschedule(LocalDateTime.of(2027, 12, 15, 8,15, 36, 15));
                System.out.println("Rescheduled with same time;\nDate: " + apptOne.getDateTime());
                System.out.println("Harmless; date is unchanged ✅");
            } catch (InvalidDataException e){
                System.out.println("BUG: " + e.getMessage());
            }
            System.out.println(" ");

            try {
                System.out.println("TEST: IsOccupyingSlot should return true only for SCHEDULED appointments.");
                Appointment apptA = new Appointment("A123", patientOne, doctorOne, LocalDateTime.of(2027, 12, 15, 8,15, 36, 15), "a".repeat(100));
                System.out.println("Created scheduled appointment.");
                Appointment apptB = new Appointment("A155", patientOne, doctorOne, LocalDateTime.of(2025, 12, 15, 8,15, 36, 15), "a".repeat(100));
                apptB.complete();
                System.out.println("Created completed appointment.");
                Appointment apptC = new Appointment("A119", patientOne, doctorOne, LocalDateTime.of(2027, 12, 15, 8,15, 36, 15), "a".repeat(100));
                apptC.cancel();
                System.out.println("Created cancelled appointment.");
                System.out.println("Scheduled appointment occupying slot: " + apptA.isOccupyingSlot() + " ✅");
                System.out.println("Completed appointment occupying slot: " + apptB.isOccupyingSlot() + " ✅");
                System.out.println("Cancelled appointment occupying slot: " + apptC.isOccupyingSlot() + " ✅");
            } catch (InvalidDataException e){
                System.out.println("BUG: " + e.getMessage());
            }
            System.out.println(" ");

        } catch (InvalidDataException e){
            System.out.println("❌BUG: valid Patient, Doctor, or Appointment rejected " + e.getMessage());
        }
    }
}
