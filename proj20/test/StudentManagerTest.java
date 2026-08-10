import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class StudentManagerTest {


    @Test
    void testAddStudent() {

        StudentManager manager =
            new StudentManager();


        Student student = new Student(
            101,
            "Rahul",
            "ECE",
            20,
            80,
            85,
            90
        );


        assertTrue(
            manager.addStudent(student)
        );


        assertEquals(
            1,
            manager.getStudentCount()
        );
    }


    @Test
    void testDuplicateStudent() {

        StudentManager manager =
            new StudentManager();


        Student student1 = new Student(
            101,
            "Rahul",
            "ECE",
            20,
            80,
            85,
            90
        );


        Student student2 = new Student(
            101,
            "Arun",
            "CSE",
            21,
            70,
            75,
            80
        );


        assertTrue(
            manager.addStudent(student1)
        );


        assertFalse(
            manager.addStudent(student2)
        );
    }


    @Test
    void testSearchStudent() {

        StudentManager manager =
            new StudentManager();


        Student student = new Student(
            101,
            "Rahul",
            "ECE",
            20,
            80,
            85,
            90
        );


        manager.addStudent(student);


        Student result =
            manager.findStudent(101);


        assertNotNull(result);


        assertEquals(
            "Rahul",
            result.getName()
        );
    }


    @Test
    void testDeleteStudent() {

        StudentManager manager =
            new StudentManager();


        Student student = new Student(
            101,
            "Rahul",
            "ECE",
            20,
            80,
            85,
            90
        );


        manager.addStudent(student);


        assertTrue(
            manager.deleteStudent(101)
        );


        assertEquals(
            0,
            manager.getStudentCount()
        );
    }


    @Test
    void testAverageMarks() {

        Student student = new Student(
            101,
            "Rahul",
            "ECE",
            20,
            80,
            90,
            70
        );


        assertEquals(
            80.0,
            student.getAverage(),
            0.01
        );
    }


    @Test
    void testGrade() {

        Student student = new Student(
            101,
            "Rahul",
            "ECE",
            20,
            90,
            92,
            88
        );


        assertEquals(
            'A',
            student.getGrade()
        );
    }
}