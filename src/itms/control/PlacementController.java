package itms.control;

import itms.data.DataStore;
import itms.entity.*;

import java.util.List;

/**
 * Control. Coordinator-side: opportunities, approval, academic supervisor assignment.
 * Owner: Member B (coordinator / placement module).
 */
public class PlacementController {
    private final DataStore store;

    public PlacementController(DataStore store) {
        this.store = store;
    }

    // ---------- Manage Opportunity ----------

    public Opportunity createOpportunity(String id, Company company, String position, int capacity)
            throws ValidationException {
        throw new UnsupportedOperationException("TODO: PlacementController.createOpportunity");
    }

    public void updateOpportunity(Opportunity o, Company company, String position, int capacity)
            throws ValidationException {
        throw new UnsupportedOperationException("TODO: PlacementController.updateOpportunity");
    }

    // ---------- Approve Application ----------

    /** Applications still waiting for a decision. */
    public List<Application> getPendingApplications() {
        throw new UnsupportedOperationException("TODO: PlacementController.getPendingApplications");
    }

    /**
     * Approve a PENDING application and create its Placement.
     * Rules from the brief:
     *   - only PENDING can be approved
     *   - «include» Validate Capacity: reject if approvedCount(opportunity) >= capacity
     *   - after approval, every other application by the same student becomes CANCELLED
     */
    public Placement approve(Application application) throws ValidationException {
        throw new UnsupportedOperationException("TODO: PlacementController.approve");
    }

    /** Reject a PENDING application. */
    public void reject(Application application) throws ValidationException {
        throw new UnsupportedOperationException("TODO: PlacementController.reject");
    }

    /** Number of APPROVED applications for an opportunity (used by the capacity check). */
    public int approvedCount(Opportunity opportunity) {
        throw new UnsupportedOperationException("TODO: PlacementController.approvedCount");
    }

    // ---------- Assign Academic Supervisor ----------

    public void assignAcademicSupervisor(Placement placement, AcademicSupervisor supervisor)
            throws ValidationException {
        throw new UnsupportedOperationException("TODO: PlacementController.assignAcademicSupervisor");
    }
}
