package itms.boundary;

import itms.AppContext;
import itms.entity.*;

/**
 * Picks the right dashboard for the selected account.
 * This is one candidate for your design pattern (Simple Factory / Factory Method).
 * See PLAN.md for the other options before you commit to one.
 */
public final class DashboardFactory {
    private DashboardFactory() {}

    public static DashboardPanel create(User user, AppContext ctx) {
        DashboardPanel panel;
        if (user instanceof Student s) panel = new StudentDashboard(ctx, s);
        else if (user instanceof AcademicSupervisor a) panel = new AcademicSupervisorDashboard(ctx, a);
        else if (user instanceof CompanySupervisor c) panel = new CompanySupervisorDashboard(ctx, c);
        else if (user instanceof Coordinator c) panel = new CoordinatorDashboard(ctx, c);
        else throw new IllegalArgumentException("No dashboard for " + user.getRole());
        return panel.build();
    }
}
