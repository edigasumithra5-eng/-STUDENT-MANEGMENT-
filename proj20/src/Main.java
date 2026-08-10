import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        StudentManager manager = new StudentManager();

        int choice;


        do {

            System.out.println("\n=================================");
            System.out.println("     STUDENT MANAGEMENT SYSTEM");
            System.out.println("=================================");

            System.out.println("1. Add Student");
            System.out.println("2. Search Student");
            System.out.println("3. Display All Students");
            System.out.println("4. Delete Student");
            System.out.println("5. Student Count");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");

            choice = scanner.nextInt();


            switch (choice) {

                case 1:

                    System.out.print("Enter Student ID: ");
                    int id = scanner.nextInt();

                    scanner.nextLine();

                    System.out.print("Enter Student Name: ");
                    String name = scanner.nextLine();

                    System.out.print("Enter Department: ");
                    String department = scanner.nextLine();

                    System.out.print("Enter Age: ");
                    int age = scanner.nextInt();

                    System.out.print("Enter Subject 1 Marks: ");
                    double marks1 = scanner.nextDouble();

                    System.out.print("Enter Subject 2 Marks: ");
                    double marks2 = scanner.nextDouble();

                    System.out.print("Enter Subject 3 Marks: ");
                    double marks3 = scanner.nextDouble();


                    Student student = new Student(
                        id,
                        name,
                        department,
                        age,
                        marks1,
                        marks2,
                        marks3
                    );


                    if (manager.addStudent(student)) {

                        System.out.println(
                            "Student added successfully."
                        );

                    }

                    else {

                        System.out.println(
                            "Student ID already exists."
                        );

                    }

                    break;


                case 2:

                    System.out.print(
                        "Enter Student ID to search: "
                    );

                    int searchId = scanner.nextInt();

                    Student found =
                        manager.findStudent(searchId);


                    if (found != null) {

                        found.displayStudent();

                    }

                    else {

                        System.out.println(
                            "Student not found."
                        );

                    }

                    break;


                case 3:

                    manager.displayAllStudents();

                    break;


                case 4:

                    System.out.print(
                        "Enter Student ID to delete: "
                    );

                    int deleteId = scanner.nextInt();


                    if (manager.deleteStudent(deleteId)) {

                        System.out.println(
                            "Student deleted successfully."
                        );

                    }

                    else {

                        System.out.println(
                            "Student not found."
                        );

                    }

                    break;


                case 5:

                    System.out.println(
                        "Total Students: "
                        + manager.getStudentCount()
                    );

                    break;


                case 6:

                    System.out.println(
                        "Exiting Student Management System..."
                    );

                    break;


                default:

                    System.out.println(
                        "Invalid choice."
                    );
            }

        } while (choice != 6);


        scanner.close();

    }
}