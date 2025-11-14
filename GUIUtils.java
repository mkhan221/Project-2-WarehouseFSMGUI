import javax.swing.*;
import java.awt.*;

public class GUIUtils {

    // Creates a standard window (JFrame)
    public static JFrame createWindow(String title) {
        JFrame frame = new JFrame(title);
        frame.setSize(500, 400);
        frame.setLayout(new GridLayout(0, 1, 10, 10));
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null); // Center the window
        return frame;
    }

    // Creates a standard button
    public static JButton createButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        return button;
    }
}
