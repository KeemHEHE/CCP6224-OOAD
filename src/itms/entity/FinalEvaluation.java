package itms.entity;

import java.time.LocalDate;

/**
 * Entity. Company supervisor's final evaluation of one placement.
 * Three criteria, each scored 1-5, plus a short comment.
 * Range checks and the "only once / only assigned supervisor" rules
 * belong in EvaluationController.
 */
public class FinalEvaluation {
    private final Placement placement;
    private final CompanySupervisor evaluator;
    private final int workPerformance;
    private final int professionalism;
    private final int communication;
    private final String comment;
    private final LocalDate submittedOn;

    public FinalEvaluation(Placement placement, CompanySupervisor evaluator,
                           int workPerformance, int professionalism, int communication,
                           String comment, LocalDate submittedOn) {
        this.placement = placement;
        this.evaluator = evaluator;
        this.workPerformance = workPerformance;
        this.professionalism = professionalism;
        this.communication = communication;
        this.comment = comment;
        this.submittedOn = submittedOn;
    }

    public Placement getPlacement() { return placement; }
    public CompanySupervisor getEvaluator() { return evaluator; }
    public int getWorkPerformance() { return workPerformance; }
    public int getProfessionalism() { return professionalism; }
    public int getCommunication() { return communication; }
    public String getComment() { return comment; }
    public LocalDate getSubmittedOn() { return submittedOn; }
}
