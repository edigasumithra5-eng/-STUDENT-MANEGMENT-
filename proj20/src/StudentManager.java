import java.util.ArrayList;

public class StudentManager {

    private ArrayList<Student> students;


    public StudentManager() {

        students = new ArrayList<>();

    }


    // Add student

    public boolean addStudent(Student student) {

        if (findStudent(student.getId()) != null) {

            return false;

        }

        students.add(student);

        return true;
    }


    // Find student

    public Student findStudent(int id) {

        for (Student student : students) {

            if (student.getId() == id) {

                return student;

            }
        }

        return null;
    }


    // Delete student

    public boolean deleteStudent(int id) {

        Student student = findStudent(id);

        if (student != null) {

            students.remove(student);

            return true;

        }

        return false;
    }


    // Display all students

    public void displayAllStudents() {

        if (students.isEmpty()) {

            System.out.println("No students registered.");

            return;
        }


        for (Student student : students) {

            student.displayStudent();

        }
    }


    // Number of students

    public int getStudentCount() {

        return students.size();

    }
}