
import java.util.ArrayList;

// Concrete class for graduate students.
public class GraduateStudent extends Student
        implements Registrable, Enrollable, Billable,
                   Grantable, Recordable, Clearable {

    // Graduate-specific attribute.
    private String thesisTopic;

    private ArrayList<String> courses;
    private int totalUnits;
    private double balance;
    private double researchGrant;
    private boolean cleared;

    // Constructor initializes the graduate student's data.
    public GraduateStudent(String id, String fullName, String thesisTopic) {
        super(id, fullName);

        this.thesisTopic = thesisTopic;
        this.courses = new ArrayList<>();
        this.totalUnits = 0;
        this.balance = 0;
        this.researchGrant = 0;
        this.cleared = false;
    }

    // Implements registration.
    @Override
    public void registerToSystem() {
        System.out.println("[REG] Graduate Student "
                + getFullName() + " | Thesis: " + thesisTopic);
    }

    // Implements enrollment with a maximum of 12 units.
    @Override
    public void enrollCourse(String courseCode, int units) {

        if (units <= 0 || totalUnits + units > 12) {
            System.out.println("[ERROR] Invalid units or graduate maximum exceeded.");
            return;
        }

        courses.add(courseCode + " (" + units + "u)");
        totalUnits += units;

        System.out.println("[ENROLL] Added graduate course " + courseCode);
    }

    // Implements dropping a course.
    @Override
    public void dropCourse(String courseCode) {

        for (int i = 0; i < courses.size(); i++) {
            if (courses.get(i).startsWith(courseCode)) {

                courses.remove(i);
                totalUnits -= 3; // Legacy assumption: 3 units per dropped course.

                System.out.println("[DROP] Dropped " + courseCode);
                return;
            }
        }

        System.out.println("[WARN] Course not found.");
    }

    // Calculates graduate tuition and deducts the flat research grant.
    @Override
    public double calculateTuitionOrStipend() {

        double ratePerUnit = 2800;
        double labAndLibraryFee = 6000;

        double gross = (totalUnits * ratePerUnit) + labAndLibraryFee;

        balance = gross - researchGrant;

        // Balance cannot be less than zero.
        if (balance < 0) {
            balance = 0;
        }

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

    // Applies a flat research grant in PHP.
    @Override
    public void applyScholarshipOrGrant(double flatAmount) {

        researchGrant = flatAmount;

        System.out.println("[GRANT] Research grant of PHP "
                + flatAmount + " applied.");
    }

    // Displays graduate student's official record.
    @Override
    public void issueTranscriptOrRecord() {

        System.out.println("=== GRADUATE STUDENT RECORD ===");
        System.out.println("ID: " + getId());
        System.out.println("Name: " + getFullName());
        System.out.println("Thesis Topic: " + thesisTopic);
        System.out.println("Courses: " + courses);
        System.out.println("Total Units: " + totalUnits);
        System.out.println("Balance: PHP " + balance);
    }

    // Checks clearance status.
    @Override
    public void approveClearance() {

        cleared = balance <= 0;

        if (cleared) {
            System.out.println("[CLEARANCE] Graduate student is CLEARED.");
        } else {
            System.out.println("[CLEARANCE] Graduate student has an outstanding balance.");
        }
    }

    // Setter used for special administrative updates.
    public void setThesisTopic(String thesisTopic) {
        this.thesisTopic = thesisTopic;
    }
}
