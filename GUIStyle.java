import javax.swing.*;
import java.awt.*;

public class GUIStyle {

    // Apply consistent button style
    public static void styleButton(JButton button) {
        button.setFocusPainted(false);
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setBackground(new Color(240, 248, 255)); // soft blue-white
        button.setForeground(Color.BLACK);
        button.setBorder(BorderFactory.createLineBorder(new Color(180, 180, 180)));
        button.setPreferredSize(new Dimension(250, 45));
    }

    // Create a consistent panel layout
    public static JPanel createStyledPanel(String title) {
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(0, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        JLabel header = new JLabel(title, SwingConstants.CENTER);
        header.setFont(new Font("Segoe UI", Font.BOLD, 18));
        header.setForeground(new Color(0, 70, 130));

        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.add(header, BorderLayout.CENTER);

        JPanel container = new JPanel(new BorderLayout());
        container.add(headerPanel, BorderLayout.NORTH);
        container.add(panel, BorderLayout.CENTER);

        return container;
    }

    // Set up frame defaults
    public static void setupFrame(JFrame frame, String title) {
        frame.setTitle(title);
        frame.setSize(400, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.getContentPane().setBackground(Color.WHITE);
    }
}
