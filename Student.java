package model;

public class Student extends Person {

    private int id;
    private double grade;

    public Student(int id, String name, int age, double grade) {
        super(name, age);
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
