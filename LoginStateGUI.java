import javax.swing.*;

public class LoginStateGUI {

    private WarehouseContext context;

    public LoginStateGUI() {
        // Initialize backend context
        this.context = WarehouseContext.instance();
        showMenu();
    }

    public static void main(String[] args) {
        
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {}

        SwingUtilities.invokeLater(LoginStateGUI::new);
    }

    public void showMenu() {
        JFrame frame = GUIUtils.createWindow("Warehouse Login Menu");

        JButton clientBtn = GUIUtils.createButton("Login as Client");
        JButton clerkBtn = GUIUtils.createButton("Login as Clerk");
        JButton managerBtn = GUIUtils.createButton("Login as Manager");
        JButton exitBtn = GUIUtils.createButton("Exit");

        frame.add(clientBtn);
        frame.add(clerkBtn);
        frame.add(managerBtn);
        frame.add(exitBtn);

        // ---- Button Actions ----

        // Client login
        clientBtn.addActionListener(e -> {
            String clientId = JOptionPane.showInputDialog(frame, "Enter Client ID:");
            if (clientId != null && !clientId.isEmpty()) {
                context.setClientID(clientId);
                context.setLogin(WarehouseContext.CLIENT_STATE);
                frame.dispose();
                new ClientMenuStateGUI(context);
            } else {
                JOptionPane.showMessageDialog(frame, "Client ID cannot be empty.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        // Clerk login
        clerkBtn.addActionListener(e -> {
            context.setLogin(WarehouseContext.CLERK_STATE);
            frame.dispose();
            new ClerkMenuStateGUI(context);
        });

        // Manager login
        managerBtn.addActionListener(e -> {
            context.setLogin(WarehouseContext.MANAGER_STATE);
            frame.dispose();
            new ManagerMenuStateGUI(context);
        });

        // Exit
        exitBtn.addActionListener(e -> {
            JOptionPane.showMessageDialog(frame, "Goodbye!");
            System.exit(0);
        });

        frame.setVisible(true);
    }
}
