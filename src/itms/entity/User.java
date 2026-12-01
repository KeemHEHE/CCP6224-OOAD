package itms.entity;

/**
 * Entity. Base class for every sample account shown on the role-selection screen.
 * Student, AcademicSupervisor, CompanySupervisor and Coordinator extend this,
 * which mirrors the generalised "User" actor in the use case diagram.
 */
public abstract class User {
    private final String id;
    private final String name;

    protected User(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getId() { return id; }
    public String getName() { return name; }

    /** Each subclass returns its own role label (polymorphism). */
    public abstract String getRole();

    @Override
    public String toString() {
        return getRole() + ": " + name + " (" + id + ")";
    }
}
