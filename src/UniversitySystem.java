
import java.util.ArrayList;
import java.util.Scanner;

// Main controller of the University Enrollment and Billing System.
public class UniversitySystem {

    // Stores all university entities in one ArrayList.
    // UniversityEntity is the common parent of all our entity classes.
    private static ArrayList<UniversityEntity> database = new ArrayList<>();

    // Scanner handles user input throughout the program.
    private static Scanner scanner = new Scanner(System.in);

    // Main method: starting point of the entire program.
    public static void main(String[] args) {

        // Add the initial sample records to our database.
        database.add(new RegularUndergrad(
                "2026-001", "Maria Santos", "BS Information Technology"));

        database.add(new GraduateStudent(
                "2026-002", "Juan Dela Cruz", "AI in Distributed Systems"));

        database.add(new InternationalExchangeStudent(
                "2026-003", "Kenji Takahashi", "Tokyo Tech", "ACTIVE"));

        database.add(new TeachingAssistant(
                "2026-004", "Elena Reyes", "CS101 - Intro to Programming"));

        database.add(new ExternalAuditor(
                "2026-005", "Carlos Mendoza", "Department of Science and Tech"));

        // Display the registration message for each sample record.
        for (UniversityEntity entity : database) {
            entity.registerToSystem();
        }

        boolean running = true;

        // Repeat the menu until the user chooses to exit.
        while (running) {

            System.out.println("\n==================================================");
            System.out.println("       UNIVERSITY ENROLLMENT & BILLING SYSTEM");
            System.out.println("==================================================");
            System.out.println("1. List All Registered Records");
            System.out.println("2. Register New Person");
            System.out.println("3. Enroll / Drop / Audit Course");
            System.out.println("4. Assess Tuition / Billing & Apply Grant");
            System.out.println("5. Process Payment");
            System.out.println("6. View Official Record & Check Clearance");
            System.out.println("7. Special Administrative Update");
            System.out.println("0. Exit System");
            System.out.print("Select option: ");

            String choice = scanner.nextLine();

            // Direct the selected menu option to its corresponding method.
            switch (choice) {

                case "1":
                    listAllRecords();
                    break;

                case "2":
                    registerNewPerson();
                    break;

                case "3":
                    manageCourses();
                    break;

                case "4":
                    assessBilling();
                    break;

                case "5":
                    processPayment();
                    break;

                case "6":
                    viewRecordAndClearance();
                    break;

                case "7":
                    specialAdministrativeUpdate();
                    break;

                case "0":
                    running = false;
                    System.out.println("Shutting down University System...");
                    break;

                default:
                    System.out.println("[ERROR] Invalid option.");
            }
        }

        // Close Scanner after the program ends.
        scanner.close();
    }

    // OPTION 1: Displays all registered entities.
    public static void listAllRecords() {

        System.out.println("\n========== REGISTERED RECORDS ==========");

        // Check whether the database contains any records.
        if (database.isEmpty()) {
            System.out.println("No registered records found.");
            return;
        }

        // Loop through all entities stored in the database.
        for (int i = 0; i < database.size(); i++) {

            UniversityEntity entity = database.get(i);

            System.out.print(i + ": ");

            // Identify the actual object type to display its unique information.
            if (entity instanceof RegularUndergrad) {

                RegularUndergrad u = (RegularUndergrad) entity;

                System.out.println("[UNDERGRAD] " + u.getId()
                        + " - " + u.getFullName());

            } else if (entity instanceof GraduateStudent) {

                GraduateStudent g = (GraduateStudent) entity;

                System.out.println("[GRAD] " + g.getId()
                        + " - " + g.getFullName());

            } else if (entity instanceof InternationalExchangeStudent) {

                InternationalExchangeStudent ex =
                        (InternationalExchangeStudent) entity;

                System.out.println("[EXCHANGE] " + ex.getId()
                        + " - " + ex.getFullName());

            } else if (entity instanceof TeachingAssistant) {

                TeachingAssistant ta = (TeachingAssistant) entity;

                System.out.println("[TA] " + ta.getId()
                        + " - " + ta.getFullName());

            } else if (entity instanceof ExternalAuditor) {

                ExternalAuditor au = (ExternalAuditor) entity;

                System.out.println("[AUDITOR] " + au.getId()
                        + " - " + au.getFullName());
            }
        }
    }

    // OPTION 2: Registers a new university entity.
    public static void registerNewPerson() {

        System.out.println("\n========== REGISTER NEW PERSON ==========");
        System.out.println("1. Regular Undergraduate");
        System.out.println("2. Graduate Student");
        System.out.println("3. International Exchange Student");
        System.out.println("4. Teaching Assistant");
        System.out.println("5. External Auditor");

        System.out.print("Select entity type: ");
        String type = scanner.nextLine();

        // Ask for the common attributes shared by all entity types.
        System.out.print("Enter ID: ");
        String id = scanner.nextLine();

        System.out.print("Enter Full Name: ");
        String name = scanner.nextLine();

        // Store the newly created object using the common parent type.
        UniversityEntity newEntity = null;

        // Create the appropriate object depending on the selected type.
        switch (type) {

            case "1":

                System.out.print("Enter Program: ");
                String program = scanner.nextLine();

                newEntity = new RegularUndergrad(id, name, program);
                break;

            case "2":

                System.out.print("Enter Thesis Topic: ");
                String thesis = scanner.nextLine();

                newEntity = new GraduateStudent(id, name, thesis);
                break;

            case "3":

                System.out.print("Enter Home University: ");
                String university = scanner.nextLine();

                System.out.print("Enter Visa Status: ");
                String visa = scanner.nextLine();

                newEntity = new InternationalExchangeStudent(
                        id, name, university, visa);
                break;

            case "4":

                System.out.print("Enter Assigned Course: ");
                String assignedCourse = scanner.nextLine();

                newEntity = new TeachingAssistant(
                        id, name, assignedCourse);
                break;

            case "5":

                System.out.print("Enter Organization: ");
                String organization = scanner.nextLine();

                newEntity = new ExternalAuditor(
                        id, name, organization);
                break;

            default:
                System.out.println("[ERROR] Unknown entity type.");
                return;
        }

        // Register the new object and store it in the database.
        newEntity.registerToSystem();
        database.add(newEntity);

        System.out.println("[SUCCESS] New record added to the database.");
    }

    // OPTION 3: Handles enrollment, dropping, and course auditing.
    public static void manageCourses() {

        System.out.println("\n========== COURSE MANAGEMENT ==========");

        // Select the entity that will perform the course operation.
        UniversityEntity entity = selectEntity();

        if (entity == null) {
            return;
        }

        // Ask the user which course operation to perform.
        System.out.println("1. Enroll / Audit Course");
        System.out.println("2. Drop / Remove Audited Course");
        System.out.print("Select operation: ");

        String operation = scanner.nextLine();

        if (operation.equals("1")) {

            System.out.print("Enter Course Code: ");
            String code = scanner.nextLine();

            // Auditors use Auditable, while the other applicable entities use Enrollable.
            if (entity instanceof Auditable) {

                Auditable auditor = (Auditable) entity;
                auditor.auditCourse(code);

            } else if (entity instanceof Enrollable) {

                System.out.print("Enter Units: ");
                int units = Integer.parseInt(scanner.nextLine());

                Enrollable enrollee = (Enrollable) entity;
                enrollee.enrollCourse(code, units);

            } else {

                System.out.println("[ERROR] This entity cannot enroll or audit courses.");
            }

        } else if (operation.equals("2")) {

            System.out.print("Enter Course Code: ");
            String code = scanner.nextLine();

            // Remove an audited course for an external auditor.
            if (entity instanceof Auditable) {

                Auditable auditor = (Auditable) entity;
                auditor.removeAuditedCourse(code);

            } else if (entity instanceof Enrollable) {

                Enrollable enrollee = (Enrollable) entity;
                enrollee.dropCourse(code);

            } else {

                System.out.println("[ERROR] This entity cannot drop courses.");
            }

        } else {

            System.out.println("[ERROR] Invalid operation.");
        }
    }

    // OPTION 4: Calculates billing and applies grants or discounts.
    public static void assessBilling() {

        System.out.println("\n========== BILLING ASSESSMENT ==========");

        UniversityEntity entity = selectEntity();

        if (entity == null) {
            return;
        }

        // Check whether the selected entity supports billing.
        if (!(entity instanceof Billable)) {
            System.out.println("[ERROR] This entity does not support billing.");
            return;
        }

        Billable billable = (Billable) entity;

        // Calculate the initial amount due.
        double initialDue = billable.calculateTuitionOrStipend();

        System.out.println("[ASSESSMENT] Initial Amount: PHP " + initialDue);

        System.out.print("Apply Grant / Discount? (y/n): ");
        String answer = scanner.nextLine();

        if (answer.equalsIgnoreCase("y")) {

            // Check whether the entity supports grants or discounts.
            if (!(entity instanceof Grantable)) {
                System.out.println("[ERROR] This entity cannot receive a grant.");
                return;
            }

            double amount;

            // Graduate students receive a flat research grant.
            if (entity instanceof GraduateStudent) {

                System.out.print("Enter Flat Research Grant in PHP: ");
                amount = Double.parseDouble(scanner.nextLine());

            } else {

                System.out.print("Enter Discount Rate (example: 0.20 for 20%): ");
                amount = Double.parseDouble(scanner.nextLine());
            }

            // Apply the grant through the Grantable interface.
            Grantable grantable = (Grantable) entity;
            grantable.applyScholarshipOrGrant(amount);

            // Recalculate the amount after applying the grant or discount.
            double updatedDue = billable.calculateTuitionOrStipend();

            System.out.println("[ASSESSMENT] Updated Amount: PHP " + updatedDue);
        }
    }

    // OPTION 5: Processes payment for a selected entity.
    public static void processPayment() {

        System.out.println("\n========== PROCESS PAYMENT ==========");

        UniversityEntity entity = selectEntity();

        if (entity == null) {
            return;
        }

        // Only entities implementing Billable can process payments.
        if (entity instanceof Billable) {

            Billable billable = (Billable) entity;

            System.out.print("Enter Payment Amount (PHP): ");
            double amount = Double.parseDouble(scanner.nextLine());

            billable.processPayment(amount);

        } else {

            System.out.println("[ERROR] This entity cannot process payments.");
        }
    }

    // OPTION 6: Displays the official record and checks clearance.
    public static void viewRecordAndClearance() {

        System.out.println("\n========== OFFICIAL RECORD ==========");

        UniversityEntity entity = selectEntity();

        if (entity == null) {
            return;
        }

        // Display the record if the entity implements Recordable.
        if (entity instanceof Recordable) {

            Recordable recordable = (Recordable) entity;
            recordable.issueTranscriptOrRecord();
        }

        // Check clearance if the entity implements Clearable.
        if (entity instanceof Clearable) {

            Clearable clearable = (Clearable) entity;
            clearable.approveClearance();
        }
    }

    // OPTION 7: Updates special attributes of selected entity types.
    public static void specialAdministrativeUpdate() {

        System.out.println("\n========== ADMINISTRATIVE UPDATE ==========");

        UniversityEntity entity = selectEntity();

        if (entity == null) {
            return;
        }

        System.out.println("1. Update Thesis Topic (Graduate Only)");
        System.out.println("2. Update Visa Status (Exchange Only)");
        System.out.println("3. Update Stipend Amount (TA Only)");

        System.out.print("Select update: ");
        String choice = scanner.nextLine();

        switch (choice) {

            case "1":

                // Only GraduateStudent has a thesis topic.
                if (entity instanceof GraduateStudent) {

                    System.out.print("Enter New Thesis Topic: ");
                    String thesis = scanner.nextLine();

                    GraduateStudent grad = (GraduateStudent) entity;
                    grad.setThesisTopic(thesis);

                    System.out.println("[SUCCESS] Thesis topic updated.");

                } else {

                    System.out.println("[ERROR] Selected record is not a graduate student.");
                }
                break;

            case "2":

                // Only InternationalExchangeStudent has a visa status.
                if (entity instanceof InternationalExchangeStudent) {

                    System.out.print("Enter New Visa Status: ");
                    String visa = scanner.nextLine();

                    InternationalExchangeStudent exchange =
                            (InternationalExchangeStudent) entity;

                    exchange.setVisaStatus(visa);

                    System.out.println("[SUCCESS] Visa status updated.");

                } else {

                    System.out.println("[ERROR] Selected record is not an exchange student.");
                }
                break;

            case "3":

                // Only TeachingAssistant has a monthly stipend.
                if (entity instanceof TeachingAssistant) {

                    System.out.print("Enter New Monthly Stipend: ");
                    double stipend = Double.parseDouble(scanner.nextLine());

                    TeachingAssistant ta = (TeachingAssistant) entity;
                    ta.setMonthlyStipend(stipend);

                    System.out.println("[SUCCESS] Monthly stipend updated.");

                } else {

                    System.out.println("[ERROR] Selected record is not a teaching assistant.");
                }
                break;

            default:
                System.out.println("[ERROR] Invalid update option.");
        }
    }

    // HELPER METHOD: Selects an entity from the database using its index.
    public static UniversityEntity selectEntity() {

        // Prevent selection if there are no records.
        if (database.isEmpty()) {
            System.out.println("[ERROR] No records available.");
            return null;
        }

        // Display the available records.
        listAllRecords();

        System.out.print("Enter Record Index: ");

        int index = Integer.parseInt(scanner.nextLine());

        // Validate the selected index.
        if (index < 0 || index >= database.size()) {
            System.out.println("[ERROR] Invalid record index.");
            return null;
        }

        // Return the selected object from the database.
        return database.get(index);
    }
}
