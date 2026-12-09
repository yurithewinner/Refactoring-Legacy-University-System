
/*
 * Auditable.java
 *
 * Interface intended for ExternalAuditor.
 * It defines methods for auditing courses.
 */

public interface Auditable {

    // Adds a course to the auditor's list.
    void auditCourse(String courseCode);

    // Removes a course from the auditor's list.
    void removeAuditedCourse(String courseCode);
}
