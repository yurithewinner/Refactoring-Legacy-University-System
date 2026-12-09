
import java.util.ArrayList;

// Concrete class for teaching assistants.
// TA directly extends UniversityEntity because it is not a Student.
public class TeachingAssistant extends UniversityEntity
        implements Registrable, Enrollable, Billable,
                   Grantable, Recordable, Clearable {

    // TA-specific attributes.
    private String assignedCourse;
    private double monthlyStipend;

    private ArrayList<String> courses;
    private int totalUnits;
    private double balance;
    private double stipendIncreaseRate;
    private boolean cleared;

    // Constructor initializes TA data.
    public TeachingAssistant(
            String id, String fullName, String assignedCourse) {

        super(id, fullName);

        this.assignedCourse = assignedCourse;
        this.monthlyStipend = 18000;
        this.courses = new ArrayList<>();
        this.totalUnits = 0;
        this.balance = 0;
        this.stipendIncreaseRate = 0;
        this.cleared = false;
    }

    // Implements registration.
    @Override
    public void registerToSystem() {
        System.out.println("[REG] Teaching Assistant "
                + getFullName() + " | Assigned Course: " + assignedCourse);
    }

    // Implements enrollment.
    @Override
    public void enrollCourse(String courseCode, int units) {

        if (units <= 0) {
            System.out.println("[ERROR] Invalid units.");
            return;
        }

        courses.add(courseCode + " (" + units + "u)");
        totalUnits += units;

        System.out.println("[ENROLL] TA enrolled in " + courseCode);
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

    // Calculates TA tuition minus stipend.
    @Override
    public double calculateTuitionOrStipend() {

        double ratePerUnit = 2800;
        double labAndLibraryFee = 6000;

        double tuition = (totalUnits * ratePerUnit) + labAndLibraryFee;

        // Calculate stipend after any percentage increase.
        double adjustedStipend =
                monthlyStipend + (monthlyStipend * stipendIncreaseRate);

        balance = tuition - adjustedStipend;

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

    // Applies a percentage increase to the stipend.
    @Override
    public void applyScholarshipOrGrant(double percentage) {

        stipendIncreaseRate = percentage;

        System.out.println("[GRANT] Stipend increase of "
                + (percentage * 100) + "% applied.");
    }

    // Displays TA official record.
    @Override
    public void issueTranscriptOrRecord() {

        System.out.println("=== TEACHING ASSISTANT RECORD ===");
        System.out.println("ID: " + getId());
        System.out.println("Name: " + getFullName());
        System.out.println("Assigned Course: " + assignedCourse);
        System.out.println("Monthly Stipend: PHP " + monthlyStipend);
        System.out.println("Courses: " + courses);
        System.out.println("Balance: PHP " + balance);
    }

    // Checks clearance.
    @Override
    public void approveClearance() {

        cleared = balance <= 0;

        if (cleared) {
            System.out.println("[CLEARANCE] TA is CLEARED.");
        } else {
            System.out.println("[CLEARANCE] TA has an outstanding balance.");
        }
    }

    // Setter for special administrative stipend updates.
    public void setMonthlyStipend(double monthlyStipend) {
        this.monthlyStipend = monthlyStipend;
    }
}
