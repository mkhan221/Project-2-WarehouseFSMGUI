import javax.swing.*;
import java.awt.*;

public class WishlistOperationsGUI extends JFrame {
    private final WarehouseContext context;
    private final WarehouseBL warehouse;

    public WishlistOperationsGUI(WarehouseContext context) {
        this.context = context;
        this.warehouse = context.getWarehouse();

        setTitle("Wishlist Operations");
        setSize(450, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        // ---- Buttons ----
        JButton btnView = new JButton("View Wishlist");
        JButton btnAdd = new JButton("Add Item to Wishlist");
        JButton btnRemove = new JButton("Remove Item from Wishlist");
        JButton btnReturn = new JButton("Return to Client Menu");

        JPanel panel = new JPanel(new GridLayout(4, 1, 10, 10));
        panel.add(btnView);
        panel.add(btnAdd);
        panel.add(btnRemove);
        panel.add(btnReturn);
        add(panel);

        // ---- Button actions ----
        btnView.addActionListener(e -> viewWishlist());
        btnAdd.addActionListener(e -> addWishlistItem());
        btnRemove.addActionListener(e -> removeWishlistItem());
        btnReturn.addActionListener(e -> returnToClientMenu());

        setVisible(true);
    }

    /** ---- View Wishlist ---- **/
    private void viewWishlist() {
        String data = warehouse.getWishlistAsString(context.getClientID());
        if (data == null || data.isEmpty())
            data = "Wishlist is empty.";
        JTextArea text = new JTextArea(data);
        text.setEditable(false);
        JOptionPane.showMessageDialog(this, new JScrollPane(text),
                "Wishlist Items", JOptionPane.INFORMATION_MESSAGE);
    }

    /** ---- Add Item ---- **/
    private void addWishlistItem() {
        String productId = JOptionPane.showInputDialog(this, "Enter Product ID:");
        if (productId == null || productId.isEmpty()) return;

        String qtyStr = JOptionPane.showInputDialog(this, "Enter Quantity:");
        if (qtyStr == null || qtyStr.isEmpty()) return;

        try {
            int qty = Integer.parseInt(qtyStr);
            boolean success = warehouse.addItemToWishlist(context.getClientID(), productId, qty);
            JOptionPane.showMessageDialog(this,
                    success ? "Item added successfully!" : "Failed to add item.");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid quantity value.");
        }
    }

    /** ---- Remove Item ---- **/
    private void removeWishlistItem() {
        String productId = JOptionPane.showInputDialog(this, "Enter Product ID to remove:");
        if (productId == null || productId.isEmpty()) return;

        boolean removed = warehouse.removeItemFromWishlist(context.getClientID(), productId);
        JOptionPane.showMessageDialog(this,
                removed ? "Item removed successfully!" : "Item not found in wishlist.");
    }

    /** ---- Return ---- **/
    private void returnToClientMenu() {
        dispose();
        new ClientMenuStateGUI(context);
    }
}
