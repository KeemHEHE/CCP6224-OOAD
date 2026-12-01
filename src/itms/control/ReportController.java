package itms.control;

import itms.data.DataStore;
import itms.entity.*;

import java.util.List;

/**
 * Control. Weekly reports (student submits, academic supervisor reviews)
 * and company supervisor assignment.
 * Owner: Member C (academic supervisor / report module).
 */
public class ReportController {
    private final DataStore store;

    public ReportController(DataStore store) {
        this.store = store;
    }

    /**
     * Student submits a weekly report.
     * Rules from the brief:
     *   - only for an approved placement
     *   - reject a duplicate week number for the same placement,
     *     unless isRevision is true AND the earlier report for that week is REVISION_REQUIRED
     */
    public WeeklyReport submitReport(Placement placement, int weekNumber, String summary, boolean isRevision)
            throws ValidationException {
        throw new UnsupportedOperationException("TODO: ReportController.submitReport");
    }

    /** Placements whose academic supervisor is this person. */
    public List<Placement> getPlacementsFor(AcademicSupervisor supervisor) {
        throw new UnsupportedOperationException("TODO: ReportController.getPlacementsFor");
    }

    /**
     * Review a report: set status (PENDING / REVIEWED / REVISION_REQUIRED) and feedback.
     * Only the placement's assigned academic supervisor may do this.
     */
    public void review(WeeklyReport report, AcademicSupervisor reviewer, ReportStatus status, String feedback)
            throws ValidationException {
        throw new UnsupportedOperationException("TODO: ReportController.review");
    }

    /**
     * Academic supervisor records who the company supervisor is (as told by the student).
     * After this, the placement shows up on that company supervisor's dashboard.
     */
    public void assignCompanySupervisor(Placement placement, AcademicSupervisor by, CompanySupervisor companySupervisor)
            throws ValidationException {
        throw new UnsupportedOperationException("TODO: ReportController.assignCompanySupervisor");
    }
}
