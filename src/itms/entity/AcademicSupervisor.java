package itms.entity;

/** Entity. Lecturer who reviews weekly reports and records the company supervisor. */
public class AcademicSupervisor extends User {

    public AcademicSupervisor(String id, String name) {
        super(id, name);
    }

    @Override
    public String getRole() { return "Academic Supervisor"; }
}
