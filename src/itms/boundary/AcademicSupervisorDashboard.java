package itms.boundary;

import itms.AppContext;
import itms.entity.AcademicSupervisor;

import javax.swing.*;

/** Boundary. Owner: Member C. */
public class AcademicSupervisorDashboard extends DashboardPanel {
    private final AcademicSupervisor supervisor;

    public AcademicSupervisorDashboard(AppContext ctx, AcademicSupervisor supervisor) {
        super(ctx, supervisor);
        this.supervisor = supervisor;
    }

    @Override
    protected JComponent buildContent() {
        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("My Students", todo(
                "List of ctx.reports().getPlacementsFor(supervisor)",
                "Record company supervisor: combo of CompanySupervisor accounts at that company",
                "-> ctx.reports().assignCompanySupervisor(placement, supervisor, cs)"));
        tabs.addTab("Review Reports", todo(
                "Reports of the selected placement",
                "Status combo (PENDING / REVIEWED / REVISION_REQUIRED) + feedback text",
                "-> ctx.reports().review(report, supervisor, status, feedback)"));
        return tabs;
    }
}
