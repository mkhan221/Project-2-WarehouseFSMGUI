import javax.swing.*;
import java.awt.*;

public class ClientMenuStateGUI extends JFrame {
    private WarehouseContext context;  
    private WarehouseBL warehouse;      // Added
    private String clientId;            // Added

    public ClientMenuStateGUI(WarehouseContext context) {
        this.context = context;
        this.warehouse = context.getWarehouse();  // Initialize backend reference
        this.clientId = context.getClientID();    // Get active client ID

        setTitle("Client Menu");
        setSize(400, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // --- Create buttons ---
        JButton btnClientDetails = new JButton("Show Client Details");
        JButton btnProducts = new JButton("Show Products");
        JButton btnTransactions = new JButton("Show Transactions");
        JButton btnWishlist = new JButton("Open Wishlist Operations");
        JButton btnPlaceOrder = new JButton("Place Order");
        JButton btnLogout = new JButton("Logout");

        // --- Add to panel ---
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(6, 1, 10, 10));
        panel.add(btnClientDetails);
        panel.add(btnProducts);
        panel.add(btnTransactions);
        panel.add(btnWishlist);
        panel.add(btnPlaceOrder);
        panel.add(btnLogout);

        add(panel);

        // --- Button Actions ---
        btnClientDetails.addActionListener(e -> {
            Client client = warehouse.getClientById(clientId);
            if (client != null) {
                JOptionPane.showMessageDialog(this,
                        "Client ID: " + client.getId() +
                        "\nName: " + client.getName() +
                        "\nBalance: $" + client.getBalance(),
                        "Client Details", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, "Client not found!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        btnProducts.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, "Displaying all products in console...");
            warehouse.displayProducts();
        });

        btnTransactions.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, "Displaying transactions in console...");
            warehouse.displayTransactionsForClient(clientId);
        });

        btnWishlist.addActionListener(e -> {
            dispose();
            new WishlistOperationsGUI(context);
        });

        btnPlaceOrder.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(
                this,
                "Do you want to place an order for all items in your wishlist?",
                "Confirm Order",
                JOptionPane.YES_NO_OPTION
            );

            if (confirm == JOptionPane.YES_OPTION) {
                boolean success = warehouse.checkout(clientId);
                if (success) {
                    JOptionPane.showMessageDialog(this,
                        "Order placed successfully!\nWishlist has been cleared.",
                        "Order Complete",
                        JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(this,
                        "Failed to place order.\nCheck wishlist or stock availability.",
                        "Order Failed",
                        JOptionPane.WARNING_MESSAGE);
                }
            }
        });

        btnLogout.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, "Logging out...");
            dispose();
            new LoginStateGUI();
        });

        setVisible(true);
    }

    // Test mode
    public static void main(String[] args) {
        WarehouseContext context = WarehouseContext.instance();
        context.setClientID("C1");
        SwingUtilities.invokeLater(() -> new ClientMenuStateGUI(context));
    }
}
