package aljafemr;

// Class Imports
import aljafemr.application.EMRSystem;
import aljafemr.exception.AppointmentConflictException;
import aljafemr.exception.InvalidDataException;
import aljafemr.exception.RecordNotFoundException;
import aljafemr.model.*;

// Utility Imports
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public class Chunk6Tests {
    public static EMRSystem helper() throws InvalidDataException {
        Patient p1 = new Patient("P001", "John", "Doe", LocalDate.now().minusYears(30), "8021238790", "Bob Doe");
        Doctor d1 = new Doctor("D001", "Andrew", "Jackson", LocalDate.now().minusYears(40), "Adult Care", "13-776480");
        Doctor d2 = new Doctor("D002", "James", "Fernando", LocalDate.now().minusYears(55), "Neurology", "13-887623");
        EMRSystem system = new EMRSystem();
        system.addPatient(p1);
        system.addDoctor(d1);
        system.addDoctor(d2);
        return system;
    }
    static void main(String[] args) {
        LocalDateTime futureDate = LocalDateTime.now().plusDays(2).withHour(10).withMinute(0);
        System.out.println("Chunk Six Unit Tests");
        System.out.println("System with patient and two doctors created.");
        System.out.println("---------------------------");
        System.out.println("Test 1: scheduling a valid appointment.");
        try {
            EMRSystem system = helper();
            System.out.println("scheduling appointment...");
            Appointment returnedAppointment = system.scheduleAppointment("P001", "D001", futureDate.withSecond(30), "This is a made up appointment for a unit test.");
            if (returnedAppointment.getAppointmentId().equals("A001")){
                System.out.println("✅Appointment ID equals A001 as expected.");
            } else {
                System.out.println("❌Unexpected Appointment ID: " + returnedAppointment.getAppointmentId());
            }
            if (returnedAppointment.getStatus() == AppointmentStatus.SCHEDULED){
                System.out.println("✅Appointment status is SCHEDULED as expected.");
            } else {
                System.out.println("❌Unexpected Appointment status: " + returnedAppointment.getStatus());
            }
            if (returnedAppointment.getDateTime().getSecond() == 0){
                System.out.println("✅Appointment time truncated successfully.");
            } else {
                System.out.println("❌Appointment time failed truncation.");
            }
            if (system.findAppointmentById("A001").equals(returnedAppointment)){
                System.out.println("✅Correct appointment returned with find method.");
            } else {
                System.out.println("❌Incorrect appointment returned with find method.");
            }
        } catch (InvalidDataException e){
            System.out.println("❌Error; invalid data: " + e.getMessage());
        } catch (RecordNotFoundException e){
            System.out.println("❌Error; no record found: " + e.getMessage());
        } catch (AppointmentConflictException e){
            System.out.println("❌Error; appointment conflict: " + e.getMessage());
        }

        System.out.println("---------------------------");
        System.out.println("Test 2: scheduling appointment with non-existent patient and doctor.");
        try {
            System.out.println("scheduling with non-existent patient...");
            EMRSystem system = helper();
            system.scheduleAppointment("P999", "D001", futureDate, "This appointment will not be scheduled because patient doesn't exist.");
            System.out.println("❌BUG accepted");
        } catch (InvalidDataException e){
            System.out.println("❌Error; invalid data: " + e.getMessage());
        } catch (RecordNotFoundException e){
            System.out.println("✅Rejected as expected: " + e.getMessage());
        } catch (AppointmentConflictException e){
            System.out.println("❌Error; appointment conflict: " + e.getMessage());
        }
        try {
            System.out.println("scheduling with non-existent doctor...");
            EMRSystem system = helper();
            system.scheduleAppointment("P001", "D999", futureDate, "This appointment will not be scheduled because doctor doesn't exist.");
            System.out.println("❌BUG accepted");
        } catch (InvalidDataException e){
            System.out.println("❌Error; invalid data: " + e.getMessage());
        } catch (RecordNotFoundException e){
            System.out.println("✅Rejected as expected: " + e.getMessage());
        } catch (AppointmentConflictException e){
            System.out.println("❌Error; appointment conflict: " + e.getMessage());
        }

        System.out.println("---------------------------");
        System.out.println("Test 3: scheduling appointment with past date.");
        try {
            System.out.println("scheduling appointment...");
            EMRSystem system = helper();
            try {
                system.scheduleAppointment("P001", "D001", LocalDateTime.now().minusDays(2), "This appointment won't be scheduled due to invalid date entry.");
                System.out.println("❌BUG accepted");
            } catch (InvalidDataException e){
                System.out.println("✅Rejected as expected: " + e.getMessage());
            } catch (RecordNotFoundException e){
                System.out.println("❌Error; no record found: " + e.getMessage());
            } catch (AppointmentConflictException e){
                System.out.println("❌Error; appointment conflict: " + e.getMessage());
            }
            if (system.formatId("appointments").equals("A001")){
                System.out.println("✅Appointment next ID is unchanged as expected.");
            } else {
                System.out.println("❌Appointment next ID changed unexpectedly: " + system.formatId("appointments"));
            }
        } catch (InvalidDataException e){
            System.out.println("ERROR; system creation failed: " + e.getMessage());
        }

        System.out.println("---------------------------");
        System.out.println("Test 4: booking two appointments with the same time.");
        try {
            EMRSystem system = helper();
            try {
                System.out.println("booking first appointment...");
                system.scheduleAppointment("P001", "D001", futureDate, "This appointment is not real. Nothing is real. This is a simulated program!");
                System.out.println("booking second appointment at the same time...");
                system.scheduleAppointment("P001", "D001", futureDate, "This appointment won't be booked due to appointment conflict.");
                System.out.println("❌BUG accepted");
            } catch (InvalidDataException e){
                System.out.println("❌Error; invalid data: " + e.getMessage());
            } catch (RecordNotFoundException e){
                System.out.println("❌Error; no record found: " + e.getMessage());
            } catch (AppointmentConflictException e){
                System.out.println("✅Rejected as expected; appointment conflict: " + e.getMessage());
            }
            if (system.formatId("appointments").equals("A002")){
                System.out.println("✅Appointment next ID is unchanged as expected.");
            } else {
                System.out.println("❌Appointment next ID changed unexpectedly: " + system.formatId("appointments"));
            }
        } catch (InvalidDataException e){
            System.out.println("ERROR; system creation failed: " + e.getMessage());
        }

        System.out.println("---------------------------");
        System.out.println("Test 5: booking two different doctors with the same time.");
        try {
            EMRSystem system = helper();
            try {
                System.out.println("booking first doctor...");
                system.scheduleAppointment("P001", "D001", futureDate, "Another fake appointment.");
                System.out.println("booking second doctor with same time...");
                Appointment returnedAppointment = system.scheduleAppointment("P001", "D002", futureDate, "Another fake appointment 2.0.");
                System.out.println("✅Booking successful.");
                if (returnedAppointment.getAppointmentId().equals("A002")){
                    System.out.println("✅Returned ID is A002 as expected.");
                } else {
                    System.out.println("❌Unexpected returned ID: " + returnedAppointment.getAppointmentId());
                }
            } catch (InvalidDataException e){
                System.out.println("❌Error; invalid data: " + e.getMessage());
            } catch (RecordNotFoundException e){
                System.out.println("❌Error; no record found: " + e.getMessage());
            } catch (AppointmentConflictException e){
                System.out.println("❌Error; appointment conflict: " + e.getMessage());
            }
        } catch (InvalidDataException e){
            System.out.println("ERROR; system creation failed: " + e.getMessage());
        }

        System.out.println("---------------------------");
        System.out.println("Test 6: verifying that isOcuppyingSlot() works as intended.");
        try {
            EMRSystem system = helper();
            try {
                System.out.println("booking first appointment...");
                system.scheduleAppointment("P001", "D001", futureDate, "This appointment will be cancelled instantly.");
                System.out.println("cancelling appointment...");
                system.cancelAppointment("A001");
                System.out.println("booking another appointment with same doctor and time...");
                Appointment secondBooking = system.scheduleAppointment("P001", "D001", futureDate, "This appointment will not be cancelled.");
                if (secondBooking.getAppointmentId().equals("A002")){
                    System.out.println("✅isOccupyingSlot works as intended.");
                } else {
                    System.out.println("❌isOccupyingSlot method unsuccessful.");
                }
            } catch (InvalidDataException e){
                System.out.println("❌Error; invalid data: " + e.getMessage());
            } catch (RecordNotFoundException e){
                System.out.println("❌Error; no record found: " + e.getMessage());
            } catch (AppointmentConflictException e){
                System.out.println("❌Error; appointment conflict: " + e.getMessage());
            }
        } catch (InvalidDataException e){
            System.out.println("ERROR; system creation failed: " + e.getMessage());
        }
        System.out.println("---------------------------");
        System.out.println("Test 7a: cancelling the same appointment twice.");
        try {
            EMRSystem system = helper();
            try {
                System.out.println("booking appointment...");
                system.scheduleAppointment("P001", "D001", futureDate, "This appointment will be cancelled twice.");
                System.out.println("first cancellation...");
                system.cancelAppointment("A001");
                System.out.println("second cancellation...");
                system.cancelAppointment("A001");
                System.out.println("❌BUG accepted");
            } catch (InvalidDataException e){
                System.out.println("✅Rejected as expected: " + e.getMessage());
                try {
                    if (system.findAppointmentById("A001").getStatus() == AppointmentStatus.CANCELLED){
                        System.out.println("✅Status is still CANCELLED as expected.");
                    } else {
                        System.out.println("❌Status changed unexpectedly: " + system.findAppointmentById("A001").getStatus());
                    }
                } catch (RecordNotFoundException e2){
                    System.out.println("❌Error: no found appointment: " + e2.getMessage());
                }
            } catch (RecordNotFoundException e){
                System.out.println("❌Error; no record found: " + e.getMessage());
            } catch (AppointmentConflictException e){
                System.out.println("❌Error; appointment conflict: " + e.getMessage());
            }
        } catch (InvalidDataException e){
            System.out.println("ERROR; system creation failed: " + e.getMessage());
        }

        System.out.println("---------------------------");
        System.out.println("Test 7b: completing a future appointment.");
        try {
            EMRSystem system = helper();
            try {
                System.out.println("booking appointment...");
                system.scheduleAppointment("P001", "D001", futureDate, "This appointment will be completed instantly.");
                System.out.println("completing appointment...");
                system.completeAppointment("A001");
                System.out.println("❌BUG accepted");
            } catch (InvalidDataException e){
                System.out.println("✅Rejected as expected: " + e.getMessage());
                try {
                    if (system.findAppointmentById("A001").getStatus() == AppointmentStatus.SCHEDULED){
                        System.out.println("✅Status is still SCHEDULED as expected.");
                    } else {
                        System.out.println("❌Status changed unexpectedly: " + system.findAppointmentById("A001").getStatus());
                    }
                } catch (RecordNotFoundException e2){
                    System.out.println("Error: no found appointment: " + e2.getMessage());
                }
            } catch (RecordNotFoundException e){
                System.out.println("❌Error; no record found: " + e.getMessage());
            } catch (AppointmentConflictException e){
                System.out.println("❌Error; appointment conflict: " + e.getMessage());
            }
        } catch (InvalidDataException e){
            System.out.println("ERROR; system creation failed: " + e.getMessage());
        }

        System.out.println("---------------------------");
        System.out.println("Test 8: checking that findDoctorAppointments sorts by time.");
        try {
            EMRSystem system = helper();
            try {
                System.out.println("booking doctor at time + 3 days...");
                system.scheduleAppointment("P001", "D001", futureDate.plusDays(3), "This appointment should be last.");
                System.out.println("booking doctor at time + 1 day...");
                system.scheduleAppointment("P001", "D001", futureDate.plusDays(1), "This appointment should be first.");
                System.out.println("booking doctor at time + 2 days...");
                system.scheduleAppointment("P001", "D001", futureDate.plusDays(2), "This appointment should be second.");
                System.out.println("calling findDoctorAppointments...");
                List<Appointment> doctorAppointments = system.findDoctorAppointments("D001");
                System.out.println("checking order of list...");
                if (doctorAppointments.get(0).getDateTime().isBefore(doctorAppointments.get(1).getDateTime()) && doctorAppointments.get(1).getDateTime().isBefore(doctorAppointments.get(2).getDateTime())){
                    System.out.println("✅Doctor appointments were sorted successfully.");
                } else {
                    System.out.println("❌Doctor appointments were not sorted successfully.");
                }
            } catch (InvalidDataException e){
                System.out.println("❌Error; invalid data: " + e.getMessage());
            } catch (RecordNotFoundException e){
                System.out.println("❌Error; no record found: " + e.getMessage());
            } catch (AppointmentConflictException e){
                System.out.println("❌Error; appointment conflict: " + e.getMessage());
            }
        } catch (InvalidDataException e){
            System.out.println("ERROR; system creation failed: " + e.getMessage());
        }

        System.out.println("---------------------------");
        System.out.println("Test 9: checking that findPatientAppointments returns the right patient's appointments.");
        try {
            EMRSystem system = helper();
            Patient p2 = new Patient("P002", "Bobby", "Green", LocalDate.now().minusYears(46), "8023425590", "Isiah Moon");
            system.addPatient(p2);
            try {
                System.out.println("booking first patient twice...");
                system.scheduleAppointment("P001", "D001", futureDate, "How much wood would a wood chuck chuck if a wood chuck could chuck wood?");
                system.scheduleAppointment("P001", "D002", futureDate.plusDays(6), "Sally sold sea shells by the sea shore.");
                System.out.println("booking second patient...");
                system.scheduleAppointment("P002", "D001", futureDate.plusDays(13), "The quick brown fox jumped over the yellow fence.");
                System.out.println("calling findPatientAppointments with first patient...");
                List<Appointment> patientAppointments = system.findPatientAppointments("P001");
                if (patientAppointments.size() == 2){
                    System.out.println("✅All P001 appointments returned successfully.");
                } else {
                    System.out.println("❌P001 appointments return unsuccessful. Wrong list size.");
                }
                int itemCounter = 0;
                for (Appointment appointment : patientAppointments){
                    if (appointment.getPatient().getId().equals("P001")){
                        itemCounter += 1;
                    }
                }
                if (itemCounter == 2){
                    System.out.println("✅All patientAppointments match P001.");
                } else {
                    System.out.println("❌P001 appointments return unsuccessful. Wrong patient appointments.");
                }
            } catch (InvalidDataException e){
                System.out.println("❌Error; invalid data: " + e.getMessage());
            } catch (RecordNotFoundException e){
                System.out.println("❌Error; no record found: " + e.getMessage());
            } catch (AppointmentConflictException e){
                System.out.println("❌Error; appointment conflict: " + e.getMessage());
            }
        } catch (InvalidDataException e){
            System.out.println("ERROR; system creation failed: " + e.getMessage());
        }

        System.out.println("---------------------------");
        System.out.println("Test 10: testing addMedicalRecord helper.");
        try {
            EMRSystem system = helper();
            System.out.println("adding new medical record...");
            try {
                MedicalRecord addedRecord = system.addMedicalRecord("P001", "D001", "Not a real diagnosis.", "No meaningful notes.", LocalDate.now());
                System.out.println("checking returned medical record...");
                if (addedRecord.getRecordId().equals("R001")){
                    System.out.println("✅Returned record ID is correct.");
                } else {
                    System.out.println("❌Returned record ID is incorrect: " + addedRecord.getRecordId());
                }
                if (system.findPatientById("P001").getMedicalHistory().size() == 1){
                    System.out.println("✅Record successfully added to P001 medical history.");
                } else {
                    System.out.println("❌Record not added to P001 medical history.");
                }
                if (system.formatId("records").equals("R002")){
                    System.out.println("✅Next record ID updated successfully.");
                } else {
                    System.out.println("❌Next record ID did not update: " + system.formatId("records"));
                }
            } catch (InvalidDataException e){
                System.out.println("❌Error; invalid data: " + e.getMessage());
            } catch (RecordNotFoundException e){
                System.out.println("❌Error; no record found: " + e.getMessage());
            }
        } catch (InvalidDataException e){
            System.out.println("ERROR; system creation failed: " + e.getMessage());
        }
    }
}
