import javax.swing.*;
import java.awt.*;

public class ManagerMenuStateGUI extends JFrame {
    private WarehouseContext context;  // shared backend

    public ManagerMenuStateGUI(WarehouseContext context) {
        this.context = context;

        setTitle("Manager Menu");
        setSize(400, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // --- Buttons ---
        JButton btnAddProduct = new JButton("Add Product");
        JButton btnDisplayWaitlist = new JButton("Display Waitlist");
        JButton btnReceiveShipment = new JButton("Receive Shipment");
        JButton btnBecomeClerk = new JButton("Become Clerk");
        JButton btnLogout = new JButton("Logout");

        // --- Layout ---
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(6, 1, 10, 10));
        panel.add(btnAddProduct);
        panel.add(btnDisplayWaitlist);
        panel.add(btnReceiveShipment);
        panel.add(btnBecomeClerk);
        panel.add(btnLogout);

        add(panel);

        // --- Button Actions ---
        btnAddProduct.addActionListener(e -> {
            String productId = JOptionPane.showInputDialog(this, "Enter Product ID:");
            if (productId == null || productId.isEmpty()) return;

            int quantity = 0;
            double price = 0.0;

            try {
                quantity = Integer.parseInt(JOptionPane.showInputDialog(this, "Enter Quantity:"));
                price = Double.parseDouble(JOptionPane.showInputDialog(this, "Enter Unit Price:"));
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Invalid input for quantity or price.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Adjusted method signature to match your WarehouseBL logic
            boolean added = context.getWarehouse().addProduct(productId, quantity, price);
            JOptionPane.showMessageDialog(this, added ? "Product added successfully!" : "Failed to add product.");
        });

        btnDisplayWaitlist.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, "Displaying waitlist in console...");
            context.getWarehouse().displayWaitlist();
        });

        btnReceiveShipment.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, "Receive Shipment (Demo GUI version)");
            
        });

        btnBecomeClerk.addActionListener(e -> {
            dispose();
            new ClerkMenuStateGUI(context);
        });

        btnLogout.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, "Logging out...");
            dispose();
            new LoginStateGUI();
        });

        setVisible(true);
    }

    // --- Standalone Test ---
    public static void main(String[] args) {
        WarehouseContext context = WarehouseContext.instance();
        SwingUtilities.invokeLater(() -> new ManagerMenuStateGUI(context));
    }
}
