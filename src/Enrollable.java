
/*
 * Enrollable.java
 *
 * Interface for entities that can enroll and drop courses.
 */

public interface Enrollable {

    // Adds a course to the entity's enrolled courses.
    void enrollCourse(String courseCode, int units);

    // Removes a course from the entity's enrolled courses.
    void dropCourse(String courseCode);
}
