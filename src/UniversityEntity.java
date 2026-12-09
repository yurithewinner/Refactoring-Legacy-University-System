
/*
 * UniversityEntity.java
 *
 * This is the abstract parent class of all university entities.
 * It contains the common attributes shared by everyone.
 */

public abstract class UniversityEntity {

    // PRIVATE fields: data is encapsulated and cannot be accessed directly
    // by other classes.
    private String id;
    private String fullName;

    // CONSTRUCTOR: initializes the ID and full name when an object is created.
    public UniversityEntity(String id, String fullName) {
        this.id = id;
        this.fullName = fullName;
    }

    // GETTER: allows other classes to retrieve the ID.
    public String getId() {
        return id;
    }

    // GETTER: allows other classes to retrieve the full name.
    public String getFullName() {
        return fullName;
    }

    // ABSTRACT METHOD: child classes must provide their own implementation.
    public abstract void registerToSystem();
}
