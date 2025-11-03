package nl.blitz.oop.student;

public class Student {
    private final String name;
    private final int age;
    private final String gradeLevel;

    public Student(String name, int age, String gradeLevel) {
        if (name == null || name.isBlank())
            throw new IllegalArgumentException("Name must not be blank");
        if (age <= 0) throw new IllegalArgumentException("Age must be positive");
        if (gradeLevel == null || gradeLevel.isBlank())
            throw new IllegalArgumentException("Grade level must not be blank");

        this.name = name;
        this.age = age;
        this.gradeLevel = gradeLevel;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getGradeLevel() {
        return gradeLevel;
    }

    public String printProfile() {
        return "Name: " + name + " | Age: " + age + " | Grade: " + gradeLevel;
    }
}

