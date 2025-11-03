package nl.blitz.oop.student;

/**
 * Demo should create multiple valid Student objects and print their profiles.
 * Do not modify Student fields directly; use constructor + getters only.
 */
public class Demo {
    public static void main(String[] args) {
        // TODO: create at least three valid students
        // Example (replace with your own data after implementing Student):
        Student s1 = new Student("Alice", 11, "Year 1");
        Student s2 = new Student("Bilal", 12, "Year 2");
        Student s3 = new Student("Carmen", 10, "Grade 5");
        //
        System.out.println(s1.printProfile());
        System.out.println(s2.printProfile());
        System.out.println(s3.printProfile());
        // Optional: compute and print average age using getters
        // int total = s1.getAge() + s2.getAge() + s3.getAge();
        // double avg = total / 3.0;
        // System.out.println("Average age: " + avg);
        int total_age = s1.getAge() + s2.getAge() +s3.getAge();
        double avg_age = total_age / 3;
        System.out.println("Average age: " + avg_age);
    }
}

