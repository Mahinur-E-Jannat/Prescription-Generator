# Digital Prescription Generator (Java)

A console-based Java application that collects patient and doctor details, allows users to select medicines from a built-in demonstration catalog, and generates a formatted digital prescription. The generated prescription is displayed in the console and saved as a text file.

> **Educational Use Only:** This project is an academic programming demonstration, not a clinically validated prescribing system. The medicine catalog contains sample data only. It must not be used for medical diagnosis, treatment, or real-world prescribing decisions.

## Key Features

- **Patient Information Management:** Collects patient name, age, gender, and symptoms.
- **Doctor Information Management:** Collects doctor name, ID, specialty, and license number.
- **Medicine Selection:** Provides a built-in catalog of sample medicines.
- **Prescription Customization:** Allows users to enter medicine timing, instructions, and frequency.
- **Automatic Prescription ID:** Generates a unique-format prescription identifier.
- **Date and Time Tracking:** Records the current date and time.
- **Prescription Generation:** Displays a formatted prescription in the console.
- **File Handling:** Saves the generated prescription as a `.txt` file.
- **Multiple Prescription Support:** Allows users to generate multiple prescriptions during one session.

## Application Workflow

1. Enter patient information and symptoms.
2. Enter doctor information.
3. View the available medicine catalog.
4. Select one or more medicines.
5. Provide timing, instructions, and frequency for each selected medicine.
6. Generate and display the prescription.
7. Save the prescription as a text file.

## Object-Oriented Programming Concepts

This project demonstrates fundamental Java OOP concepts:

- **Abstraction:** Uses an abstract `User` class to define common user properties and behavior.
- **Inheritance:** The `Doctor` class inherits from the abstract `User` class.
- **Encapsulation:** Uses private fields, constructors, getters, and setters to manage object data.
- **Interfaces:** Implements the `Printable` interface to define a common `printDetails()` method.
- **Polymorphism:** Uses interface-based method implementations across different classes.
- **Collections:** Uses Java `List` and `ArrayList` to manage symptoms and selected medicines.

## Technologies Used

- Java 21
- Java Standard Library
- Object-Oriented Programming (OOP)
- Java Collections Framework
- Java Date and Time API
- File Handling
- Eclipse IDE

## Project Structure

```text
Prescription-Generator/
│
├── README.md
├── .gitignore
├── .classpath
├── .project
├── module-info.java
│
├── DateTimeUtil.java
├── Doctor.java
├── Medicine.java
├── MedicineCatalog.java
├── Patient.java
├── Prescription.java
├── PrescriptionGeneratorApp.java
├── Printable.java
└── User.java
```

## How to Run the Project

### Prerequisites

- JDK 21 or later
- Eclipse IDE or a terminal/command prompt

### Run Using Command Line

**1. Clone the repository**

```bash
git clone https://github.com/Mahinur-E-Jannat/Prescription-Generator.git
```

**2. Open the project directory**

```bash
cd Prescription-Generator
```

**3. Compile the Java files**

```bash
javac -d out module-info.java *.java
```

**4. Run the application**

```bash
java --module-path out -m PrescriptionGenerator/project.PrescriptionGeneratorApp
```

Follow the instructions displayed in the terminal to generate a prescription.

### Run Using Eclipse IDE

1. Open Eclipse IDE.
2. Select **File → Import → General → Existing Projects into Workspace**.
3. Browse to the extracted project directory.
4. Finish the import.
5. Open `PrescriptionGeneratorApp.java`.
6. Select **Run As → Java Application**.

Note: The included Eclipse classpath expects a `src` source folder. If your files remain in the repository root, adjust the Eclipse source-folder configuration or organize the files under `src` before importing.

## Project Limitations

- This is a command-line application without a graphical user interface.
- Medicine information is stored in a predefined demonstration catalog.
- There is no database integration or persistent patient management system.
- Doctor identity and license information are entered manually and are not verified.
- Input validation is limited.
- Generated prescriptions are saved locally as text files.
- Medicine frequency is displayed in the console but is not currently included in the saved text file.

## Future Improvements

- Develop a graphical user interface.
- Integrate a database for structured data storage.
- Improve input validation and exception handling.
- Include all medicine details in generated text files.
- Add secure authentication and access control.
- Implement automated unit and integration testing.

## Author

**Mahinur E Jannat**

GitHub: [Mahinur-E-Jannat](https://github.com/Mahinur-E-Jannat)

---

*An academic Java project demonstrating object-oriented programming, collections, date/time handling, and file operations.*
