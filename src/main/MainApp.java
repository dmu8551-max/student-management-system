package main;

import java.util.List;
import java.util.Scanner;

import dao.StudentDAO;
import model.Student;

public class MainApp {
               

	public static void main(String[] args) {

        StudentDAO dao = new StudentDAO();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n---- Student Management ----");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student by ID");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Name: ");
                    sc.nextLine();
                    String name = sc.nextLine();

                    System.out.print("Course: ");
                    String course = sc.nextLine();

                    System.out.print("Fees: ");
                    double fees = sc.nextDouble();

                    dao.addStudent(new Student(name, course, fees));
                    break;

                case 2:
                    List<Student> list = dao.getAllStudents();
                    for (Student s : list) {
                        System.out.println(
                                s.getId() + " | " +
                                s.getName() + " | " +
                                s.getCourse() + " | " +
                                s.getFees()
                        );
                    }
                    break;
                case 3:
                    System.out.print("Enter Student ID: ");
                    int sid = sc.nextInt();

                    Student st = dao.getStudentById(sid);

                    if (st != null) {
                        System.out.println(
                            st.getId() + " | " +
                            st.getName() + " | " +
                            st.getCourse() + " | " +
                            st.getFees()
                        );
                    } else {
                        System.out.println("Student Not Found");
                    }
                    break;

                case 4:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("New Name: ");
                    name = sc.nextLine();

                    System.out.print("New Course: ");
                    course = sc.nextLine();

                    System.out.print("New Fees: ");
                    fees = sc.nextDouble();

                    dao.updateStudent(new Student(id, name, course, fees));
                    break;

                case 5:
                    System.out.print("Enter ID to Delete: ");
                    dao.deleteStudent(sc.nextInt());
                    break;

                case 6:
                    System.out.println("Thank You!");
                    System.exit(0);
            }
        }
    }
}
