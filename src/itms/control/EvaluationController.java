package itms.control;

import itms.data.DataStore;
import itms.entity.*;

import java.util.List;

/**
 * Control. Company supervisor's final evaluation.
 * Owner: Member D (company supervisor / evaluation module).
 */
public class EvaluationController {
    private final DataStore store;

    public EvaluationController(DataStore store) {
        this.store = store;
    }

    /** Placements whose company supervisor is this person (the "assigned interns" list). */
    public List<Placement> getPlacementsFor(CompanySupervisor supervisor) {
        throw new UnsupportedOperationException("TODO: EvaluationController.getPlacementsFor");
    }

    /**
     * Submit the final evaluation.
     * Rules from the brief (Part 2 iv):
     *   - only for an approved placement
     *   - only by that placement's assigned company supervisor
     *   - only once per placement (duplicate must be rejected)
     *   - each score must be 1..5
     */
    public FinalEvaluation submit(Placement placement, CompanySupervisor by,
                                  int workPerformance, int professionalism, int communication,
                                  String comment) throws ValidationException {
        throw new UnsupportedOperationException("TODO: EvaluationController.submit");
    }
}
