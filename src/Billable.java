
/*
 * Billable.java
 *
 * Interface for entities that have billing or payment behavior.
 */

public interface Billable {

    // Calculates the tuition, fees, or stipend-related amount.
    double calculateTuitionOrStipend();

    // Processes a payment made by the entity.
    void processPayment(double amount);
}
