package studentmanagementsystem;

import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {
        ArrayList<Student> students = new ArrayList<>();
        Student s1 = new Student("Eyad", 20, 123);
        s1.addGrade(80);
        s1.addGrade(85);
        s1.addGrade(90);
        Student s2 = new Student("Mohammed", 22, 456);
        s2.addGrade(95);
        s2.addGrade(90);
        s2.addGrade(100);
        GraduateStudent g1 = new GraduateStudent("Ali", 24, 789, "Java");
        g1.addGrade(75);
        g1.addGrade(80);
        g1.addGrade(85);
        GraduateStudent g2 = new GraduateStudent("Ahmed", 25, 963, "Web Development");
        g2.addGrade(70);
        g2.addGrade(75);
        g2.addGrade(80);
        
        students.add(s1);
        students.add(s2);
        students.add(g1);
        students.add(g2);
        
        for (Student student : students) {
            student.displayInfo();
            System.out.println("--------------------------");
        }
    }

}
