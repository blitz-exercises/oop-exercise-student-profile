package nl.blitz.oop.student;

import java.util.ArrayList;
import java.util.List;

/**
 * Demo should create multiple valid Student objects and print their profiles.
 * Do not modify Student fields directly; use constructor + getters only.
 */
public class Demo {
    public static void main(String[] args) {
        // TODO: create at least three valid students
        // Example (replace with your own data after implementing Student):
        // Student s1 = new Student("Alice", 11, "Year 1");
        // Student s2 = new Student("Bilal", 12, "Year 2");
        // Student s3 = new Student("Carmen", 10, "Grade 5");
        //
        // System.out.println(s1.printProfile());
        // System.out.println(s2.printProfile());
        // System.out.println(s3.printProfile());
        // Optional: compute and print average age using getters
        // int total = s1.getAge() + s2.getAge() + s3.getAge();
        // double avg = total / 3.0;
        // System.out.println("Average age: " + avg);

        Student student1 = new Student("Kate", 18, "Year 2");
        Student student2 = new Student("Rene", 17, "Year 1");
        Student student3 = new Student("Anne", 20, "Year 2");
        Student student4 = new Student("John", 21, "Year 3");
        Student student5 = new Student("Laura", 19, "Year 2");


        System.out.println(student1.printProfile());
        System.out.println(student2.printProfile());
        System.out.println(student3.printProfile());
        System.out.println(student4.printProfile());
        System.out.println(student5.printProfile());

        List<Student> students = new ArrayList<>();
        students.add(student1);
        students.add(student2);        
        students.add(student3);
        students.add(student4);
        students.add(student5);

        System.out.println(total(students));
        System.out.println(average(students));

       
    } 
    
    public static int total(List<Student> students) {
        int total = 0;
       for (Student student : students) {
        total += student.getAge();
       }
       return total;
        }

    public static double average(List<Student> students) {
        int total = 0;
       for (Student student : students) {
        total += student.getAge();
       }
       return (double) total / students.size();
        } 
}

