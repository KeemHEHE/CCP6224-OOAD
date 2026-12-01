package itms.entity;

import java.time.LocalDate;

/** Entity. One weekly progress report for a placement. */
public class WeeklyReport {
    private final String id;
    private final Placement placement;
    private final int weekNumber;
    private final String activitySummary;
    private final boolean revision;      // true if this resubmits a REVISION_REQUIRED report
    private final LocalDate submittedOn;
    private ReportStatus status = ReportStatus.PENDING;
    private String feedback = "";

    public WeeklyReport(String id, Placement placement, int weekNumber,
                        String activitySummary, boolean revision, LocalDate submittedOn) {
        this.id = id;
        this.placement = placement;
        this.weekNumber = weekNumber;
        this.activitySummary = activitySummary;
        this.revision = revision;
        this.submittedOn = submittedOn;
    }

    public String getId() { return id; }
    public Placement getPlacement() { return placement; }
    public int getWeekNumber() { return weekNumber; }
    public String getActivitySummary() { return activitySummary; }
    public boolean isRevision() { return revision; }
    public LocalDate getSubmittedOn() { return submittedOn; }
    public ReportStatus getStatus() { return status; }
    public String getFeedback() { return feedback; }

    public void setStatus(ReportStatus status) { this.status = status; }
    public void setFeedback(String feedback) { this.feedback = feedback; }

    @Override
    public String toString() {
        return "Week " + weekNumber + (revision ? " (revision)" : "") + " [" + status + "]";
    }
}
