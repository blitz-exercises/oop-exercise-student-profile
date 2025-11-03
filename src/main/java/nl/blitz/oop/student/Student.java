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
        // this.name = name;
        // this.age = age;
        // this.gradeLevel = gradeLevel;
        if(name == null || name.isBlank()){
            throw new IllegalArgumentException("Name cannot be empty.");
        }

        if(age <= 0){
            throw new IllegalArgumentException("Age cannot negative nor 0.");
        }
        
        if(gradeLevel == null || gradeLevel.isEmpty()){
            throw new IllegalArgumentException("Grade level cannot be empty.");
        }

        this.name = name;
        this.age = age;
        this.gradeLevel = gradeLevel;
    }

    // TODO: getters only (no setters)
    public String getName() {
        // TODO: return name
        return name;
    }

    public int getAge() {
        // TODO: return age
        return age;
    }

    public String getGradeLevel() {
        // TODO: return gradeLevel
        return gradeLevel;
    }

    /**
     * TODO:
     * Return a single formatted line:
     * "Name: {name} | Age: {age} | Grade: {gradeLevel}"
     */
    public String printProfile() {
    return "Name: " + getName() 
         + " | Age: " + getAge() 
         + " | Grade: " + getGradeLevel();
}
}

