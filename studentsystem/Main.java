package studentsystem;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

// Simple OOP class to hold one student's details
class Student {
    int id;
    String name;
    int age;
    String course;

    // Constructor
    Student(int id, String name, int age, String course) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.course = course;
    }

    // Method to show student details
    void showDetails() {
        System.out.println("ID: " + id + " | Name: " + name + " | Age: " + age + " | Course: " + course);
    }
}

public class Main {
    // Collection Framework: ArrayList to store all students
    static ArrayList<Student> studentList = new ArrayList<Student>();
    static String fileName = "students.txt";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Load old records from the file when program starts
        loadFromFile();

        int choice = 0;

        while (choice != 5) {
            System.out.println("\n--- Student Management System ---");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume the enter key

            if (choice == 1) {
                // Add Student
                System.out.print("Enter ID: ");
                int id = sc.nextInt();
                sc.nextLine();

                System.out.print("Enter Name: ");
                String name = sc.nextLine();

                System.out.print("Enter Age: ");
                int age = sc.nextInt();
                sc.nextLine();

                System.out.print("Enter Course: ");
                String course = sc.nextLine();

                Student s = new Student(id, name, age, course);
                studentList.add(s);
                saveToFile();
                System.out.println("Student added!");

            } else if (choice == 2) {
                // View Students
                if (studentList.size() == 0) {
                    System.out.println("No records found.");
                } else {
                    System.out.println("\nAll Students:");
                    for (int i = 0; i < studentList.size(); i++) {
                        studentList.get(i).showDetails();
                    }
                }

            } else if (choice == 3) {
                // Update Student
                System.out.print("Enter Student ID to update: ");
                int updateId = sc.nextInt();
                sc.nextLine();

                boolean found = false;
                for (int i = 0; i < studentList.size(); i++) {
                    Student s = studentList.get(i);
                    if (s.id == updateId) {
                        System.out.print("Enter new Name: ");
                        s.name = sc.nextLine();

                        System.out.print("Enter new Age: ");
                        s.age = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter new Course: ");
                        s.course = sc.nextLine();

                        saveToFile();
                        System.out.println("Student updated!");
                        found = true;
                        break;
                    }
                }
                if (found == false) {
                    System.out.println("Student not found.");
                }

            } else if (choice == 4) {
                // Delete Student
                System.out.print("Enter Student ID to delete: ");
                int deleteId = sc.nextInt();
                sc.nextLine();

                boolean found = false;
                for (int i = 0; i < studentList.size(); i++) {
                    if (studentList.get(i).id == deleteId) {
                        studentList.remove(i);
                        saveToFile();
                        System.out.println("Student deleted!");
                        found = true;
                        break;
                    }
                }
                if (found == false) {
                    System.out.println("Student not found.");
                }

            } else if (choice == 5) {
                System.out.println("Goodbye!");
            } else {
                System.out.println("Wrong choice. Try again.");
            }
        }

        sc.close();
    }

    // File Handling: Save all students to students.txt
    static void saveToFile() {
        try {
            FileWriter writer = new FileWriter(fileName);
            for (int i = 0; i < studentList.size(); i++) {
                Student s = studentList.get(i);
                writer.write(s.id + "," + s.name + "," + s.age + "," + s.course + "\n");
            }
            writer.close();
        } catch (IOException e) {
            System.out.println("Error while saving file.");
        }
    }

    // File Handling: Read students from students.txt
    static void loadFromFile() {
        try {
            File file = new File(fileName);
            if (!file.exists()) {
                return;
            }
            Scanner fileReader = new Scanner(file);
            while (fileReader.hasNextLine()) {
                String line = fileReader.nextLine();
                String[] parts = line.split(",");

                int id = Integer.parseInt(parts[0]);
                String name = parts[1];
                int age = Integer.parseInt(parts[2]);
                String course = parts[3];

                Student s = new Student(id, name, age, course);
                studentList.add(s);
            }
            fileReader.close();
        } catch (IOException e) {
            System.out.println("Error while reading file.");
        }
    }
}
