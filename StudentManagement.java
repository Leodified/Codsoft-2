import java.io.*;
import java.util.*;

// Student Class
class Student {
    String name;
    int rollNo;
    String grade;

    public Student(String name, int rollNo, String grade) {
        this.name = name;
        this.rollNo = rollNo;
        this.grade = grade;
    }

    @Override
    public String toString() {
        return rollNo + "," + name + "," + grade;
    }
}

// Student Management System Class
class StudentManagementSystem {

    ArrayList<Student> students = new ArrayList<>();
    Scanner sc = new Scanner(System.in);

    // Add Student
    public void addStudent() {

        System.out.print("Enter Roll Number: ");
        int roll = sc.nextInt();
        sc.nextLine();

        if (searchStudentObject(roll) != null) {
            System.out.println("Student with this Roll Number already exists!");
            return;
        }

        System.out.print("Enter Name: ");
        String name = sc.nextLine().trim();

        if (name.isEmpty()) {
            System.out.println("Name cannot be empty!");
            return;
        }

        System.out.print("Enter Grade: ");
        String grade = sc.nextLine().trim();

        if (grade.isEmpty()) {
            System.out.println("Grade cannot be empty!");
            return;
        }

        students.add(new Student(name, roll, grade));
        System.out.println("Student added successfully.");
    }

    // Remove Student
    public void removeStudent() {

        System.out.print("Enter Roll Number to remove: ");
        int roll = sc.nextInt();

        Student s = searchStudentObject(roll);

        if (s != null) {
            students.remove(s);
            System.out.println("Student removed successfully.");
        } else {
            System.out.println("Student not found.");
        }
    }

    // Search Student
    public void searchStudent() {

        System.out.print("Enter Roll Number: ");
        int roll = sc.nextInt();

        Student s = searchStudentObject(roll);

        if (s != null) {
            System.out.println("\nStudent Found");
            System.out.println("Roll No : " + s.rollNo);
            System.out.println("Name    : " + s.name);
            System.out.println("Grade   : " + s.grade);
        } else {
            System.out.println("Student not found.");
        }
    }

    // Display Students
    public void displayStudents() {

        if (students.isEmpty()) {
            System.out.println("No students available.");
            return;
        }

        System.out.println("\n------ Student List ------");

        for (Student s : students) {
            System.out.println("Roll No : " + s.rollNo);
            System.out.println("Name    : " + s.name);
            System.out.println("Grade   : " + s.grade);
            System.out.println("--------------------------");
        }
    }

    // Edit Student
    public void editStudent() {

        System.out.print("Enter Roll Number: ");
        int roll = sc.nextInt();
        sc.nextLine();

        Student s = searchStudentObject(roll);

        if (s == null) {
            System.out.println("Student not found.");
            return;
        }

        System.out.print("Enter New Name: ");
        String name = sc.nextLine();

        System.out.print("Enter New Grade: ");
        String grade = sc.nextLine();

        if (!name.trim().isEmpty())
            s.name = name;

        if (!grade.trim().isEmpty())
            s.grade = grade;

        System.out.println("Student details updated.");
    }

    // Search Helper
    private Student searchStudentObject(int roll) {

        for (Student s : students) {
            if (s.rollNo == roll)
                return s;
        }
        return null;
    }

    // Save to File
    public void saveToFile() {

        try {

            PrintWriter pw = new PrintWriter(new FileWriter("students.txt"));

            for (Student s : students)
                pw.println(s);

            pw.close();

            System.out.println("Data saved successfully.");

        } catch (IOException e) {
            System.out.println("Error saving file.");
        }
    }

    // Load from File
    public void loadFromFile() {

        File file = new File("students.txt");

        if (!file.exists())
            return;

        try {

            Scanner fileScanner = new Scanner(file);

            while (fileScanner.hasNextLine()) {

                String line = fileScanner.nextLine();
                String[] data = line.split(",");

                students.add(new Student(
                        data[1],
                        Integer.parseInt(data[0]),
                        data[2]));
            }

            fileScanner.close();

        } catch (Exception e) {
            System.out.println("Error loading file.");
        }
    }
}

// Main Class
public class StudentManagement {

    public static void main(String[] args) {

        StudentManagementSystem sms = new StudentManagementSystem();
        sms.loadFromFile();

        Scanner sc = new Scanner(System.in);

        int choice;

        do {

            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. Remove Student");
            System.out.println("3. Search Student");
            System.out.println("4. Display All Students");
            System.out.println("5. Edit Student");
            System.out.println("6. Save Data");
            System.out.println("7. Exit");

            System.out.print("Enter Choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    sms.addStudent();
                    break;

                case 2:
                    sms.removeStudent();
                    break;

                case 3:
                    sms.searchStudent();
                    break;

                case 4:
                    sms.displayStudents();
                    break;

                case 5:
                    sms.editStudent();
                    break;

                case 6:
                    sms.saveToFile();
                    break;

                case 7:
                    sms.saveToFile();
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 7);

        sc.close();
    }
}