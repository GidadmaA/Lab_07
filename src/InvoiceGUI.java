import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class InvoiceGUI {

    private JFrame frame;
    private JTextField titleField;
    private JTextArea addressArea;
    private JTextField productNameField;
    private JTextField unitPriceField;
    private JTextField quantityField;
    private JTextArea outputArea;
    private Invoice invoice;

    public InvoiceGUI() {
        invoice = new Invoice();
        createAndShowGUI();
    }

    private void createAndShowGUI() {
        frame = new JFrame("Lab07A_Invoice");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(700, 500);

        JPanel main = new JPanel();
        main.setLayout(new BorderLayout(5,5));

        JPanel top = new JPanel(new BorderLayout());
        JPanel titlePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        titlePanel.add(new JLabel("Title:"));
        titleField = new JTextField(invoice.toString(), 30);
        titleField.setText("INVOICE");
        titlePanel.add(titleField);
        top.add(titlePanel, BorderLayout.NORTH);

        JPanel addrPanel = new JPanel(new BorderLayout());
        addrPanel.add(new JLabel("Customer Address:"), BorderLayout.NORTH);
        addressArea = new JTextArea(3, 40);
        addrPanel.add(new JScrollPane(addressArea), BorderLayout.CENTER);
        top.add(addrPanel, BorderLayout.CENTER);

        main.add(top, BorderLayout.NORTH);

        JPanel center = new JPanel(new FlowLayout(FlowLayout.LEFT));
        center.setBorder(BorderFactory.createTitledBorder("Add Line Item"));

        center.add(new JLabel("Product Name:"));
        productNameField = new JTextField(10);
        center.add(productNameField);

        center.add(new JLabel("Unit Price:"));
        unitPriceField = new JTextField(6);
        center.add(unitPriceField);

        center.add(new JLabel("Quantity:"));
        quantityField = new JTextField(4);
        center.add(quantityField);

        JButton addButton = new JButton("Add Line Item");
        center.add(addButton);

        JButton showButton = new JButton("Show Invoice");
        center.add(showButton);

        main.add(center, BorderLayout.CENTER);

        outputArea = new JTextArea(15, 30);
        outputArea.setEditable(false);
        main.add(new JScrollPane(outputArea), BorderLayout.EAST);

        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                addLineItemFromFields();
            }
        });

        showButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updateInvoiceAndShow();
            }
        });

        frame.getContentPane().add(main);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private void addLineItemFromFields() {
        String name = productNameField.getText().trim();
        String priceText = unitPriceField.getText().trim();
        String qtyText = quantityField.getText().trim();

        if (name.isEmpty() || priceText.isEmpty() || qtyText.isEmpty()) {
            JOptionPane.showMessageDialog(frame, "Please fill product name, price and quantity.");
            return;
        }

        double price;
        int qty;
        try {
            price = Double.parseDouble(priceText);
            qty = Integer.parseInt(qtyText);
        } catch (NumberFormatException nfe) {
            JOptionPane.showMessageDialog(frame, "Price must be a number and quantity must be an integer.");
            return;
        }

        Product p = new Product(name, price);
        LineItem li = new LineItem(p, qty);
        invoice.addItem(li);

        productNameField.setText("");
        unitPriceField.setText("");
        quantityField.setText("");

        JOptionPane.showMessageDialog(frame, "Line item added.");
    }

    private void updateInvoiceAndShow() {
        invoice.setTitle(titleField.getText().trim());
        invoice.setCustomerAddress(addressArea.getText().trim());
        outputArea.setText(invoice.toString());
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new InvoiceGUI();
            }
        });
    }
}