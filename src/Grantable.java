
/*
 * Grantable.java
 *
 * Interface for entities that can receive a scholarship,
 * grant, or discount.
 */

public interface Grantable {

    // Applies a scholarship, grant, or discount.
    // The meaning of amount depends on the implementing class.
    void applyScholarshipOrGrant(double amount);
}
