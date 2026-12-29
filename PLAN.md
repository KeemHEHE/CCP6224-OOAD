# Plan

## Work split

The brief splits the work into these four areas, and each member also presents their own area in the video. Swap the letters for names.

| Member | Module | Controller | Screen | Tests | UML they draw |
|---|---|---|---|---|---|
| A | Student / application | `ApplicationController` | `StudentDashboard` (browse, apply, status, submit report form) | – | Use case diagram |
| B | Coordinator / placement | `PlacementController` | `CoordinatorDashboard` (except the Summary tab) | 1, 2 | Sequence diagram (a): apply + approve/reject + full capacity |
| C | Academic supervisor / report | `ReportController` | `AcademicSupervisorDashboard` | 3 | Optional sequence diagram (c): report review |
| D | Company supervisor / evaluation | `EvaluationController`, `SummaryController` | `CompanySupervisorDashboard`, Summary tab in `CoordinatorDashboard` | 4, 5 | Sequence diagram (b): final evaluation + duplicate prevention |

See [TASKS.md](TASKS.md) for the dated checklist per member.

The class diagram and the design pattern write-up are shared. One person keeps the master copy and everyone else adds their own classes to it.

Student report submission sits on the boundary between A and C: A builds the form and C writes `ReportController.submitReport`. Agree on the method signature early, since it's already stubbed.

## Week-by-week targets

| Week | Dates | Target |
|---|---|---|
| 4 | 30 Nov – 6 Dec | Everyone reads the brief. Agree the split and the pattern. Clone the repo and check `./build.sh` runs. |
| 5 | 7 – 13 Dec | First drafts of the use case and class diagrams. Add sample data if more is needed. |
| 6 | 14 – 20 Dec | Opportunity list + apply screen (A), opportunity CRUD (B). |
| 7 | 21 – 27 Dec | Approve/reject with capacity check working end to end. Design pattern implemented. Tests 1 and 2 pass. |
| 8 | 28 Dec – 3 Jan | Supervisor assignment, weekly report submit/review, final evaluation screens. |
| 9 | 4 – 10 Jan | Integration. All 5 tests pass. Update the UML to match the code. |
| 10 | 11 – 16 Jan | Readme.docx, record the video, build the zip, **submit on the 16th**. |

The final assignment is released at the end of December, so try to have the core done by week 8.

## Design pattern: pick one early

The rubric gives 7 marks for "pattern well justified" with full UML/code alignment, so it's worth choosing something that solves a real problem in this system:

- **State** for `Application` status. The brief has explicit transition rules: only PENDING can be approved or rejected, and approval auto-cancels the student's other applications. Each status becomes a class that allows or refuses each transition. This fits the brief best and is easy to justify.
- **Observer**: when an application is approved, the other pending applications get cancelled and the summary/dashboards refresh. Good if you want the GUI to update live.
- **Factory**: `DashboardFactory` already picks the dashboard per role. It's real, but on its own it's a thin justification. Use it as a second pattern rather than the main one.
- Avoid Singleton as the only pattern (e.g. making `DataStore` a singleton). It's easy to do but hard to justify for marks.

Whatever you pick, the Readme needs a table with four columns: pattern, problem, participating classes, and evidence in code (file + method names).

## UML notes from the brief

- Use case diagram: one sentence for each «include» / «extend». Ideas:
  - Approve Application «include» Validate Capacity (checked on every approval)
  - Approve Application «include» Cancel Other Applications (always happens on approval)
  - Submit Final Evaluation «include» Check Duplicate Evaluation
  - Review Weekly Report «extend» Request Revision (only when the report needs changes)
- Role selection: this code has a `User` superclass, so draw a generalised **User** actor with a Select Role use case. That mirrors the class hierarchy, and the brief says that option is acceptable.
- Class diagram: mark each class «entity», «boundary» or «control». Multiplicities are in the comment on `Placement.java`.
- Sequence diagrams have to use the real method names from the controllers. Redraw them in week 9 if any names changed.

## Git workflow

1. `git pull` before starting work.
2. Work on your own branch, e.g. `member-b-approval`.
3. Push and open a pull request into `main`; someone else glances at it before merging.
4. Only commit source, data and docs. `out/` and `.class` files are ignored.
5. File names must match class names exactly (`Student.java`, not `student.java`) because the lecturer may test on Linux.

## Submission checklist

- [ ] `TutorialGroup_GroupID.zip` containing: `src/`, `data/`, UML (PDF/PNG), `Readme.docx`
- [ ] Readme.docx follows the template: team table, video link, diagrams, work breakdown (adds to 100%), design pattern table, run commands, usage, test results
- [ ] YouTube video is **unlisted**, 10–15 min, and every member introduces themselves and demos their part
- [ ] External references or reused code acknowledged
