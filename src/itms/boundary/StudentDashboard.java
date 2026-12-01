package itms.boundary;

import itms.AppContext;
import itms.entity.Student;

import javax.swing.*;

/** Boundary. Owner: Member A. */
public class StudentDashboard extends DashboardPanel {
    private final Student student;

    public StudentDashboard(AppContext ctx, Student student) {
        super(ctx, student);
        this.student = student;
    }

    @Override
    protected JComponent buildContent() {
        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("Browse & Apply", todo(
                "JTable of ctx.applications().listOpportunities()",
                "Apply button -> ctx.applications().apply(student, selected)",
                "Catch ValidationException -> showError(e.getMessage())"));
        tabs.addTab("My Applications", todo(
                "JTable of ctx.applications().getApplicationsFor(student) with status column"));
        tabs.addTab("Weekly Reports", todo(
                "Only enabled if ctx.applications().getPlacementFor(student) != null",
                "Form: week number, activity summary, 'this is a revision' checkbox",
                "Submit -> ctx.reports().submitReport(...)",
                "List of submitted reports with status + feedback"));
        return tabs;
    }
}
