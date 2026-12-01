package itms.control;

import itms.data.DataStore;
import itms.entity.*;

import java.util.List;

/**
 * Control. Student-side application flow.
 * Owner: Member A (student / application module).
 */
public class ApplicationController {
    private final DataStore store;

    public ApplicationController(DataStore store) {
        this.store = store;
    }

    /** All opportunities a student can browse. */
    public List<Opportunity> listOpportunities() {
        return store.getOpportunities();
    }

    /**
     * Student applies to an opportunity. New application starts as PENDING.
     * TODO: decide and enforce your own rules, e.g.
     *   - can't apply twice to the same opportunity
     *   - can't apply if the student already holds an approved placement
     */
    public Application apply(Student student, Opportunity opportunity) throws ValidationException {
        throw new UnsupportedOperationException("TODO: ApplicationController.apply");
    }

    /** Applications belonging to one student, for the "View Status" screen. */
    public List<Application> getApplicationsFor(Student student) {
        throw new UnsupportedOperationException("TODO: ApplicationController.getApplicationsFor");
    }

    /** The student's approved placement, or null if none yet. */
    public Placement getPlacementFor(Student student) {
        throw new UnsupportedOperationException("TODO: ApplicationController.getPlacementFor");
    }
}
