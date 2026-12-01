package itms.boundary;

import itms.AppContext;
import itms.entity.User;

import javax.swing.*;
import java.awt.*;

/**
 * Boundary. Common base for the four role dashboards.
 * Subclasses build their own content in buildContent() (template-style hook).
 */
public abstract class DashboardPanel extends JPanel {
    protected final AppContext ctx;
    protected final User user;

    protected DashboardPanel(AppContext ctx, User user) {
        super(new BorderLayout());
        this.ctx = ctx;
        this.user = user;

        JLabel header = new JLabel("Logged in as " + user);
        header.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
        add(header, BorderLayout.NORTH);
    }

    /**
     * Called by DashboardFactory after construction. Don't call buildContent()
     * from the constructor: subclass fields wouldn't be set yet.
     */
    public final DashboardPanel build() {
        add(buildContent(), BorderLayout.CENTER);
        return this;
    }

    /** Each role puts its own tabs/tables here. */
    protected abstract JComponent buildContent();

    /** Show a controller's ValidationException (or any message) to the user. */
    protected void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Not allowed", JOptionPane.WARNING_MESSAGE);
    }

    /** Placeholder used until a member builds the real screen. */
    protected static JComponent todo(String... items) {
        StringBuilder sb = new StringBuilder("<html><b>TODO</b><ul>");
        for (String i : items) sb.append("<li>").append(i).append("</li>");
        sb.append("</ul></html>");
        JLabel l = new JLabel(sb.toString());
        l.setVerticalAlignment(SwingConstants.TOP);
        l.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
        return l;
    }
}
