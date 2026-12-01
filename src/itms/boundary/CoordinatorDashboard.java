package itms.boundary;

import itms.AppContext;
import itms.entity.Coordinator;

import javax.swing.*;

/** Boundary. Owner: Member B. */
public class CoordinatorDashboard extends DashboardPanel {
    private final Coordinator coordinator;

    public CoordinatorDashboard(AppContext ctx, Coordinator coordinator) {
        super(ctx, coordinator);
        this.coordinator = coordinator;
    }

    @Override
    protected JComponent buildContent() {
        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("Opportunities", todo(
                "JTable of opportunities with approved / capacity",
                "Add / Edit form: ID, company (combo), position, capacity",
                "-> ctx.placements().createOpportunity / updateOpportunity"));
        tabs.addTab("Applications", todo(
                "JTable of ctx.placements().getPendingApplications()",
                "Approve -> ctx.placements().approve(app)  (capacity error shown via showError)",
                "Reject  -> ctx.placements().reject(app)"));
        tabs.addTab("Assign Academic Supervisor", todo(
                "Placements without an academic supervisor + combo of AcademicSupervisor accounts",
                "-> ctx.placements().assignAcademicSupervisor(placement, supervisor)"));
        tabs.addTab("Summary", todo(
                "Four counts from ctx.summary().getSummary()"));
        return tabs;
    }
}
