package project;


import java.util.List;

public class Patient implements Printable {
	private String name;
	private int age;
    private String gender;
    private List<String> symptoms;

    public Patient(String name, int age, String gender, List<String> symptoms) {
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.symptoms = symptoms;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getGender() {
        return gender;
    }

    public List<String> getSymptoms() {
        return symptoms;
    }

    @Override
    public void printDetails() {
        System.out.println("-----------------------------------------------");
        System.out.println("Name    : " + name);
        System.out.println("Age     : " + age);
        System.out.println("Gender  : " + gender);
        System.out.println("Symptoms:");
        for (String s : symptoms) {
            System.out.println("  - " + s);
        }
    }
}


