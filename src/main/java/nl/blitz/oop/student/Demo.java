package nl.blitz.oop.student;

/**
 * Demo should create multiple valid Student objects and print their profiles.
 * Do not modify Student fields directly; use constructor + getters only.
 */
public class Demo {
    public static void main(String[] args) {
        Student s1 = new Student("Alice", 11, "Year 1");
        Student s2 = new Student("Bilal", 12, "Year 2");
        Student s3 = new Student("Carmen", 10, "Grade 5");

        System.out.println(s1.printProfile());
        System.out.println(s2.printProfile());
        System.out.println(s3.printProfile());
    }
}

