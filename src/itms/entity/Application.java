package itms.entity;

import java.time.LocalDate;

/**
 * Entity. A student's application to one opportunity.
 * Status changes go through the controllers, which enforce the rules
 * (only PENDING can be approved/rejected, etc.).
 */
public class Application {
    private final String id;
    private final Student student;
    private final Opportunity opportunity;
    private final LocalDate appliedOn;
    private ApplicationStatus status = ApplicationStatus.PENDING;

    public Application(String id, Student student, Opportunity opportunity, LocalDate appliedOn) {
        this.id = id;
        this.student = student;
        this.opportunity = opportunity;
        this.appliedOn = appliedOn;
    }

    public String getId() { return id; }
    public Student getStudent() { return student; }
    public Opportunity getOpportunity() { return opportunity; }
    public LocalDate getAppliedOn() { return appliedOn; }
    public ApplicationStatus getStatus() { return status; }

    public void setStatus(ApplicationStatus status) { this.status = status; }

    @Override
    public String toString() {
        return id + " " + student.getName() + " -> " + opportunity.getPosition() + " [" + status + "]";
    }
}
