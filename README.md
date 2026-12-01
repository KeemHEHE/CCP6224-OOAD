# ITMS: Industrial Training Management System

CCP6224 Object-Oriented Analysis and Design, Lab Exercise (T2630). Group project, worth 40%.
**Due: Sunday 17 Jan 2027, 11:59 pm. No extensions. We aim to submit on 16 Jan.**

This is a Java Swing desktop prototype. It runs on in-memory data loaded from CSV files, with no database and no real login.

## Run it

You need JDK 17 or newer. There are no other dependencies.

```sh
./build.sh           # compile + launch the GUI
./build.sh test      # compile + run the functional tests
./build.sh compile   # compile only
```

Without the script (this is also what goes in Readme.docx):

```sh
javac -d out $(find src test -name "*.java")
java -cp out itms.Main
java -cp out itms.FunctionalTests
```

Run from the repo root so the app can find `data/`.

## Layout

```
src/itms/
  Main.java, AppContext.java    entry point; wires the store and controllers together
  entity/                       User hierarchy, Company, Opportunity, Application,
                                Placement, WeeklyReport, FinalEvaluation, status enums
  control/                      one controller per module + ValidationException
  boundary/                     Swing screens: role selection + four dashboards
  data/                         DataStore (in-memory) + CsvLoader
data/                           sample companies, users, opportunities
test/itms/FunctionalTests.java  the 5 tests required by Part 2 (v)
docs/                           UML exports, Readme.docx draft, video link
```

The split follows entity/boundary/control, which the brief asks for. Screens call controllers only, and controllers enforce every rule and throw `ValidationException` with a message the screen shows in a dialog. Never put a business rule only in the UI.

## Status

Entities, the data loading, the role-selection screen and the dashboard shells all work. Every controller method still throws `UnsupportedOperationException("TODO: ...")`. Each stub's comment lists the rules from the brief that it has to enforce.

See [PLAN.md](PLAN.md) for who owns what and the week-by-week targets.
