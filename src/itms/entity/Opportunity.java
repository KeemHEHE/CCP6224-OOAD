package itms.entity;

/** Entity. A position offered by a company, with a capacity (number of internship slots). */
public class Opportunity {
    private final String id;
    private Company company;
    private String position;
    private int capacity;

    public Opportunity(String id, Company company, String position, int capacity) {
        this.id = id;
        this.company = company;
        this.position = position;
        this.capacity = capacity;
    }

    public String getId() { return id; }
    public Company getCompany() { return company; }
    public String getPosition() { return position; }
    public int getCapacity() { return capacity; }

    public void setCompany(Company company) { this.company = company; }
    public void setPosition(String position) { this.position = position; }
    public void setCapacity(int capacity) { this.capacity = capacity; }

    @Override
    public String toString() {
        return id + " - " + position + " @ " + company.getName() + " (capacity " + capacity + ")";
    }
}
