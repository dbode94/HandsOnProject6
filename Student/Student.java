import java.util.ArrayList;
import java.util.Scanner;

/*
Unit 3 Project 4: Student (Starter with TODOs)
Create a Student class with name, grade, course list; add/remove courses via menu.
*/

public class Student {
    // TODO 1: attributes: name, grade, courses (ArrayList<String>)
    private String name;
    private String grade;
    private ArrayList<String> courses;

    // TODO 2: constructor Student(String name, String grade)
    public Student(String name, String grade) {
        this.name = name;
        this.grade = grade;
        this.courses = new ArrayList<>();
    }

    // TODO 3: addCourse(String course)
    public void addCourse(String course) {
        courses.add(course);
    }

    // TODO 4: removeCourse(String course)
    public void removeCourse(String course) {
        if (courses.remove(course)) {
            System.out.println(course + " removed.");
        } else {
            System.out.println(course + " was not found.");
        }
    }

    // TODO 5: listCourses()
    public void listCourses() {
        if (courses.isEmpty()) {
            System.out.println("No courses added.");
        } else {
            System.out.println("Courses:");
            for (String course : courses) {
                System.out.println("- " + course);
            }
        }
    }

    // TODO 6: toString()
    public String toString() {
        return "Student name: " + name + "\nGrade: " + grade;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // TODO 7: Prompt for name and grade; create Student
        System.out.print("Enter student name: ");
        String name = input.nextLine();

        System.out.print("Enter grade: ");
        String grade = input.nextLine();

        Student student = new Student(name, grade);

        // TODO 8: Menu loop (Add, Remove, List, Exit)
        int choice;

        do {
            System.out.println("\n1. Add Course");
            System.out.println("2. Remove Course");
            System.out.println("3. List Courses");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            choice = input.nextInt();
            input.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter course to add: ");
                    String courseToAdd = input.nextLine();
                    student.addCourse(courseToAdd);
                    break;

                case 2:
                    System.out.print("Enter course to remove: ");
                    String courseToRemove = input.nextLine();
                    student.removeCourse(courseToRemove);
                    break;

                case 3:
                    System.out.println(student);
                    student.listCourses();
                    break;

                case 4:
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 4);

        input.close();
    }
}