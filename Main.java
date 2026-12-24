import model.Student;
import service.StudentService;

public class Main {

    public static void main(String[] args) {

        StudentService service = new StudentService();

        Student s1 = new Student(1, "Ahmed", 21, 15.5);
        Student s2 = new Student(2, "Youssef", 22, 17.0);

        service.addStudent(s1);
        service.addStudent(s2);

        System.out.println("\nAll Students:");
        service.displayStudents();

        System.out.println("\nSearch Student:");
        Student result = service.searchStudent(1);

        if (result != null) {
            result.displayInfo();
        }

        System.out.println("\nDelete Student:");
        service.deleteStudent(2);

        System.out.println("\nAfter deletion:");
        service.displayStudents();
    }
}
