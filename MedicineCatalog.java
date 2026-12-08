package project;




import java.util.ArrayList;
import java.util.List;

public class MedicineCatalog {
    private List<Medicine> medicines;

    public MedicineCatalog() {
        medicines = new ArrayList<>();
        medicines.add(new Medicine("Paracetamol", "500mg", "5 days", "After Meal", "Take with water",3));
        medicines.add(new Medicine("Azithromycin", "250mg", "3 days", "Before Breakfast", "Do not take with dairy",1));
        medicines.add(new Medicine("Omeprazole", "20mg", "7 days", "Before Dinner", "Do not crush tablet",1));
    }

    public void showAllMedicines() {
        System.out.println("\nAvailable Medicines:");
        for (int i = 0; i < medicines.size(); i++) {
            System.out.println((i + 1) + ". " + medicines.get(i));
        }
        System.out.println();
    }

    public Medicine getMedicineByIndex(int index) {
        if (index >= 0 && index < medicines.size()) {
            return medicines.get(index);
        }
        return null;
    }
}

