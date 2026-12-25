package model;

public class Student extends Person {

    private int id;
    private double grade;

    public Student(int id, String name, int age, double grade) {
        super(name, age);
        if (grade < 0 || grade > 20) {
            throw new IllegalArgumentException("Grade must be between 0 and 20.");
        }
        this.id = id;
        this.grade = grade;
    }

    public int getId() {
        return id;
    }

    public double getGrade() {
        return grade;
    }

    public void setGrade(double grade) {
        this.grade = grade;
    }

    @Override
    public void displayInfo() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + getName());
        System.out.println("Age: " + getAge());
        System.out.println("Grade: " + grade);
    }
}
