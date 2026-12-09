
import java.util.ArrayList;

// Concrete class for international exchange students.
public class InternationalExchangeStudent extends Student
        implements Registrable, Enrollable, Billable,
                   Grantable, Recordable, Clearable {

    // Attributes unique to exchange students.
    private String homeUniversity;
    private String visaStatus;

    private ArrayList<String> courses;
    private int totalUnits;
    private double balance;
    private double discountRate;
    private boolean cleared;

    // Constructor initializes exchange student data.
    public InternationalExchangeStudent(
            String id, String fullName,
            String homeUniversity, String visaStatus) {

        super(id, fullName);

        this.homeUniversity = homeUniversity;
        this.visaStatus = visaStatus;
        this.courses = new ArrayList<>();
        this.totalUnits = 0;
        this.balance = 0;
        this.discountRate = 0;
        this.cleared = false;
    }

    // Implements registration.
    @Override
    public void registerToSystem() {
        System.out.println("[REG] Exchange Student "
                + getFullName() + " | Home University: " + homeUniversity);
    }

    // Enrolls a course only if the visa is ACTIVE.
    @Override
    public void enrollCourse(String courseCode, int units) {

        if (!visaStatus.equalsIgnoreCase("ACTIVE")) {
            System.out.println("[ERROR] Visa is not ACTIVE. Enrollment denied.");
            return;
        }

        if (units <= 0) {
            System.out.println("[ERROR] Invalid units.");
            return;
        }

        courses.add(courseCode + " (" + units + "u)");
        totalUnits += units;

        System.out.println("[ENROLL] Added exchange course " + courseCode);
    }

    // Implements course dropping.
    @Override
    public void dropCourse(String courseCode) {

        for (int i = 0; i < courses.size(); i++) {
            if (courses.get(i).startsWith(courseCode)) {

                courses.remove(i);
                totalUnits -= 3; // Legacy assumption: dropped course is 3 units.

                System.out.println("[DROP] Dropped " + courseCode);
                return;
            }
        }

        System.out.println("[WARN] Course not found.");
    }

    // Calculates exchange student fees.
    @Override
    public double calculateTuitionOrStipend() {

        double administrativeFee = 5000;
        double surcharge = 7500;

        // Discount is applied only to the surcharge.
        balance = administrativeFee + (surcharge - (surcharge * discountRate));

        return balance;
    }

    // Processes payment.
    @Override
    public void processPayment(double amount) {

        if (amount <= 0) {
            System.out.println("[ERROR] Invalid payment amount.");
            return;
        }

        balance -= amount;

        System.out.println("[PAYMENT] PHP " + amount
                + " received. Remaining balance: PHP " + balance);
    }

    // Applies a percentage discount to the surcharge.
    @Override
    public void applyScholarshipOrGrant(double percentage) {

        discountRate = percentage;

        System.out.println("[GRANT] Exchange discount of "
                + (percentage * 100) + "% applied.");
    }

    // Displays official exchange student record.
    @Override
    public void issueTranscriptOrRecord() {

        System.out.println("=== EXCHANGE STUDENT RECORD ===");
        System.out.println("ID: " + getId());
        System.out.println("Name: " + getFullName());
        System.out.println("Home University: " + homeUniversity);
        System.out.println("Visa Status: " + visaStatus);
        System.out.println("Courses: " + courses);
        System.out.println("Balance: PHP " + balance);
    }

    // Checks clearance.
    @Override
    public void approveClearance() {

        cleared = balance <= 0;

        if (cleared) {
            System.out.println("[CLEARANCE] Exchange student is CLEARED.");
        } else {
            System.out.println("[CLEARANCE] Exchange student has an outstanding balance.");
        }
    }

    // Setter used for administrative visa updates.
    public void setVisaStatus(String visaStatus) {
        this.visaStatus = visaStatus;
    }
}
