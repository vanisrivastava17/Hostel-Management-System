# Hostel Management System

## Overview

The Hostel Management System is a Java-based application designed to manage student information in a hostel environment. It provides a graphical user interface (GUI) for performing various operations such as adding, updating, deleting, and viewing student records. The system is built using Java Swing for the UI components and follows object-oriented programming principles.

## Features

### Core Functionality
- **Student Management**: Add, update, delete, and view student details including name and room number.
- **User Authentication**: Login interface to access the system.
- **Dashboard**: Central hub for navigating different functionalities.
- **Data Persistence**: (Note: Current implementation uses in-memory storage; database integration can be added for persistence)

### User Interface
- **Login Screen**: Secure entry point with gradient background design.
- **Dashboard**: Intuitive navigation panel.
- **Student Operations Panels**:
  - Add Student: Form to input new student information.
  - Update Student: Modify existing student details.
  - Delete Student: Remove student records.
  - View Students: Display all student information in a tabular format.

### Technical Features
- **Object-Oriented Design**: Utilizes inheritance (Student extends Person).
- **Modular Architecture**: Separate classes for different UI components and business logic.
- **Swing GUI**: Modern-looking interface with custom styling.

## Project Structure

```
src/
├── main/
│   └── java/
│       └── hostel/
│           ├── Person.java              # Base class for person entities
│           ├── Student.java             # Student class extending Person
│           ├── MainTest.java            # Main class for testing basic functionality
│           ├── LoginUI.java             # Login screen GUI
│           ├── DashboardUI.java         # Main dashboard GUI
│           ├── AddStudent.java          # Business logic for adding students
│           ├── AddStudentPanel.java     # GUI panel for adding students
│           ├── UpdateStudent.java       # Business logic for updating students
│           ├── DeleteStudent.java       # Business logic for deleting students
│           ├── DeleteStudentPanel.java  # GUI panel for deleting students
│           ├── ViewStudents.java        # Business logic for viewing students
│           └── ViewStudentsPanel.java   # GUI panel for viewing students
└── test/
    └── java/
        └── TestDB.java                  # Database testing class
```

## Classes Description

### Core Classes
- **Person**: Abstract base class containing common attributes like name.
- **Student**: Extends Person, adds room number and display functionality.

### UI Classes
- **LoginUI**: Entry point with username/password fields and login button.
- **DashboardUI**: Main navigation screen with buttons for different operations.
- **AddStudentPanel**: Form with text fields for student name and room number.
- **UpdateStudentPanel**: Similar to add, but for modifying existing records.
- **DeleteStudentPanel**: Interface to select and delete student records.
- **ViewStudentsPanel**: Table displaying all student information.

### Business Logic Classes
- **AddStudent**: Handles the logic for adding new students.
- **UpdateStudent**: Manages updating student information.
- **DeleteStudent**: Processes student deletion.
- **ViewStudents**: Retrieves and prepares student data for display.

## How to Run

### Prerequisites
- Java Development Kit (JDK) 8 or higher
- Java Runtime Environment (JRE)

### Compilation and Execution
1. Clone the repository:
   ```
   git clone https://github.com/vanisrivastava17/Hostel-Management-System.git
   cd Hostel-Management-System
   ```

2. Compile the project:
   ```
   javac -d out/production/HostelManagementSystem src/main/java/hostel/*.java
   ```

3. Run the application:
   - For GUI: `java -cp out/production/HostelManagementSystem hostel.LoginUI`
   - For console test: `java -cp out/production/HostelManagementSystem hostel.MainTest`

### Using IDE
- Import the project into IntelliJ IDEA or Eclipse.
- Run `LoginUI.java` as the main class to start the GUI application.
- Run `MainTest.java` for a simple console demonstration.

## Usage

1. **Login**: Start the application by running LoginUI. Enter credentials (default: admin/admin).
2. **Dashboard**: After login, access the dashboard to choose operations.
3. **Add Student**: Enter student name and room number, then save.
4. **View Students**: See all students in a table format.
5. **Update/Delete**: Select a student and perform the desired action.

## Future Enhancements

- Database integration (MySQL, PostgreSQL) for persistent storage.
- User role management (Admin, Staff, Student).
- Room allocation and management.
- Fee management system.
- Reporting and analytics.
- Multi-language support.
- Mobile application companion.

## Technologies Used

- **Language**: Java
- **GUI Framework**: Java Swing
- **Build Tool**: Manual compilation (can be upgraded to Maven/Gradle)
- **Version Control**: Git

## Contributing

1. Fork the repository.
2. Create a feature branch: `git checkout -b feature-name`
3. Commit changes: `git commit -am 'Add feature'`
4. Push to branch: `git push origin feature-name`
5. Submit a pull request.

## License

This project is open-source. Feel free to use and modify as needed.

## Contact

For questions or suggestions, please open an issue on GitHub.