package itms.entity;

/** Entity. Industrial Training Coordinator: manages opportunities and approves applications. */
public class Coordinator extends User {

    public Coordinator(String id, String name) {
        super(id, name);
    }

    @Override
    public String getRole() { return "Coordinator"; }
}
