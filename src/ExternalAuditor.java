
import java.util.ArrayList;

// ExternalAuditor is a type of UniversityEntity.
// It can register, audit courses, handle billing, receive grants,
// issue records, and approve clearance.
public class ExternalAuditor extends UniversityEntity implements
        Registrable, Auditable, Billable, Grantable, Recordable, Clearable {

    // Stores the auditor's organization.
    private String organization;

    // Stores the courses being audited.
    private ArrayList<String> auditedCourses = new ArrayList<>();

    // Stores the auditor's current balance.
    private double balance;

    // Stores the corporate discount percentage.
    private double discountRate;

    // Tracks whether the auditor has been cleared.
    private boolean cleared;

    // Constructor initializes the auditor's information.
    public ExternalAuditor(String id, String fullName, String organization) {
        super(id, fullName);
        this.organization = organization;
        this.balance = 0;
        this.discountRate = 0;
        this.cleared = false;
    }

    // Registers the auditor into the system.
    @Override
    public void registerToSystem() {
        System.out.println("External auditor registered: " + getFullName());
    }

    // Adds a course to the auditor's audit list.
    @Override
    public void auditCourse(String courseCode) {
        auditedCourses.add(courseCode);
        System.out.println(courseCode + " added to audit list.");
    }

    // Removes a course from the auditor's audit list.
    @Override
    public void removeAuditedCourse(String courseCode) {
        if (auditedCourses.remove(courseCode)) {
            System.out.println(courseCode + " removed from audit list.");
        } else {
            System.out.println("Course not found in audit list.");
        }
    }

    // Calculates the audit fee: 2,000 per course, minus the discount.
    @Override
    public double calculateTuitionOrStipend() {
        double totalFee = auditedCourses.size() * 2000;
        double discount = totalFee * (discountRate / 100);

        balance = totalFee - discount;
        return balance;
    }

    // Processes a payment by deducting it from the current balance.
    @Override
    public void processPayment(double amount) {
        balance -= amount;

        if (balance < 0) {
            balance = 0;
        }

        System.out.println("Payment processed.");
        System.out.println("Remaining balance: " + balance);
    }

    // Applies a corporate discount percentage.
    @Override
    public void applyScholarshipOrGrant(double amount) {
        discountRate = amount;
        System.out.println("Corporate discount applied: " + discountRate + "%");
    }

    // Displays the auditor's official record.
    @Override
    public void issueTranscriptOrRecord() {
        System.out.println("\n--- External Auditor Record ---");
        System.out.println("ID: " + getId());
        System.out.println("Name: " + getFullName());
        System.out.println("Organization: " + organization);
        System.out.println("Audited Courses: " + auditedCourses);
        System.out.println("Balance: " + balance);
    }

    // Approves clearance if the auditor has no remaining balance.
    @Override
    public void approveClearance() {
        if (balance <= 0) {
            cleared = true;
            System.out.println("Auditor clearance approved.");
        } else {
            System.out.println("Clearance denied. Please settle the balance first.");
        }
    }

    // Updates the auditor's organization.
    public void setOrganization(String organization) {
        this.organization = organization;
    }
}
