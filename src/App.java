import Dao.StudentDaoImplement;
import model.Student;

import java.util.List;
import java.util.Scanner;

public class App {

    static StudentDaoImplement dao = new StudentDaoImplement();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        while (true) {
            System.out.println("====== STUDENT CRUD MENU ======");
            System.out.println("1. Create Student");
            System.out.println("2. Update Student");
            System.out.println("3. Delete Student");
            System.out.println("4. Get All Students");
            System.out.println("5. Get Student By ID");
            System.out.println("6. Exit");
            System.out.print("Enter option: ");

            int n = sc.nextInt();
            sc.nextLine(); // FIX IMPORTANT INPUT ISSUE

            switch (n) {
                case 1 -> createStudent();
                case 2 -> updateStudent();
                case 3 -> deleteStudent();
                case 4 -> getAllStudent();
                case 5 -> getStudentById();
                case 6 -> {
                    System.out.println("Exiting...");
                    return;
                }
                default -> System.out.println("Invalid Option!");
            }
        }
    }

    private static void createStudent() {
        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Age: ");
        int age = sc.nextInt();
        sc.nextLine();

        if (dao.createStudent(name, age)) {
            System.out.println("Student Created Successfully");
        } else {
            System.out.println("Error Creating Student");
        }
    }

    private static void deleteStudent() {
        System.out.print("Enter ID: ");
        int id = sc.nextInt();

        if (dao.deleteStudent(id)) {
            System.out.println("Student Deleted Successfully");
        } else {
            System.out.println("Error Deleting Student");
        }
    }

    private static void updateStudent() {
        System.out.print("Enter ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter New Name: ");
        String name = sc.nextLine();

        System.out.print("Enter New Age: ");
        int age = sc.nextInt();

        if (dao.updateStudent(id, name, age)) {
            System.out.println("Student Updated Successfully");
        } else {
            System.out.println("Error Updating Student");
        }
    }

    private static void getStudentById() {
        System.out.print("Enter ID: ");
        int id = sc.nextInt();

        Student s = dao.getStudentById(id);

        if (s == null) {
            System.out.println("No student found!");
        } else {
            System.out.println("Student: " + s);
        }
    }

    private static void getAllStudent() {
        List<Student> list = dao.getAllStudent();

        if (list.isEmpty()) {
            System.out.println("No records found.");
            return;
        }

        System.out.println("====== STUDENT LIST ======");
        for (Student s : list) {
            System.out.println(s);
        }
    }
}
