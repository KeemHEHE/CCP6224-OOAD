# ITMS task division

Draft, 29 December 2026

The work splits into four modules, one per member, plus one shared job each. Replace Member A to D with names.

| Member | Module | Code | Tests | UML | Shared job | Share |
| --- | --- | --- | --- | --- | --- | --- |
| Member A | Student and applications | `ApplicationController`, `StudentDashboard` | Helps with 1 | Use case diagram | Class diagram master copy | 25% |
| Member B | Coordinator and placements | `PlacementController`, `CoordinatorDashboard` (3 tabs) | 1, 2 | Sequence (a): apply, approve or reject, capacity full | Design pattern in code | 25% |
| Member C | Academic supervisor and reports | `ReportController`, `AcademicSupervisorDashboard` | 3 | Sequence (c): report review (optional) | Integration and video editing | 25% |
| Member D | Company supervisor and evaluation | `EvaluationController`, `CompanySupervisorDashboard`, `SummaryController`, Summary tab | 4, 5 | Sequence (b): final evaluation, duplicate blocked | Readme.docx and submission zip | 25% |

This matches the split in [PLAN.md](PLAN.md). The Summary controller and tab sit with Member D, because Member B would otherwise have 8 of the 17 unwritten controller methods and Member D has 2. The 25% shares are a starting point; the final figures should reflect what each person did.

## Tasks for each member

Controllers come first, then screens, because every screen calls a controller.

### Member A: student and applications

- [ ] Write `apply`, `getApplicationsFor` and `getPlacementFor` (31 Dec)
- [ ] Build the Browse & Apply and My Applications tabs (4 Jan)
- [ ] Build the Weekly Reports tab, calling Member C's `submitReport` (6 Jan)
- [ ] Draw the use case diagram (8 Jan)
- [ ] Collect everyone's classes into the class diagram (10 Jan)

### Member B: coordinator and placements

- [ ] Write `getPendingApplications`, `approvedCount`, `approve` and `reject` (2 Jan)
- [ ] Write `assignAcademicSupervisor`, `createOpportunity` and `updateOpportunity` (3 Jan)
- [ ] Put the chosen design pattern into the approval code (4 Jan)
- [ ] Build the Opportunities, Applications and Assign Academic Supervisor tabs (6 Jan)
- [ ] Write tests 1 and 2 (6 Jan)
- [ ] Draw sequence diagram (a) (10 Jan)

### Member C: academic supervisor and reports

- [ ] Write `submitReport`, `getPlacementsFor`, `review` and `assignCompanySupervisor` (3 Jan)
- [ ] Build the My Students and Review Reports tabs (6 Jan)
- [ ] Write test 3 (6 Jan)
- [ ] Run the full flow in the app and report bugs to each owner (8 Jan)
- [ ] Draw sequence diagram (c), if the group includes it (10 Jan)
- [ ] Edit the video and upload it as unlisted (15 Jan)

### Member D: company supervisor and evaluation

- [ ] Write `getPlacementsFor` and `submit` (3 Jan)
- [ ] Write `getSummary` (4 Jan)
- [ ] Build the My Interns, Final Evaluation and Summary tabs (6 Jan)
- [ ] Write tests 4 and 5 (6 Jan)
- [ ] Draw sequence diagram (b) (10 Jan)
- [ ] Assemble Readme.docx, including the design pattern table (13 Jan)
- [ ] Build and check the submission zip (16 Jan)

### Everyone

- [ ] Agree the split and the design pattern; PLAN.md suggests State for application status (30 Dec)
- [ ] Check the final assignment brief, due out at the end of December, for changes (31 Dec)
- [ ] Send Member A your classes and Member D your Readme text (10 Jan)
- [ ] Record a short introduction and a demo of your own module (14 Jan)

## Order of work

The `main` branch is behind PLAN.md: opportunities, applications and approval were due by 27 December. On 29 December every controller method there is still a stub, and all 5 tests report TODO.

In the running app, each step needs the one before it:

1. Member A: a student applies.
2. Member B: the coordinator approves, which creates the placement, then assigns an academic supervisor.
3. Member C: the student's weekly report is reviewed, and the company supervisor is recorded.
4. Member D: the company supervisor submits the final evaluation.

Members C and D don't need to wait for steps 1 and 2. They can create a `Placement` directly in a test and add it with `store.addPlacement`.

The deadline is 17 January 2027, 11:59 pm. The dates above aim for 16 January, the group's own target in PLAN.md.
