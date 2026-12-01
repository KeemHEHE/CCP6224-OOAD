package itms.boundary;

import itms.AppContext;
import itms.entity.User;

import javax.swing.*;
import java.awt.*;

/**
 * Boundary. Role-selection screen with the sample accounts.
 * No real authentication (the brief says it isn't required).
 */
public class RoleSelectionFrame extends JFrame {
    private final AppContext ctx;
    private final JComboBox<User> accountBox;

    public RoleSelectionFrame(AppContext ctx) {
        super("ITMS - Select Account");
        this.ctx = ctx;

        accountBox = new JComboBox<>(ctx.store().getUsers().toArray(new User[0]));
        JButton enter = new JButton("Enter");
        enter.addActionListener(e -> openDashboard());

        JPanel form = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 8));
        form.add(new JLabel("Sample account:"));
        form.add(accountBox);
        form.add(enter);

        JLabel title = new JLabel("Industrial Training Management System (prototype)", SwingConstants.CENTER);
        title.setFont(title.getFont().deriveFont(Font.BOLD, 16f));
        title.setBorder(BorderFactory.createEmptyBorder(16, 16, 0, 16));

        setLayout(new BorderLayout());
        add(title, BorderLayout.NORTH);
        add(form, BorderLayout.CENTER);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        pack();
        setLocationRelativeTo(null);
    }

    private void openDashboard() {
        User user = (User) accountBox.getSelectedItem();
        if (user == null) return;

        DashboardPanel panel = DashboardFactory.create(user, ctx);

        JFrame frame = new JFrame("ITMS - " + user);
        JButton switchRole = new JButton("Switch account");
        switchRole.addActionListener(e -> { frame.dispose(); setVisible(true); });

        frame.setLayout(new BorderLayout());
        frame.add(panel, BorderLayout.CENTER);
        frame.add(switchRole, BorderLayout.SOUTH);
        frame.setSize(800, 560);
        frame.setLocationRelativeTo(this);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setVisible(true);
        setVisible(false);
    }
}
