package aljafemr;

// Class Imports
import aljafemr.application.EMRSystem;
import aljafemr.exception.InvalidDataException;
import aljafemr.exception.RecordNotFoundException;
import aljafemr.model.Patient;
import aljafemr.model.Doctor;

// Util Imports
import java.time.LocalDate;

public class Chunk5Tests {
    public static void main(String[] args){
        System.out.println("Chunk Five Unit Tests");
        System.out.println("---------------------------");
        try {
            System.out.println("Testing formatId() helper method.");
            System.out.println("TEST: new system should return P001.");
            System.out.println("creating new system...");
            EMRSystem system1 = new EMRSystem();
            if (system1.formatId("Patients").equals("P001")){
                System.out.println("New system ID: " + system1.formatId("Patients") + " ✅");
            } else {
                System.out.println("❌BUG: new system ID is " + system1.formatId("Patients"));
            }
            System.out.println("TEST: calling formatId twice returns the same ID.");
            System.out.println("calling formatId again...");
            if (system1.formatId("Patients").equals("P001")){
                System.out.println("System ID: " + system1.formatId("Patients") + " ✅");
            } else {
                System.out.println("❌BUG: new system ID is " + system1.formatId("Patients"));
            }
            System.out.println("TEST: unknown formatID type, null, and blank values are rejected.");
            try {
                System.out.println("formatting patient ID with unknown type...");
                system1.formatId("patient");
                System.out.println("❌BUG accepted.");
            } catch (InvalidDataException e){
                System.out.println("✅Rejected as expected: " + e.getMessage());
            }
            try {
                System.out.println("formatting patient ID with null...");
                system1.formatId(null);
                System.out.println("❌BUG accepted.");
            } catch (InvalidDataException e){
                System.out.println("✅Rejected as expected: " + e.getMessage());
            }
            try {
                System.out.println("formatting patient ID with blank value...");
                system1.formatId(" ");
                System.out.println("❌BUG accepted.");
            } catch (InvalidDataException e){
                System.out.println("✅Rejected as expected: " + e.getMessage());
            }
            System.out.println("---------------------------");
            System.out.println("Testing addPatient public method.");
            try {
                System.out.println("TEST: patient add appears in list, and nextId moves.");
                System.out.println("adding new patient to list...");
                Patient p1 = new Patient("P001", "John", "Doe", LocalDate.now().minusYears(10), "8021238790", "Bob Doe");
                system1.addPatient(p1);
                System.out.println("checking if patient appears in listPatients...");
                if (system1.listPatients().size() == 1){
                    System.out.println("✅confirmed, patient appears in list.");
                } else {
                    System.out.println("❌BUG: patient does not appear in list.");
                }
                System.out.println("checking patient next ID...");
                if (system1.formatId("patients").equals("P002")){
                    System.out.println("✅next ID moved successfully.");
                } else {
                    System.out.println("❌BUG: next ID did not update. next ID: " + system1.formatId("patients"));
                }
                System.out.println("TEST: null patient add is rejected, and next ID is unchanged.");
                try {
                    System.out.println("adding null patient...");
                    system1.addPatient(null);
                    System.out.println("❌BUG accepted.");
                } catch (InvalidDataException e){
                    System.out.println("✅Rejected as expected: " + e.getMessage());
                    if (system1.formatId("patients").equals("P002")){
                        System.out.println("✅next ID is unchanged.");
                    } else {
                        System.out.println("❌BUG: next ID moved unexpectedly. next ID: " + system1.formatId("patients"));
                    }
                }
                System.out.println("TEST: duplicate ID is rejected, and both list size and next ID are unchanged.");
                try {
                    Patient p2 = new Patient("P001", "Tony", "Doe", LocalDate.now().minusYears(10), "8023358670", "Mary Jane");
                    System.out.println("adding duplicate patient...");
                    system1.addPatient(p2);
                    System.out.println("❌BUG accepted.");
                } catch (InvalidDataException e){
                    System.out.println("✅Rejected as expected; duplicate ID: " + e.getMessage());
                    if (system1.listPatients().size() == 1){
                        System.out.println("✅list size is unchanged.");
                    } else {
                        System.out.println("❌BUG: list size changed unexpectedly. List size is " + system1.listPatients().size());
                    }
                    if (system1.formatId("patients").equals("P002")){
                        System.out.println("✅next ID is unchanged");
                    } else {
                        System.out.println("❌BUG: next ID moved unexpectedly. next ID: " + system1.formatId("patients"));
                    }
                }
                System.out.println("TEST: adding P005 to a new system makes the next ID P006.");
                try {
                    System.out.println("creating new system...");
                    EMRSystem system2 = new EMRSystem();
                    Patient p3 = new Patient("P005", "Mark", "Rubin", LocalDate.now().minusYears(10), "8023337891", "Mary Jane");
                    System.out.println("adding patient with ID P005...");
                    system2.addPatient(p3);
                    System.out.println("checking next ID...");
                    if (system2.formatId("patients").equals("P006")){
                        System.out.println("✅next ID is P006.");
                    } else {
                        System.out.println("❌next ID moved incorrectly. next ID: " + system2.formatId("patients"));
                    }
                } catch (InvalidDataException e){
                    System.out.println("❌Error: " + e.getMessage());
                }
            } catch (InvalidDataException e){
                System.out.println("❌Error: " + e.getMessage());
            }
            System.out.println("---------------------------");
            System.out.println("Testing findPatientById public method.");
            try {
                System.out.println("TEST: a known ID returns the right patient.");
                System.out.println("creating patient with ID P013...");
                Patient p4 = new Patient("P013", "John", "Hulio", LocalDate.now().minusYears(10), "8023337891", "Spider Man");
                System.out.println("adding patient to list...");
                system1.addPatient(p4);
                System.out.println("calling findPatientById with P013...");
                if (system1.findPatientById("P013").equals(p4)){
                    System.out.println("✅correct patient returned.");
                } else {
                    System.out.println("❌BUG: wrong patient returned.");
                }
                try {
                    System.out.println("TEST: an unknown ID throws RecordNotFoundException.");
                    System.out.println("calling findPatientById with P020...");
                    system1.findPatientById("P020");
                    System.out.println("❌BUG accepted.");
                } catch (RecordNotFoundException e){
                    System.out.println("✅Rejected as expected: " + e.getMessage());
                }
                System.out.println("TEST: null or blank ID is rejected.");
                try {
                    System.out.println("calling findPatientById with null value...");
                    system1.findPatientById(null);
                    System.out.println("❌BUG accepted.");
                } catch (InvalidDataException e){
                    System.out.println("✅Rejected as expected: " + e.getMessage());
                }
                try {
                    System.out.println("calling findPatientById with blank value...");
                    system1.findPatientById(" ");
                    System.out.println("❌BUG accepted.");
                } catch (InvalidDataException e){
                    System.out.println("✅Rejected as expected: " + e.getMessage());
                }
                System.out.println("TEST: searching past the first patient.");
                System.out.println("creating 3 patients...");
                Patient p7 = new Patient("P007", "John", "Hulio", LocalDate.now().minusYears(10), "8023337891", "Spider Man");
                Patient p8 = new Patient("P008", "John", "Hulio", LocalDate.now().minusYears(10), "8023337891", "Spider Man");
                Patient p9 = new Patient("P009", "John", "Hulio", LocalDate.now().minusYears(10), "8023337891", "Spider Man");
                System.out.println("adding patients to list...");
                system1.addPatient(p7);
                system1.addPatient(p8);
                system1.addPatient(p9);
                System.out.println("searching for third patient...");
                if (system1.findPatientById("P009").equals(p9)){
                    System.out.println("✅correct patient found.");
                } else {
                    System.out.println("❌BUG: wrong patient found.");
                }
            } catch (InvalidDataException e){
                System.out.println("❌Error: Invalid data" + e.getMessage());
            } catch (RecordNotFoundException e){
                System.out.println("❌Error: " + e.getMessage());
            }
            System.out.println("---------------------------");
            System.out.println("Testing listPatients() public method.");
            System.out.println("TEST: a new system returns an empty list.");
            System.out.println("creating new system...");
            EMRSystem systemA = new EMRSystem();
            System.out.println("calling listPatients...");
            if (systemA.listPatients().isEmpty()){
                System.out.println("✅patients list is empty.");
            } else {
                System.out.println("❌patients list is not empty. Size: " + systemA.listPatients().size());
            }
            System.out.println("TEST: adding to returned list should leave original list size unchanged.");
            Patient p7 = new Patient("P007", "John", "Hulio", LocalDate.now().minusYears(10), "8023337891", "Spider Man");
            System.out.println("adding to returned list...");
            systemA.listPatients().add(p7);
            System.out.println("checking original list size...");
            if (systemA.listPatients().isEmpty()){
                System.out.println("✅original list is empty.");
            } else {
                System.out.println("❌original list is not empty. Size: " + systemA.listPatients().size());
            }
            System.out.println("---------------------------");
            System.out.println("Testing license uniqueness in doctor operations.");
            Doctor d1 = new Doctor("D001", "Tony", "Scherzinger", LocalDate.now().minusYears(20), "Primary Care", "12-38577");
            Doctor d2 = new Doctor("D002", "Ball", "Maida", LocalDate.now().minusYears(20), "Pediatrics", "12-38577");
            systemA.addDoctor(d1);
            try {
                System.out.println("TEST: duplicate license, different ID is rejected.");
                System.out.println("adding doctors to list...");
                systemA.addDoctor(d2);
                System.out.println("❌BUG accepted.");
            } catch (InvalidDataException e){
                System.out.println("✅Rejected as expected: " + e.getMessage());
                if (systemA.formatId("doctors").equals("D002")){
                    System.out.println("✅Next ID is unchanged.");
                } else {
                    System.out.println("❌BUG: list size changed unexpectedly");
                }
                if (systemA.listDoctors().size() == 1){
                    System.out.println("✅List size is unchanged.");
                } else {
                    System.out.println("❌BUG: next ID changed unexpectedly");
                }
            }
            try {
                System.out.println("TEST: different license is accepted");
                System.out.println("creating doctor with different license...");
                Doctor d3 = new Doctor("D003", "Julia", "Travez", LocalDate.now().minusYears(20), "Neurology", "13-36777");
                System.out.println("adding doctor to list...");
                systemA.addDoctor(d3);
                if (systemA.listDoctors().size() == 2){
                    System.out.println("✅Doctor added successfully.");
                } else {
                    System.out.println("❌BUG: Doctor was not added.");
                }
            } catch (InvalidDataException e){
                System.out.println("❌Rejected unexpectedly: " + e.getMessage());
            }
            try {
                System.out.println("TEST: duplicate ID and duplicate license. ID check should come first.");
                System.out.println("creating doctor with duplicate ID and license...");
                Doctor d4 = new Doctor("D001", "Julia", "Travez", LocalDate.now().minusYears(20), "Neurology", "12-38577");
                System.out.println("adding doctor to list...");
                systemA.addDoctor(d4);
                System.out.println("❌BUG accepted.");
            } catch (InvalidDataException e){
                if (e.getMessage().contains("duplicate ID")){
                    System.out.println("✅Rejected as expected, ID check comes first.");
                } else {
                    System.out.println("❌BUG: ID check skipped: " + e.getMessage());
                }
            }
            System.out.println("---------------------------");
            System.out.println("Testing that the next ID counters are separate.");
            try {
                System.out.println("TEST: adding patient doesn't change next doctor ID, and vice versa.");
                System.out.println("creating new system...");
                EMRSystem systemB = new EMRSystem();
                System.out.println("creating patient and doctor...");
                Patient pB = new Patient("P001", "John", "Doe", LocalDate.now().minusYears(10), "8021238790", "Bob Doe");
                Doctor dB = new Doctor("D001", "Julia", "Travez", LocalDate.now().minusYears(20), "Neurology", "12-38577");
                System.out.println("adding patient...");
                systemB.addPatient(pB);
                if (systemB.formatId("DOCTORS").equals("D001")){
                    System.out.println("✅Doctor ID is unchanged.");
                } else {
                    System.out.println("❌BUG: doctor ID changed.");
                }
                System.out.println("adding doctor...");
                systemB.addDoctor(dB);
                if (systemB.formatId("PATIENTS").equals("P002")){
                    System.out.println("✅Patient ID is unchanged.");
                } else {
                    System.out.println("❌BUG: patient ID changed.");
                }
                System.out.println("TEST: P001 and D001 can exist together.");
                if (systemB.listPatients().size() == 1 && systemB.listDoctors().size() == 1){
                    System.out.println("✅P001 and D001 exist simultaneously.");
                } else {
                    System.out.println("❌BUG: correlation between P001 and D001.");
                }
            } catch (InvalidDataException e){
                System.out.println("❌Error: " + e.getMessage());
            }
        } catch (InvalidDataException e){
            System.out.println("❌System Error: " + e.getMessage());
        }
        System.out.println("---------------------------");
        System.out.println("Testing addDoctor public method.");
        EMRSystem systemD = new EMRSystem();
        try {
            System.out.println("TEST: valid addDoctor.");
            Doctor doctor1 = new Doctor("D001", "Julia", "Travez", LocalDate.now().minusYears(20), "Neurology", "12-38577");
            System.out.println("adding doctor to list...");
            systemD.addDoctor(doctor1);
            if (systemD.listDoctors().size() == 1){
                System.out.println("✅Doctor added to list.");
            } else {
                System.out.println("❌BUG: doctor add failed.");
            }
            if (systemD.formatId("doctors").equals("D002")){
                System.out.println("✅Next ID updated correctly.");
            } else {
                System.out.println("❌BUG: next ID did not update correctly.");
            }
        } catch (InvalidDataException e){
            System.out.println("❌Error: failed to add doctor: " + e.getMessage());
        }
        System.out.println("---------------------------");
        System.out.println("Testing findDoctorById public method.");
        try {
            EMRSystem systemD3 = new EMRSystem();
            System.out.println("TEST: known ID return the right doctor");
            Doctor dx1 = new Doctor("D001", "Julia", "Travez", LocalDate.now().minusYears(20), "Neurology", "12-38577");
            Doctor dx2 = new Doctor("D002", "Marco", "Rubio", LocalDate.now().minusYears(20), "Pediatrics", "12-99890");
            Doctor dx3 = new Doctor("D003", "Karim", "Benzema", LocalDate.now().minusYears(20), "Adult Care", "12-90883");
            System.out.println("adding doctors to the list...");
            systemD3.addDoctor(dx1);
            systemD3.addDoctor(dx2);
            systemD3.addDoctor(dx3);
            System.out.println("calling findDoctorById...");
            if (systemD3.findDoctorById("D003").equals(dx3)){
                System.out.println("✅Correct doctor found.");
            } else {
                System.out.println("❌Incorrect doctor found.");
            }
        } catch (InvalidDataException e){
            System.out.println("❌Error: setup failed: " + e.getMessage());
        } catch (RecordNotFoundException e) {
            System.out.println("❌Error: Doctor with ID D003 not found.");
        }
        System.out.println("---------------------------");
        System.out.println("Testing listDoctors public method.");
        try {
            System.out.println("TEST: modifying returned list copy leaves the original unchanged.");
            System.out.println("creating new system...");
            EMRSystem systemD4 = new EMRSystem();
            Doctor dx1 = new Doctor("D001", "Julia", "Travez", LocalDate.now().minusYears(20), "Neurology", "12-38577");
            Doctor dx2 = new Doctor("D002", "Marco", "Rubio", LocalDate.now().minusYears(20), "Pediatrics", "12-99890");
            Doctor dx3 = new Doctor("D003", "Karim", "Benzema", LocalDate.now().minusYears(20), "Adult Care", "12-90883");
            System.out.println("adding doctors...");
            systemD4.addDoctor(dx1);
            System.out.println("original list size: " + systemD4.listDoctors().size());
            System.out.println("adding doctor to returned list...");
            systemD4.listDoctors().add(dx2);
            System.out.println("checking size of original list...");
            if (systemD4.listDoctors().size() == 1){
                System.out.println("✅Original list is unchanged");
            } else {
                System.out.println("❌BUG: original list changed. Size: " + systemD4.listDoctors().size());
            }
        } catch (InvalidDataException e){
            System.out.println("❌Error; original list changed: " + e.getMessage());
        }
    }
}
