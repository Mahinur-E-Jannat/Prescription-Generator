# Java Digital Prescription Generator

A console-based Java application that collects patient and doctor details, lets a user select medicines from a small built-in sample catalog, and generates a formatted digital prescription. The application prints the prescription in the console and saves a text-file copy.

> **Educational-project notice:** This is an academic programming demonstration, not a clinically validated prescribing system. The built-in medicine catalog contains demonstration entries only. Do not use the program to diagnose, prescribe, or make treatment decisions.

## Features

- Collects patient details and symptoms
- Collects doctor details, specialty, and license number
- Displays a built-in sample medicine catalog
- Allows the user to select medicines and enter timing, instructions, and frequency
- Generates a prescription ID and timestamp
- Prints the formatted prescription in the console
- Saves a text file named `prescription_<ID>.txt`
- Uses Java classes, inheritance, abstraction, interfaces, encapsulation, collections, date/time utilities, and file I/O

## Technologies

- Java 21 or later
- Java Standard Library
- Eclipse project structure

## Project Structure

```text
Prescription-Generator/
├── .classpath
├── .project
├── .gitignore
├── README.md
├── .settings/
│   └── org.eclipse.jdt.core.prefs
└── src/
    ├── module-info.java
    └── project/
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

## Run with the command line

Install JDK 21 or later and open a terminal in the project root.

### Compile

```bash
javac -d out src/module-info.java src/project/*.java
```

### Run

```bash
java --module-path out -m PrescriptionGenerator/project.PrescriptionGeneratorApp
```

Follow the prompts to enter the patient and doctor details, choose medicines, and provide medicine instructions. The generated prescription text file is written to the program's current working directory.

## Run in Eclipse

1. Extract or clone this repository.
2. Open Eclipse.
3. Select **File → Import → General → Existing Projects into Workspace**.
4. Choose the extracted `Prescription-Generator` folder.
5. Finish the import.
6. Open `src/project/PrescriptionGeneratorApp.java` and run it as a Java application.

## Notes and limitations

- This version is a command-line application; it does not include a graphical user interface, web interface, or database.
- The medicine catalog is hard-coded demonstration data.
- Generated prescription files may contain personal and health-related information. Keep those files private and do not commit real patient records.
- The current implementation is intended for learning Java and object-oriented programming concepts, not real-world clinical use.

## Author

Mahinur E Jannat
