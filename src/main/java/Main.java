import java.util.Scanner;
import model.Student;
import service.StudentService;

public class Main {

    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        StudentService service = new StudentService();
        int choice = -1;

        do {
            System.out.println("\n1. Add student");
            System.out.println("2. Show students");
            System.out.println("3. Search by ID");
            System.out.println("4. Delete student");
            System.out.println("0. Exit");

            try {
                choice = readInt("Your choice: ");

                switch (choice) {
                    case 1 -> {
                        int id = readInt("ID: ");
                        System.out.print("Name: ");
                        String name = sc.nextLine().trim();
                        int age = readInt("Age: ");
                        System.out.print("Grade: ");
                        double grade = Double.parseDouble(sc.nextLine().trim().replace(',', '.'));
                        service.addStudent(new Student(id, name, age, grade));
                    }
                    case 2 -> service.displayStudents();
                    case 3 -> {
                        Student s = service.searchStudent(readInt("ID: "));
                        if (s != null) {
                            s.displayInfo();
                        } else {
                            System.out.println("Student not found.");
                        }
                    }
                    case 4 -> service.deleteStudent(readInt("ID: "));
                    case 0 -> System.out.println("Goodbye!");
                    default -> System.out.println("Unknown choice.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid number, try again.");
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        } while (choice != 0);
    }

    private static int readInt(String message) {
        System.out.print(message);
        return Integer.parseInt(sc.nextLine().trim());
    }
}
