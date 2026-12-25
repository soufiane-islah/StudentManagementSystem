package service;

import static org.junit.jupiter.api.Assertions.*;

import model.Student;
import org.junit.jupiter.api.Test;

class StudentServiceTest {

    @Test
    void addThenSearch() {
        StudentService service = new StudentService();
        service.addStudent(new Student(1, "Ahmed", 21, 15.5));
        assertEquals("Ahmed", service.searchStudent(1).getName());
    }

    @Test
    void duplicateIdIsRefused() {
        StudentService service = new StudentService();
        service.addStudent(new Student(1, "Ahmed", 21, 15.5));
        service.addStudent(new Student(1, "Youssef", 22, 17.0));
        assertEquals("Ahmed", service.searchStudent(1).getName());
    }

    @Test
    void deleteRemovesStudent() {
        StudentService service = new StudentService();
        service.addStudent(new Student(1, "Ahmed", 21, 15.5));
        service.deleteStudent(1);
        assertNull(service.searchStudent(1));
    }

    @Test
    void gradeAbove20IsRefused() {
        assertThrows(IllegalArgumentException.class,
                () -> new Student(1, "Ahmed", 21, 50));
    }
}
