package itms;

import itms.control.*;
import itms.data.CsvLoader;
import itms.data.DataStore;
import itms.entity.*;

import java.nio.file.Path;

/**
 * The five sample functional tests the brief asks for (Part 2 v).
 * Plain Java, no JUnit, so it runs with just javac/java on the lecturer's machine.
 *
 * Each test loads a fresh copy of the sample data. Fill in the bodies once
 * the controllers are implemented; a test that still throws
 * UnsupportedOperationException is reported as TODO, not FAIL.
 */
public class FunctionalTests {
    private static int passed, failed, todo;

    public static void main(String[] args) {
        run("1. Successful approval", FunctionalTests::successfulApproval);
        run("2. Capacity rejection", FunctionalTests::capacityRejection);
        run("3. Report reviewed", FunctionalTests::reportReviewed);
        run("4. Evaluation submitted", FunctionalTests::evaluationSubmitted);
        run("5. Duplicate evaluation rejected", FunctionalTests::duplicateEvaluationRejected);

        System.out.printf("%nPassed %d, failed %d, todo %d%n", passed, failed, todo);
        if (failed > 0) System.exit(1);
    }

    // ---------------------------------------------------------------- tests

    /** Student applies to OP01, coordinator approves -> APPROVED and a Placement exists. */
    static void successfulApproval() throws Exception {
        AppContext ctx = freshContext();
        // TODO (Member B)
        throw new UnsupportedOperationException();
    }

    /** OP02 has capacity 1: approve one student, second approval must throw ValidationException. */
    static void capacityRejection() throws Exception {
        AppContext ctx = freshContext();
        // TODO (Member B)
        throw new UnsupportedOperationException();
    }

    /** Approved placement + academic supervisor, student submits week 1, supervisor marks REVIEWED. */
    static void reportReviewed() throws Exception {
        AppContext ctx = freshContext();
        // TODO (Member C)
        throw new UnsupportedOperationException();
    }

    /** Placement with company supervisor assigned, supervisor submits scores 1-5 -> evaluation saved. */
    static void evaluationSubmitted() throws Exception {
        AppContext ctx = freshContext();
        // TODO (Member D)
        throw new UnsupportedOperationException();
    }

    /** Same placement, second submit must throw ValidationException and keep the first evaluation. */
    static void duplicateEvaluationRejected() throws Exception {
        AppContext ctx = freshContext();
        // TODO (Member D)
        throw new UnsupportedOperationException();
    }

    // -------------------------------------------------------------- helpers

    interface TestBody { void run() throws Exception; }

    static void run(String name, TestBody body) {
        try {
            body.run();
            passed++;
            System.out.println("PASS  " + name);
        } catch (UnsupportedOperationException e) {
            todo++;
            System.out.println("TODO  " + name);
        } catch (Throwable t) {
            failed++;
            System.out.println("FAIL  " + name + " -> " + t);
        }
    }

    static void check(boolean condition, String message) {
        if (!condition) throw new AssertionError(message);
    }

    /** Use inside a test when the action is supposed to be blocked. */
    static void expectRejected(TestBody action, String message) throws Exception {
        try {
            action.run();
        } catch (ValidationException expected) {
            return;
        }
        throw new AssertionError(message);
    }

    static AppContext freshContext() throws Exception {
        DataStore store = new CsvLoader(Path.of("data")).load();
        return new AppContext(store);
    }

    static <T extends User> T user(AppContext ctx, String id, Class<T> type) {
        return type.cast(ctx.store().findUser(id));
    }
}
