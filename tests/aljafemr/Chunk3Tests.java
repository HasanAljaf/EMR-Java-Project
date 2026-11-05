package aljafemr;

import aljafemr.model.Appointment;
import aljafemr.model.AppointmentStatus;
import aljafemr.model.Patient;
import aljafemr.model.Doctor;
import aljafemr.exception.InvalidDataException;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class Chunk3Tests {
    public static void main(String[] args){
        System.out.println("Chunk Three Unit Tests");
        System.out.println(" ");
        System.out.println("TEST: Valid future appointment.");
        try {
            System.out.println("Creating new Patient, Doctor, & Appointment objects...");
            Patient patientOne = new Patient("P001", "John", "Doe", LocalDate.of(2002, 10,15), "8021234567", "Bob Smith");
            Doctor doctorOne = new Doctor("D001", "Mary", "Jane", LocalDate.of(2006,7,4), "Primary Care", "12-38577");
            Appointment apptOne = new Appointment("A011", patientOne, doctorOne, LocalDateTime.now().plusDays(5), "a".repeat(100));
            System.out.println("Patient, Doctor, & Appointment objects created successfully ✅");
            System.out.println("Printing getters, confirming 100 characters is accepted for reason, & confirming status is SCHEDULED...");
            System.out.println("ID: " + apptOne.getAppointmentId());
            System.out.println("Patient:\n" + apptOne.getPatient().displayDetails());
            System.out.println("Doctor:\n" + apptOne.getDoctor().displayDetails());
            System.out.println("Date/time: " + apptOne.getDateTime());
            System.out.println("Reason: " + apptOne.getReason());
            System.out.println("Status: " + apptOne.getStatus());
            System.out.println("Appointment getters behave as expected, reason of 100 characters is accepted, status is SCHEDULED ✅");
        } catch (InvalidDataException e) {
            System.out.println("❌BUG: valid future appointment rejected " + e.getMessage());
        }
        System.out.println(" ");

        System.out.println("TEST: Valid past appointment.");
        try {
            System.out.println("Creating a past Appointment...");
            Patient patientOne = new Patient("P001", "John", "Doe", LocalDate.of(2002, 10,15), "8021234567", "Bob Smith");
            Doctor doctorOne = new Doctor("D001", "Mary", "Jane", LocalDate.of(2006,7,4), "Primary Care", "12-38577");
            Appointment pastAppt = new Appointment("A012", patientOne, doctorOne, LocalDateTime.now().minusDays(5), "this appointment is in the past.");
            System.out.println("Past Appointment created successfully ✅");
        } catch (InvalidDataException e){
            System.out.println("❌BUG: valid past appointment rejected " + e.getMessage());
        }
        System.out.println(" ");

        System.out.println("Using the constructor to test invalid input for each parameter.");
        try {
            Patient patientOne = new Patient("P001", "John", "Doe", LocalDate.of(2002, 10,15), "8021234567", "Bob Smith");
            Doctor doctorOne = new Doctor("D001", "Mary", "Jane", LocalDate.of(2006,7,4), "Primary Care", "12-38577");
            System.out.println("TEST: Invalid ID.");
            System.out.println("creating Appointment for every invalid ID case...");
            try {
                Appointment apptOne = new Appointment(null, patientOne, doctorOne, LocalDateTime.now().plusDays(5), "a".repeat(100));
                System.out.println("BUG: accepted");
            }catch (InvalidDataException e){
                System.out.println("Rejected as expected; null ID: " + e.getMessage());
            }
            try {
                Appointment apptOne = new Appointment(" ", patientOne, doctorOne, LocalDateTime.now().plusDays(5), "a".repeat(100));
                System.out.println("BUG: accepted");
            }catch (InvalidDataException e){
                System.out.println("Rejected as expected; blank ID: " + e.getMessage());
            }
            try {
                Appointment apptOne = new Appointment("P032", patientOne, doctorOne, LocalDateTime.now().plusDays(5), "a".repeat(100));
                System.out.println("BUG: accepted");
            }catch (InvalidDataException e){
                System.out.println("Rejected as expected; wrong prefix: " + e.getMessage());
            }
            try {
                Appointment apptOne = new Appointment("A01", patientOne, doctorOne, LocalDateTime.now().plusDays(5), "a".repeat(100));
                System.out.println("BUG: accepted");
            }catch (InvalidDataException e){
                System.out.println("Rejected as expected; too short: " + e.getMessage());
            }
            try {
                Appointment apptOne = new Appointment("A0001", patientOne, doctorOne, LocalDateTime.now().plusDays(5), "a".repeat(100));
                System.out.println("BUG: accepted");
            }catch (InvalidDataException e){
                System.out.println("Rejected as expected; too long: " + e.getMessage());
            }
            try {
                Appointment apptOne = new Appointment("A00F", patientOne, doctorOne, LocalDateTime.now().plusDays(5), "a".repeat(100));
                System.out.println("BUG: accepted");
            }catch (InvalidDataException e){
                System.out.println("Rejected as expected; letter as digit: " + e.getMessage());
            }
            System.out.println(" ");

            System.out.println("TEST: Null Patient, Doctor, Date/time.");
            System.out.println("creating Appointment with null Patient, Doctor, & Date/time...");
            try {
                Appointment apptOne = new Appointment("A001", null, doctorOne, LocalDateTime.now().plusDays(5), "a".repeat(100));
                System.out.println("BUG: accepted");
            } catch (InvalidDataException e){
                System.out.println("Rejected as expected; null Patient: " + e.getMessage());
            }
            try {
                Appointment apptOne = new Appointment("A002", patientOne, null, LocalDateTime.now().plusDays(5), "a".repeat(100));
                System.out.println("BUG: accepted");
            } catch (InvalidDataException e){
                System.out.println("Rejected as expected; null Doctor: " + e.getMessage());
            }
            try {
                Appointment apptOne = new Appointment("A003", patientOne, doctorOne, null, "a".repeat(100));
                System.out.println("BUG: accepted");
            } catch (InvalidDataException e){
                System.out.println("Rejected as expected; null Date/time: " + e.getMessage());
            }
            System.out.println(" ");

            System.out.println("TEST: Testing all invalid cases for reason.");
            System.out.println("creating Appointment for every invalid reason case...");
            try {
                Appointment apptOne = new Appointment("A032", patientOne, doctorOne, LocalDateTime.now().plusDays(5), null);
                System.out.println("BUG: accepted");
            } catch (InvalidDataException e){
                System.out.println("Rejected as expected; null reason: " + e.getMessage());
            }
            try {
                Appointment apptOne = new Appointment("A033", patientOne, doctorOne, LocalDateTime.now().plusDays(5), " ");
                System.out.println("BUG: accepted");
            } catch (InvalidDataException e){
                System.out.println("Rejected as expected; blank reason: " + e.getMessage());
            }
            try {
                Appointment apptOne = new Appointment("A034", patientOne, doctorOne, LocalDateTime.now().plusDays(5), "a".repeat(101));
                System.out.println("BUG: accepted");
            } catch (InvalidDataException e){
                System.out.println("Rejected as expected; more than 100 characters: " + e.getMessage());
            }
            System.out.println(" ");

            System.out.println("TEST: Truncation.");
            try {
                System.out.println("Creating Appointment with date/time including seconds and nanoseconds...");
                Appointment apptOne = new Appointment("A137", patientOne, doctorOne, LocalDateTime.now().plusDays(5).withSecond(30).withNano(20), "a".repeat(100));
                System.out.println("appointment created.");
                System.out.println("Confirming Appointment truncated time...");
                System.out.println("date/time of Appointment: " + apptOne.getDateTime());
                if (apptOne.getDateTime().getSecond() == 0 && apptOne.getDateTime().getNano() == 0){
                    System.out.println("Date/time truncated successfully ✅");
                } else {
                    System.out.println("Date/time truncation failed ❌");
                }
            } catch (InvalidDataException e){
                System.out.println("BUG: Date/time not truncated; " + e.getMessage());
            }
            System.out.println(" ");

            System.out.println("Testing status changes between SCHEDULED, COMPLETED, & CANCELLED.");
            try {
                System.out.println("TEST: Rescheduling a scheduled appointment.");
                Appointment apptOne = new Appointment("A067", patientOne, doctorOne, LocalDateTime.now().plusDays(5), "a".repeat(100));
                System.out.println("Created scheduled appointment.");
                System.out.println("Status before: " + apptOne.getStatus());
                apptOne.reschedule(LocalDateTime.now().plusDays(7));
                System.out.println("Appointment rescheduled.");
                System.out.println("Status after: " + apptOne.getStatus());
                if (apptOne.getStatus() == AppointmentStatus.SCHEDULED){
                    System.out.println("Status is unchanged as expected ✅");
                } else {
                    System.out.println("Status changed unexpectedly ❌");
                }
            } catch (InvalidDataException e){
                System.out.println("BUG: Rescheduling failed; " + e.getMessage());
            }
            System.out.println(" ");

            try {
                System.out.println("TEST: Cancelling a scheduled appointment.");
                Appointment apptOne = new Appointment("A167", patientOne, doctorOne, LocalDateTime.now().plusDays(5), "a".repeat(100));
                System.out.println("Created scheduled appointment.");
                System.out.println("Status before: " + apptOne.getStatus());
                System.out.println("Cancelling appointment...");
                apptOne.cancel();
                System.out.println("appointment cancelled.");
                System.out.println("Status after: " + apptOne.getStatus());
                if (apptOne.getStatus() == AppointmentStatus.CANCELLED){
                    System.out.println("Status changed successfully ✅");
                } else {
                    System.out.println("Status change failed ❌");
                }
            } catch (InvalidDataException e) {
                System.out.println("BUG: Cancelling failed; " + e.getMessage());
            }
            System.out.println(" ");

            try {
                System.out.println("TEST: Completing a scheduled appointment.");
                Appointment apptOne = new Appointment("A166", patientOne, doctorOne, LocalDateTime.now().minusDays(5), "a".repeat(100));
                System.out.println("Created scheduled appointment in the past.");
                System.out.println("Status before: " + apptOne.getStatus());
                System.out.println("Completing appointment...");
                apptOne.complete();
                System.out.println("appointment completed.");
                System.out.println("Status after: " + apptOne.getStatus());
                if (apptOne.getStatus() == AppointmentStatus.COMPLETED){
                    System.out.println("Status changed successfully ✅");
                } else {
                    System.out.println("Status change failed ❌");
                }
            } catch (InvalidDataException e){
                System.out.println("BUG: Completing failed; " + e.getMessage());
            }
            System.out.println(" ");

            Appointment completedAppt1 = new Appointment("A168", patientOne, doctorOne, LocalDateTime.now().minusDays(5), "no real reason, test appointment.");
            completedAppt1.complete();
            try {
                System.out.println("TEST: Rescheduling a completed appointment.");
                System.out.println("Created completed appointment.");
                System.out.println("Status before: " + completedAppt1.getStatus());
                System.out.println("Rescheduling appointment...");
                completedAppt1.reschedule(LocalDateTime.now().plusDays(5));
                System.out.println("BUG: accepted");
            } catch (InvalidDataException e){
                System.out.println("Rejected as expected: " + e.getMessage());
                System.out.println("Status after: " + completedAppt1.getStatus());
                if (completedAppt1.getStatus() == AppointmentStatus.COMPLETED){
                    System.out.println("Status is unchanged as expected ✅");
                } else {
                    System.out.println("Status changed unexpectedly ❌");
                }
            }
            System.out.println(" ");

            Appointment completedAppt2 = new Appointment("A117", patientOne, doctorOne, LocalDateTime.now().minusDays(5), "no real reason, test appointment.");
            completedAppt2.complete();
            try {
                System.out.println("TEST: Cancelling a completed appointment.");
                System.out.println("Created completed appointment.");
                System.out.println("Status before: " + completedAppt2.getStatus());
                System.out.println("Cancelling appointment...");
                completedAppt2.cancel();
                System.out.println("BUG: accepted");
            } catch (InvalidDataException e){
                System.out.println("Rejected as expected: " + e.getMessage());
                System.out.println("Status after: " + completedAppt2.getStatus());
                if (completedAppt2.getStatus() == AppointmentStatus.COMPLETED){
                    System.out.println("Status is unchanged as expected ✅");
                } else {
                    System.out.println("Status changed unexpectedly ❌");
                }
            }
            System.out.println(" ");

            Appointment completedAppt3 = new Appointment("A114", patientOne, doctorOne, LocalDateTime.now().minusDays(5), "no real reason, test appointment.");
            completedAppt3.complete();
            try {
                System.out.println("TEST: Completing a completed appointment.");
                System.out.println("Created completed appointment.");
                System.out.println("Status before: " + completedAppt3.getStatus());
                System.out.println("Completing appointment...");
                completedAppt3.complete();
                System.out.println("BUG: accepted");
            } catch (InvalidDataException e){
                System.out.println("Rejected as expected: " + e.getMessage());
                System.out.println("Status after: " + completedAppt3.getStatus());
                if (completedAppt3.getStatus() == AppointmentStatus.COMPLETED){
                    System.out.println("Status is unchanged as expected ✅");
                } else {
                    System.out.println("Status changed unexpectedly ❌");
                }
            }
            System.out.println(" ");

            Appointment cancelledAppt1 = new Appointment("A109", patientOne, doctorOne, LocalDateTime.now().plusDays(5), "Fake appointment for test.");
            cancelledAppt1.cancel();
            try {
                System.out.println("TEST: Rescheduling a cancelled appointment.");
                System.out.println("Created cancelled appointment.");
                System.out.println("Status before: " + cancelledAppt1.getStatus());
                System.out.println("Rescheduling appointment...");
                cancelledAppt1.reschedule(LocalDateTime.now().plusDays(5));
                System.out.println("BUG: accepted");
            } catch (InvalidDataException e){
                System.out.println("Rejected as expected: " + e.getMessage());
                System.out.println("Status after: " + cancelledAppt1.getStatus());
                if (cancelledAppt1.getStatus() == AppointmentStatus.CANCELLED){
                    System.out.println("Status is unchanged as expected ✅");
                } else {
                    System.out.println("Status changed unexpectedly ❌");
                }
            }
            System.out.println(" ");

            Appointment cancelledAppt2 = new Appointment("A110", patientOne, doctorOne, LocalDateTime.now().plusDays(5), "Fake appointment for test.");
            cancelledAppt2.cancel();
            try {
                System.out.println("TEST: Cancelling a cancelled appointment.");
                System.out.println("Created cancelled appointment.");
                System.out.println("Status before: " + cancelledAppt2.getStatus());
                System.out.println("Cancelling appointment...");
                cancelledAppt2.cancel();
                System.out.println("BUG: accepted");
            } catch (InvalidDataException e){
                System.out.println("Rejected as expected: " + e.getMessage());
                System.out.println("Status after: " + cancelledAppt2.getStatus());
                if (cancelledAppt2.getStatus() == AppointmentStatus.CANCELLED){
                    System.out.println("Status is unchanged as expected ✅");
                } else {
                    System.out.println("Status changed unexpectedly ❌");
                }
            }
            System.out.println(" ");

            Appointment cancelledAppt3 = new Appointment("A111", patientOne, doctorOne, LocalDateTime.now().plusDays(5), "Fake appointment for test.");
            cancelledAppt3.cancel();
            try {
                System.out.println("TEST: Completing a cancelled appointment.");
                System.out.println("Created cancelled appointment.");
                System.out.println("Status before: " + cancelledAppt3.getStatus());
                System.out.println("Completing appointment...");
                cancelledAppt3.complete();
                System.out.println("BUG: accepted");
            } catch (InvalidDataException e){
                System.out.println("Rejected as expected: " + e.getMessage());
                System.out.println("Status after: " + cancelledAppt3.getStatus());
                if (cancelledAppt3.getStatus() == AppointmentStatus.CANCELLED){
                    System.out.println("Status is unchanged as expected ✅");
                } else {
                    System.out.println("Status changed unexpectedly ❌");
                }
            }
            System.out.println(" ");

            Appointment apptX32 = new Appointment("A980", patientOne, doctorOne, LocalDateTime.now().plusDays(5), "Another fake appointment.");
            try {
                System.out.println("TEST: Completing a future scheduled appointment.");
                System.out.println("Created future scheduled appointment.");
                System.out.println("Status before: " + apptX32.getStatus());
                System.out.println("completing future appointment...");
                apptX32.complete();
                System.out.println("BUG: accepted");
            } catch (InvalidDataException e){
                System.out.println("Rejected as expected: " + e.getMessage());
                System.out.println("Status after: " + apptX32.getStatus());
                if (apptX32.getStatus() == AppointmentStatus.SCHEDULED){
                    System.out.println("Status is unchanged as expected ✅");
                } else {
                    System.out.println("Status changed unexpectedly ❌");
                }
            }
            System.out.println(" ");

            System.out.println("Testing details of reschedule().");
            try {
                System.out.println("TEST: Two Appointment reschedules in a row.");
                Appointment apptOne = new Appointment("A169", patientOne, doctorOne, LocalDateTime.now().plusDays(5), "Fake, fake appointment.");
                System.out.println("Created scheduled appointment.\nCurrent date: " + apptOne.getDateTime());
                LocalDateTime currentDateTime = apptOne.getDateTime();
                System.out.println("rescheduling...");
                apptOne.reschedule(LocalDateTime.now().plusDays(6));
                System.out.println("First reschedule complete;\nNew date: " + apptOne.getDateTime());
                if (!apptOne.getDateTime().equals(currentDateTime)){
                    System.out.println("Date/time changed successfully ✅");
                } else {
                    System.out.println("Date/time change failed ❌");
                }
                LocalDateTime firstRescheduleDateTime = apptOne.getDateTime();
                System.out.println("rescheduling...");
                apptOne.reschedule(LocalDateTime.now().plusDays(7));
                System.out.println("Second reschedule complete;\nNew date: " + apptOne.getDateTime());
                if (!apptOne.getDateTime().equals(firstRescheduleDateTime)){
                    System.out.println("Date/time changed successfully ✅");
                } else {
                    System.out.println("Date/time change failed ❌");
                }
            } catch (InvalidDataException e){
                System.out.println("BUG: " + e.getMessage());
            }
            System.out.println(" ");

            Appointment apptThree1 = new Appointment("A199", patientOne, doctorOne, LocalDateTime.now().plusDays(5), "Fake, fake appointment.");
            LocalDateTime dateBefore1 = apptThree1.getDateTime();
            try {
                System.out.println("TEST: Rescheduling with null date.");
                System.out.println("Created scheduled appointment.\nDate before: " + apptThree1.getDateTime());
                System.out.println("Rescheduling with null date...");
                apptThree1.reschedule(null);
                System.out.println("BUG: accepted");
            } catch (InvalidDataException e){
                System.out.println("Rejected as expected: " + e.getMessage());
                System.out.println("Date after: " + apptThree1.getDateTime());
                if (apptThree1.getDateTime().equals(dateBefore1)){
                    System.out.println("Date/time is unchanged as expected ✅");
                } else {
                    System.out.println("Date/time changed unexpectedly ❌");
                }
            }
            System.out.println(" ");

            Appointment apptThree2 = new Appointment("A092", patientOne, doctorOne, LocalDateTime.now().plusDays(5), "Fake, fake appointment.");
            LocalDateTime dateBefore2 = apptThree2.getDateTime();
            try {
                System.out.println("TEST: Rescheduling with past date.");
                System.out.println("Created scheduled appointment.\nDate before: " + apptThree2.getDateTime());
                System.out.println("Rescheduling with past date...");
                apptThree2.reschedule(LocalDateTime.now().minusDays(5));
                System.out.println("BUG: accepted");
            } catch (InvalidDataException e){
                System.out.println("Rejected as expected: " + e.getMessage());
                System.out.println("Date after: " + apptThree2.getDateTime());
                if (apptThree2.getDateTime().equals(dateBefore2)){
                    System.out.println("Date/time is unchanged as expected ✅");
                } else {
                    System.out.println("Date/time changed unexpectedly ❌");
                }
            }
            System.out.println(" ");

            try {
                System.out.println("TEST: Rescheduling future appointment with the same time.");
                Appointment apptOne = new Appointment("A170", patientOne, doctorOne, LocalDateTime.now().plusDays(5), "Fake, fake appointment.");
                LocalDateTime dateBefore3 = apptOne.getDateTime();
                System.out.println("Created scheduled appointment.\nCurrent date: " + apptOne.getDateTime());
                System.out.println("Rescheduling with same date...");
                apptOne.reschedule(dateBefore3);
                System.out.println("rescheduled.\nDate: " + apptOne.getDateTime());
                if (apptOne.getDateTime().equals(dateBefore3)){
                    System.out.println("Date/time is unchanged as expected ✅");
                } else {
                    System.out.println("Date/time changed unexpectedly ❌");
                }
            } catch (InvalidDataException e){
                System.out.println("BUG: " + e.getMessage());
            }
            System.out.println(" ");

            Appointment pastAppt = new Appointment("A171", patientOne, doctorOne, LocalDateTime.now().minusDays(5), "Fake, fake appointment.");
            LocalDateTime dateBefore4 = pastAppt.getDateTime();
            try {
                System.out.println("TEST: Rescheduling past appointment with the same time.\n(expected outcome: past same-time reschedule is rejected)");
                System.out.println("Created a past scheduled appointment.\nCurrent date: " + pastAppt.getDateTime());
                System.out.println("Rescheduling with same date...");
                pastAppt.reschedule(dateBefore4);
                System.out.println("BUG: accepted");
            } catch (InvalidDataException e){
                System.out.println("Rejected as expected: " + e.getMessage());
                if (pastAppt.getDateTime().equals(dateBefore4)){
                    System.out.println("Date/time is unchanged as expected ✅");
                } else {
                    System.out.println("Date/time changed unexpectedly ❌");
                }
            }
            System.out.println(" ");

            try {
                System.out.println("TEST: IsOccupyingSlot should return true only for SCHEDULED appointments.");
                Appointment apptA = new Appointment("A123", patientOne, doctorOne, LocalDateTime.now().plusDays(5), "Fake, fake appointment.");
                System.out.println("Created scheduled appointment.");
                Appointment apptB = new Appointment("A155", patientOne, doctorOne, LocalDateTime.now().minusDays(5), "Fake, fake appointment.");
                apptB.complete();
                System.out.println("Created completed appointment.");
                Appointment apptC = new Appointment("A119", patientOne, doctorOne, LocalDateTime.now().plusDays(5), "Fake, fake appointment.");
                apptC.cancel();
                System.out.println("Created cancelled appointment.");
                if (apptA.isOccupyingSlot()){
                    System.out.println("Scheduled appointment occupying slot: " + apptA.isOccupyingSlot());
                    System.out.println("True as expected ✅");
                } else {
                    System.out.println("Scheduled appointment occupying slot: " + apptA.isOccupyingSlot());
                    System.out.println("Unexpected value ❌ should be true");
                }
                if (!apptB.isOccupyingSlot()){
                    System.out.println("Completed appointment occupying slot: " + apptB.isOccupyingSlot());
                    System.out.println("False as expected ✅");
                } else {
                    System.out.println("Completed appointment occupying slot: " + apptB.isOccupyingSlot());
                    System.out.println("Unexpected value ❌ should be false");
                }
                if (!apptC.isOccupyingSlot()){
                    System.out.println("Cancelled appointment occupying slot: " + apptC.isOccupyingSlot());
                    System.out.println("False as expected ✅");
                } else {
                    System.out.println("Cancelled appointment occupying slot: " + apptC.isOccupyingSlot());
                    System.out.println("Unexpected value ❌ should be false");
                }
            } catch (InvalidDataException e){
                System.out.println("BUG: " + e.getMessage());
            }
            System.out.println(" ");

        } catch (InvalidDataException e){
            System.out.println("❌BUG: valid Patient, Doctor, or Appointment rejected " + e.getMessage());
        }
    }
}
