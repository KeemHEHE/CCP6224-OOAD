package itms;

import itms.boundary.RoleSelectionFrame;
import itms.data.CsvLoader;
import itms.data.DataStore;

import javax.swing.*;
import java.nio.file.Path;

/** Entry point. Loads sample data from ./data and opens the role-selection screen. */
public class Main {
    public static void main(String[] args) {
        Path dataDir = Path.of(args.length > 0 ? args[0] : "data");
        DataStore store;
        try {
            store = new CsvLoader(dataDir).load();
        } catch (Exception e) {
            System.err.println("Could not load sample data from " + dataDir.toAbsolutePath() + ": " + e.getMessage());
            System.exit(1);
            return;
        }
        AppContext ctx = new AppContext(store);
        SwingUtilities.invokeLater(() -> new RoleSelectionFrame(ctx).setVisible(true));
    }
}
