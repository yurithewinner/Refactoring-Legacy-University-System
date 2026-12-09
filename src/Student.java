
/*
 * Student.java
 *
 * This is an abstract intermediate class.
 * It inherits the common attributes from UniversityEntity.
 * The student subclasses will inherit from this class.
 */

public abstract class Student extends UniversityEntity {

    // CONSTRUCTOR: receives the ID and name of the student.
    public Student(String id, String fullName) {

        // Calls the constructor of UniversityEntity.
        super(id, fullName);
    }
}
