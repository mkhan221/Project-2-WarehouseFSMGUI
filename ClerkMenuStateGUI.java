import javax.swing.*;
import java.awt.*;

public class ClerkMenuStateGUI extends JFrame {
    private WarehouseContext context;  // shared backend

    public ClerkMenuStateGUI(WarehouseContext context) {
        this.context = context;

        setTitle("Clerk Menu");
        setSize(400, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // --- Buttons ---
        JButton btnAddClient = new JButton("Add Client");
        JButton btnShowClients = new JButton("Show All Clients");
        JButton btnOutstanding = new JButton("Show Clients with Outstanding Balance");
        JButton btnShowProducts = new JButton("Show All Products");
        JButton btnBecomeClient = new JButton("Login as Client");
        JButton btnLogout = new JButton("Logout");

        // --- Panel layout ---
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(6, 1, 10, 10));
        panel.add(btnAddClient);
        panel.add(btnShowClients);
        panel.add(btnOutstanding);
        panel.add(btnShowProducts);
        panel.add(btnBecomeClient);
        panel.add(btnLogout);

        add(panel);

        // --- Actions ---

        // Add Client
        btnAddClient.addActionListener(e -> {
            String clientId = JOptionPane.showInputDialog(this, "Enter Client ID (e.g. C1):");
            if (clientId == null || clientId.trim().isEmpty()) return;

            String name = JOptionPane.showInputDialog(this, "Enter Client Name:");
            if (name == null || name.trim().isEmpty()) return;

            String address = JOptionPane.showInputDialog(this, "Enter Client Address:");
            if (address == null || address.trim().isEmpty()) return;

            String balanceStr = JOptionPane.showInputDialog(this, "Enter Initial Balance (e.g. 0.0):");
            if (balanceStr == null || balanceStr.trim().isEmpty()) return;

            double balance;
            try {
                balance = Double.parseDouble(balanceStr);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Invalid balance amount.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            boolean added = context.getWarehouse().addClient(clientId, name, address, balance);

            JOptionPane.showMessageDialog(this,
                    added
                            ? "Client added successfully:\nID: " + clientId + "\nName: " + name
                            : "Failed to add client (duplicate ID or error).");
        });

        // Show all clients 
        btnShowClients.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, "Clients displayed in console.");
            context.getWarehouse().displayClients();
        });



        // Show outstanding clients 
        btnOutstanding.addActionListener(e -> {
            String result = context.getWarehouse().getOutstandingClientsAsString();
            JTextArea area = new JTextArea(result);
            area.setEditable(false);
            JScrollPane scroll = new JScrollPane(area);
            scroll.setPreferredSize(new Dimension(350, 200));

            JOptionPane.showMessageDialog(this, scroll,
                    "Clients with Outstanding Balance", JOptionPane.INFORMATION_MESSAGE);
        });

        // Show products
        btnShowProducts.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, "Products displayed in console .");
            context.getWarehouse().displayProducts();
        });

        // Become client
        btnBecomeClient.addActionListener(e -> {
            String clientId = JOptionPane.showInputDialog(this, "Enter Client ID to login:");
            if (clientId != null && !clientId.trim().isEmpty()) {
                context.setClientID(clientId);
                dispose();
                new ClientMenuStateGUI(context);
            }
        });

        // Logout
        btnLogout.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, "Logging out...");
            dispose();
            new LoginStateGUI();
        });

        setVisible(true);
    }

    // --- Standalone test mode ---
    public static void main(String[] args) {
        WarehouseContext context = WarehouseContext.instance();
        SwingUtilities.invokeLater(() -> new ClerkMenuStateGUI(context));
    }
}
