package itms.entity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Entity. An approved application. Supervisors, weekly reports and the
 * final evaluation all hang off a placement.
 *
 * Multiplicities (for the class diagram):
 *   Placement 1 -- 1 Application
 *   Placement * -- 0..1 AcademicSupervisor
 *   Placement * -- 0..1 CompanySupervisor
 *   Placement 1 -- * WeeklyReport
 *   Placement 1 -- 0..1 FinalEvaluation
 */
public class Placement {
    private final String id;
    private final Application application;
    private AcademicSupervisor academicSupervisor;
    private CompanySupervisor companySupervisor;
    private final List<WeeklyReport> reports = new ArrayList<>();
    private FinalEvaluation finalEvaluation;

    public Placement(String id, Application application) {
        this.id = id;
        this.application = application;
    }

    public String getId() { return id; }
    public Application getApplication() { return application; }
    public Student getStudent() { return application.getStudent(); }
    public Opportunity getOpportunity() { return application.getOpportunity(); }

    public AcademicSupervisor getAcademicSupervisor() { return academicSupervisor; }
    public void setAcademicSupervisor(AcademicSupervisor s) { this.academicSupervisor = s; }

    public CompanySupervisor getCompanySupervisor() { return companySupervisor; }
    public void setCompanySupervisor(CompanySupervisor s) { this.companySupervisor = s; }

    public List<WeeklyReport> getReports() { return Collections.unmodifiableList(reports); }
    public void addReport(WeeklyReport report) { reports.add(report); }

    public FinalEvaluation getFinalEvaluation() { return finalEvaluation; }
    public void setFinalEvaluation(FinalEvaluation e) { this.finalEvaluation = e; }

    @Override
    public String toString() {
        return id + " " + getStudent().getName() + " @ " + getOpportunity().getCompany().getName();
    }
}
