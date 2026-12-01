package itms.entity;

/** Entity. A student (intern) who applies for opportunities. */
public class Student extends User {
    private final String programme;

    public Student(String id, String name, String programme) {
        super(id, name);
        this.programme = programme;
    }

    public String getProgramme() { return programme; }

    @Override
    public String getRole() { return "Student"; }
}
