package nl.blitz.oop.student;

/**
 * Student represents a single, validated student profile.
 * Implement constructor validation and keep fields private.
 *
 * Requirements:
 * - name: non-null, non-blank
 * - age: > 0
 * - gradeLevel: non-null, non-blank
 * - read-only access via getters
 * - printProfile(): "Name: {name} | Age: {age} | Grade: {gradeLevel}"
 */
public class Student {
    // TODO: keep all fields private (no public mutable state)
    private String name;
    private int age;
    private String gradeLevel;

    /**
     * TODO:
     * - Validate inputs:
     *   - name non-null/non-blank
     *   - age > 0
     *   - gradeLevel non-null/non-blank
     * - If invalid, throw IllegalArgumentException with a descriptive message.
     * - If valid, assign to fields.
     */
    public Student(String name, int age, String gradeLevel) {
        // TODO: implement validation and assignments
        // Example (to be replaced by your validation):
        // if (name == null || name.isBlank()) throw new IllegalArgumentException("Name must not be blank");
        // if (age <= 0) throw new IllegalArgumentException("Age must be positive");
        // if (gradeLevel == null || gradeLevel.isBlank()) throw new IllegalArgumentException("Grade level must not be blank");
        if (name == null || name.isEmpty() || name.isBlank()) {throw new IllegalArgumentException("Name cannot be blank");}
        if (age <= 0) {throw new IllegalArgumentException("Age has to be positive");}
        if (gradeLevel == null || gradeLevel.isEmpty() || gradeLevel.isBlank()) {throw new IllegalArgumentException("gradeLevel cannot be blank");}

        this.name = name;
        this.age = age;
        this.gradeLevel = gradeLevel;
    }

    // TODO: getters only (no setters)
    public String getName() {
        // TODO: return name
        // throw new UnsupportedOperationException("TODO: implement getName()");
        return name;
    }

    public int getAge() {
        // TODO: return age
        // throw new UnsupportedOperationException("TODO: implement getAge()");
        return age;
    }

    public String getGradeLevel() {
        // TODO: return gradeLevel
        // throw new UnsupportedOperationException("TODO: implement getGradeLevel()");
        return gradeLevel;
    }

    /**
     * TODO:
     * Return a single formatted line:
     * "Name: {name} | Age: {age} | Grade: {gradeLevel}"
     */
    public String printProfile() {
        // TODO: implement formatting
        // throw new UnsupportedOperationException("TODO: implement printProfile()");
        return "Name: " + name + " | Age: " + age + " | " + gradeLevel;
    }
}

