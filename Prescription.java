package project;

import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class Prescription implements Printable {
    private Patient patient;
    private Doctor doctor;
    private List<Medicine> medicines;
    private String dateTime;
    private String prescriptionId;

    public Prescription(Patient patient, Doctor doctor, List<Medicine> medicines, String dateTime, String prescriptionId) {
        this.patient = patient;
        this.doctor = doctor;
        this.medicines = medicines;
        this.dateTime = dateTime;
        this.prescriptionId = prescriptionId;
    }

    @Override
    public void printDetails() {
        System.out.println("===============================================");
        System.out.println("          💻 Digital Prescription Creation");
        System.out.println("===============================================");
        System.out.println("               XYZ Hospital Ltd.");
        System.out.println("        Address: 123, Health St, Dhaka");
        System.out.println("        Phone: 0123456789");
        System.out.println("-----------------------------------------------");
        System.out.println("Date & Time: " + dateTime);
        System.out.println("Prescription ID: " + prescriptionId);
        System.out.println("===============================================");
        System.out.println("Patient Details:");
        patient.printDetails();
        System.out.println("-----------------------------------------------");
        System.out.println("Doctor Details:");
        System.out.println("-----------------------------------------------");
        System.out.println("Name        : Dr. " + doctor.getName());
        System.out.println("ID          : " + doctor.getId());
        System.out.println("Specialty   : " + doctor.getSpecialty());
        System.out.println("License No. : " + doctor.getLicenseNo());
        System.out.println("-----------------------------------------------");
        System.out.println("Prescribed Medicines:");
        System.out.println("-----------------------------------------------");
        for (int i = 0; i < medicines.size(); i++) {
            medicines.get(i).printDetails();
        }
        System.out.println("-----------------------------------------------");
        System.out.println("Signature: Dr. " + doctor.getName());
        System.out.println("\nThank you for trusting us. Get well soon!");
        System.out.println("===============================================\n");
    }

    public void saveToFile() {
        try {
            String filename = "prescription_" + prescriptionId + ".txt";
            FileWriter writer = new FileWriter(filename);

            writer.write("===============================================\n");
            writer.write("          💻 Digital Prescription Creation\n");
            writer.write("===============================================\n");
            writer.write("               XYZ Hospital Ltd.\n");
            writer.write("        Address: 123, Health St, Dhaka\n");
            writer.write("        Phone: 0123456789\n");
            writer.write("-----------------------------------------------\n");
            writer.write("Date & Time: " + dateTime + "\n");
            writer.write("Prescription ID: " + prescriptionId + "\n");
            writer.write("===============================================\n");
            writer.write("Patient Details:\n");
            writer.write("-----------------------------------------------\n");
            writer.write("Name    : " + patient.getName() + "\n");
            writer.write("Age     : " + patient.getAge() + "\n");
            writer.write("Gender  : " + patient.getGender() + "\n");
            writer.write("Symptoms:\n");

            List<String> symptoms = patient.getSymptoms();
            for (int i = 0; i < symptoms.size(); i++) {
                writer.write("  - " + symptoms.get(i) + "\n");
            }

            writer.write("-----------------------------------------------\n");
            writer.write("Doctor Details:\n");
            writer.write("-----------------------------------------------\n");
            writer.write("Name        : Dr. " + doctor.getName() + "\n");
            writer.write("ID          : " + doctor.getId() + "\n");
            writer.write("Specialty   : " + doctor.getSpecialty() + "\n");
            writer.write("License No. : " + doctor.getLicenseNo() + "\n");
            writer.write("-----------------------------------------------\n");
            writer.write("Prescribed Medicines:\n");
            writer.write("-----------------------------------------------\n");

            for (int i = 0; i < medicines.size(); i++) {
                Medicine med = medicines.get(i);
                writer.write("Name       : " + med.getName() + "\n");
                writer.write("Dosage     : " + med.getDosage() + "\n");
                writer.write("Duration   : " + med.getDuration() + "\n");
                writer.write("Timing     : " + med.getTiming() + "\n");
                writer.write("Instruction: " + med.getInstruction() + "\n");
                writer.write("-----------------------------------------------\n");
            }

            writer.write("Signature: Dr. " + doctor.getName() + "\n\n");
            writer.write("Thank you for trusting us. Get well soon!\n");
            writer.write("===============================================\n");

            writer.close();
            System.out.println("✅ Prescription saved to file: " + filename);
        } catch (IOException e) {
            System.out.println("❌ Error saving prescription: " + e.getMessage());
        }
    }
}
