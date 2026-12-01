package itms;

import itms.control.*;
import itms.data.DataStore;

/**
 * Wires the data store and controllers together once, so every screen
 * gets the same instances.
 */
public class AppContext {
    private final DataStore store;
    private final ApplicationController applicationController;
    private final PlacementController placementController;
    private final ReportController reportController;
    private final EvaluationController evaluationController;
    private final SummaryController summaryController;

    public AppContext(DataStore store) {
        this.store = store;
        this.applicationController = new ApplicationController(store);
        this.placementController = new PlacementController(store);
        this.reportController = new ReportController(store);
        this.evaluationController = new EvaluationController(store);
        this.summaryController = new SummaryController(store);
    }

    public DataStore store() { return store; }
    public ApplicationController applications() { return applicationController; }
    public PlacementController placements() { return placementController; }
    public ReportController reports() { return reportController; }
    public EvaluationController evaluations() { return evaluationController; }
    public SummaryController summary() { return summaryController; }
}
