
import java.util.ArrayList;

// Concrete class for regular undergraduate students.
public class RegularUndergrad extends Student
        implements Registrable, Enrollable, Billable,
                   Grantable, Recordable, Clearable {

    // Attributes unique to an undergraduate student.
    private String program;
    private ArrayList<String> courses;
    private int totalUnits;
    private double balance;
    private double discountRate;
    private boolean cleared;

    // Constructor initializes inherited and unique attributes.
    public RegularUndergrad(String id, String fullName, String program) {
        super(id, fullName);

        this.program = program;
        this.courses = new ArrayList<>();
        this.totalUnits = 0;
        this.balance = 0;
        this.discountRate = 0;
        this.cleared = false;
    }

    // Implements the registration method.
    @Override
    public void registerToSystem() {
        System.out.println("[REG] Undergrad " + getFullName()
                + " registered under " + program);
    }

    // Implements course enrollment.
    @Override
    public void enrollCourse(String courseCode, int units) {

        // Undergraduate students can enroll up to 24 units.
        if (units <= 0 || totalUnits + units > 24) {
            System.out.println("[ERROR] Invalid units or maximum load exceeded.");
            return;
        }

        courses.add(courseCode + " (" + units + "u)");
        totalUnits += units;

        System.out.println("[ENROLL] Added " + courseCode);
    }

    // Implements course dropping.
    @Override
    public void dropCourse(String courseCode) {

        // Search for the course in the list.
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

    // Calculates undergraduate tuition.
    @Override
    public double calculateTuitionOrStipend() {

        double ratePerUnit = 1500;
        double miscellaneousFee = 4500;

        double gross = (totalUnits * ratePerUnit) + miscellaneousFee;

        // Deduct the applied discount.
        balance = gross - (gross * discountRate);

        return balance;
    }

    // Processes a student's payment.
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

    // Applies the undergraduate discount.
    @Override
    public void applyScholarshipOrGrant(double percentage) {

        discountRate = percentage;

        System.out.println("[GRANT] Applied "
                + (percentage * 100) + "% discount.");
    }

    // Displays the official student record.
    @Override
    public void issueTranscriptOrRecord() {

        System.out.println("=== UNDERGRAD RECORD ===");
        System.out.println("ID: " + getId());
        System.out.println("Name: " + getFullName());
        System.out.println("Program: " + program);
        System.out.println("Courses: " + courses);
        System.out.println("Total Units: " + totalUnits);
        System.out.println("Balance: PHP " + balance);
    }

    // Checks whether the student is cleared.
    @Override
    public void approveClearance() {

        cleared = balance <= 0;

        if (cleared) {
            System.out.println("[CLEARANCE] Student is CLEARED.");
        } else {
            System.out.println("[CLEARANCE] Student has an outstanding balance.");
        }
    }

    // Setter for the program; used by administrative updates.
    public void setProgram(String program) {
        this.program = program;
    }
}
