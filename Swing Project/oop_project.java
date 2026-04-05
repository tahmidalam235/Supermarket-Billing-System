import javax.swing.*;
import java.awt.*;
import java.util.*;

class Item {
    private String name;
    private int quantity;
    private double price;
    private String barcode;

    public Item(String name, int quantity, double price, String barcode) {
        this.name = name;
        this.quantity = quantity;
        this.price = price;
        this.barcode = barcode;
    }

    public double getTotalPrice() {
        return quantity * price;
    }

    @Override
    public String toString() {
        return name + " x" + quantity + " @ $" + price + " = $" + String.format("%.2f", getTotalPrice()) +
                (barcode.isEmpty() ? "" : " (Barcode: " + barcode + ")");
    }
}

public class oop_project extends JFrame {
    private ArrayList<Item> items = new ArrayList<>();
    private JComboBox<String> nameBox;
    private JTextField quantityField, priceField, barcodeField, taxField, discountField;
    private JTextArea receiptArea;
    private double subTotal = 0;

    public oop_project() {
        setTitle("Supermarket Billing System");
        setSize(600, 700);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        String[] popularItems = {"Milk", "Bread", "Eggs", "Rice", "Oil", "Sugar", "Salt", "Chicken", "Apple", "Soap"};
        nameBox = new JComboBox<>(popularItems);
        nameBox.setEditable(true);

        quantityField = new JTextField();
        priceField = new JTextField();
        barcodeField = new JTextField();
        taxField = new JTextField("0");
        discountField = new JTextField("0");

        JPanel inputPanel = new JPanel(new GridLayout(8, 2, 5, 5));
        inputPanel.add(new JLabel("Item Name:"));
        inputPanel.add(nameBox);
        inputPanel.add(new JLabel("Quantity:"));
        inputPanel.add(quantityField);
        inputPanel.add(new JLabel("Price per item:"));
        inputPanel.add(priceField);
        inputPanel.add(new JLabel("Barcode (optional):"));
        inputPanel.add(barcodeField);
        inputPanel.add(new JLabel("Tax Rate (%):"));
        inputPanel.add(taxField);
        inputPanel.add(new JLabel("Discount ($):"));
        inputPanel.add(discountField);

        JButton addButton = new JButton("Add Item");
        JButton generateButton = new JButton("Generate Bill");
        JButton printButton = new JButton("Print Receipt");

        inputPanel.add(addButton);
        inputPanel.add(generateButton);

        receiptArea = new JTextArea();
        receiptArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(receiptArea);

        JPanel bottomPanel = new JPanel();
        bottomPanel.add(printButton);

        add(inputPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);

        addButton.addActionListener(e -> addItem());
        generateButton.addActionListener(e -> generateBill());
        printButton.addActionListener(e -> printReceipt());
    }

    private void addItem() {
        try {
            String name = (String) nameBox.getSelectedItem();
            String quantityText = quantityField.getText().trim();
            String priceText = priceField.getText().trim();
            String barcode = barcodeField.getText().trim();

            if (name == null || name.isEmpty())
                throw new Exception("Item name is empty.");
            if (quantityText.isEmpty() || priceText.isEmpty())
                throw new Exception("Quantity or Price is empty.");

            int quantity = Integer.parseInt(quantityText);
            double price = Double.parseDouble(priceText);

            if (quantity <= 0 || price < 0)
                throw new Exception("Quantity must be > 0 and Price >= 0.");

            Item item = new Item(name, quantity, price, barcode);
            items.add(item);

            double totalItemPrice = item.getTotalPrice();
            subTotal += totalItemPrice;

            receiptArea.append(item + "\n");

            quantityField.setText("");
            priceField.setText("");
            barcodeField.setText("");
            nameBox.requestFocus();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Invalid input: " + ex.getMessage());
        }
    }

    private void generateBill() {
        try {
            double taxRate = Double.parseDouble(taxField.getText());
            double discount = Double.parseDouble(discountField.getText());

            double taxAmount = subTotal * taxRate / 100;
            double total = subTotal + taxAmount - discount;

            receiptArea.append("\n---------------------------\n");
            receiptArea.append("Subtotal: $" + String.format("%.2f", subTotal) + "\n");
            receiptArea.append("Tax: $" + String.format("%.2f", taxAmount) + "\n");
            receiptArea.append("Discount: $" + String.format("%.2f", discount) + "\n");
            receiptArea.append("Total: $" + String.format("%.2f", total) + "\n");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Enter valid tax/discount values.");
        }
    }

    private void printReceipt() {
        try {
            boolean done = receiptArea.print();
            if (done) {
                JOptionPane.showMessageDialog(this, "Receipt Printed Successfully");
            } else {
                JOptionPane.showMessageDialog(this, "Print Cancelled");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error Printing: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new oop_project().setVisible(true));
    }
}
