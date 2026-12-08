package project;



public class Doctor extends User implements Printable {
    private String specialty;
    private String licenseNo;

    public Doctor(String name, String id, String specialty, String licenseNo) {
        super(name, id);
        this.specialty = specialty;
        this.licenseNo = licenseNo;
    }

    public String getSpecialty() {
        return specialty;
    }

    public String getLicenseNo() {
        return licenseNo;
    }

    @Override
    public void printDetails() {
        System.out.println("Doctor Name: " + name);
        System.out.println("ID: " + id);
        System.out.println("Specialty: " + specialty);
        System.out.println("License No.: " + licenseNo);
    }

    @Override
    public void showUserType() {
        System.out.println("User Type: Doctor");
    }
}


