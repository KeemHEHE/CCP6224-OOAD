package itms.boundary;

import itms.AppContext;
import itms.entity.CompanySupervisor;

import javax.swing.*;

/** Boundary. Owner: Member D. */
public class CompanySupervisorDashboard extends DashboardPanel {
    private final CompanySupervisor supervisor;

    public CompanySupervisorDashboard(AppContext ctx, CompanySupervisor supervisor) {
        super(ctx, supervisor);
        this.supervisor = supervisor;
    }

    @Override
    protected JComponent buildContent() {
        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("My Interns", todo(
                "List of ctx.evaluations().getPlacementsFor(supervisor)"));
        tabs.addTab("Final Evaluation", todo(
                "Three 1-5 spinners: work performance, professionalism, communication + comment",
                "Submit -> ctx.evaluations().submit(...)",
                "If already submitted: show the saved evaluation read-only, disable Submit",
                "Duplicate attempt must still be rejected by the controller, not just the UI"));
        return tabs;
    }
}
