package project;


import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class PrescriptionGeneratorApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        MedicineCatalog catalog = new MedicineCatalog();

        while (true) {

            System.out.print("Enter patient name: ");
            String pname = sc.nextLine();

            System.out.print("Enter age: ");
            int age = sc.nextInt();
            sc.nextLine();  

            System.out.print("Enter gender: ");
            String gender = sc.nextLine();

            System.out.print("Enter symptoms (comma separated): ");
            String symptomLine = sc.nextLine();
            List<String> symptoms = new ArrayList<>();
            for (String s : symptomLine.split(",")) {
                if (!s.trim().isEmpty()) {
                    symptoms.add(s.trim());
                }
            }
            Patient patient = new Patient(pname, age, gender, symptoms);

            System.out.print("Enter doctor name: ");
            String dname = sc.nextLine();

            System.out.print("Enter doctor ID: ");
            String did = sc.nextLine();

            System.out.print("Enter specialty: ");
            String specialty = sc.nextLine();

            System.out.print("Enter license number: ");
            String license = sc.nextLine();

            Doctor doctor = new Doctor(dname, did, specialty, license);

            catalog.showAllMedicines();

            List<Medicine> selectedMedicines = new ArrayList<>();
            System.out.println("Enter medicine numbers (0 to finish):");
            while (true) {
                int choice = sc.nextInt();
                sc.nextLine(); 
                if (choice == 0) break;
                Medicine med = catalog.getMedicineByIndex(choice - 1);
                if (med != null) {
                    if (!selectedMedicines.contains(med)) {
                        selectedMedicines.add(med);
                        System.out.println(med.getName() + " added.");
                    } else {
                        System.out.println("This medicine is already selected.");
                    }
                } else {
                    System.out.println("Invalid selection. Try again.");
                }
            }

            for (Medicine m : selectedMedicines) {
                System.out.print("Enter timing for " + m.getName() + ": ");
                String timing = sc.nextLine();
                m.setTiming(timing);

                System.out.print("Enter instruction for " + m.getName() + ": ");
                String instruction = sc.nextLine();
                m.setInstruction(instruction);
                
                System.out.print("Enter frequency (times/day) for " + m.getName() + ": ");
                int freq = sc.nextInt();
                sc.nextLine();  
                m.setFrequency(freq);

            }

            String prescriptionId = "P-" + String.format("%05d", new Random().nextInt(99999));
            String dateTime = DateTimeUtil.getCurrentDateTime();

            Prescription prescription = new Prescription(patient, doctor, selectedMedicines, dateTime, prescriptionId);

            // ✅ Show in console
            prescription.printDetails();

            // ✅ Save to file
            prescription.saveToFile();

            System.out.print("Do you want to create another prescription? (yes/no): ");
            String again = sc.nextLine();
            if (!again.equalsIgnoreCase("yes")) {
                System.out.println("Thank you. Exiting system.");
                break;
            }
        }

        sc.close();
    }
}
