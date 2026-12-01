package itms.entity;

/** Entity. A company offering internship opportunities. */
public class Company {
    private final String id;
    private String name;
    private String address;

    public Company(String id, String name, String address) {
        this.id = id;
        this.name = name;
        this.address = address;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getAddress() { return address; }
    public void setName(String name) { this.name = name; }
    public void setAddress(String address) { this.address = address; }

    @Override
    public String toString() { return name; }
}
