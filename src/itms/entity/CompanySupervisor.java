package itms.entity;

/** Entity. Industry supervisor who submits one final evaluation per intern. */
public class CompanySupervisor extends User {
    private final Company company;

    public CompanySupervisor(String id, String name, Company company) {
        super(id, name);
        this.company = company;
    }

    public Company getCompany() { return company; }

    @Override
    public String getRole() { return "Company Supervisor"; }
}
