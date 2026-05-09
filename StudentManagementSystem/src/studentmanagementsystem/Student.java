package studentmanagementsystem;

import java.util.ArrayList;

public class Student extends Person {

    protected int studentId;
    protected ArrayList<Integer> grades;

    public Student(String name, int age, int studentId) {
        super(name, age);
        this.studentId = studentId;
        grades = new ArrayList<>();
    }

    public void addGrade(int grade) {
        grades.add(grade);
    }

    public double calculateAverage() {
        if (grades.isEmpty()) {
            return 0;
        }
        int sum =0;
        for (int grade : grades) {
            sum += grade;
        }
        return (double)sum/grades.size();
    }
     @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Student ID: " + studentId);
        System.out.println("Grades: " + grades);
        System.out.println("Average: " + calculateAverage());
    }
}
