package itms.control;

import itms.data.DataStore;

/**
 * Control. Coordinator's "View Summary" screen.
 * Owner: Member D (shown in a tab on the coordinator dashboard).
 */
public class SummaryController {
    private final DataStore store;

    public SummaryController(DataStore store) {
        this.store = store;
    }

    /** Simple value holder for the four counts the brief asks for. */
    public record Summary(int applications, int approvedPlacements, int reviewedReports, int finalEvaluations) {}

    public Summary getSummary() {
        throw new UnsupportedOperationException("TODO: SummaryController.getSummary");
    }
}
