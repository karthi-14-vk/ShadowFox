import  java.awt.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

// Simple Product class
class Product {
    private String name;
    private String barcode;
    private String category;
    private double price;
    private int quantity;
    
    public Product(String name, String barcode, String category, double price, int quantity) {
        this.name = name;
        this.barcode = barcode;
        this.category = category;
        this.price = price;
        this.quantity = quantity;
    }
    
    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getBarcode() { return barcode; }
    public void setBarcode(String barcode) { this.barcode = barcode; }
    
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    
    public double getTotalValue() {
        return price * quantity;
    }
}

public class SimpleInventorySystem extends JFrame {
    private List<Product> productList;
    private DefaultTableModel tableModel;
    private JTable productTable;
    
    // Form components
    private JTextField nameField;
    private JTextField barcodeField;
    private JTextField categoryField;
    private JTextField priceField;
    private JTextField quantityField;
    private JLabel totalValueLabel;
    
    public SimpleInventorySystem() {
        productList = new ArrayList<>();
        initializeGUI();
        addSampleData();
        updateTable();
    }
    
    private void initializeGUI() {
        setTitle("📦 Simple Inventory Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        
        // Create main panels
        add(createTopPanel(), BorderLayout.NORTH);
        add(createCenterPanel(), BorderLayout.CENTER);
        add(createBottomPanel(), BorderLayout.SOUTH);
        
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }
    
    private JPanel createTopPanel() {
        JPanel topPanel = new JPanel(new GridBagLayout());
        topPanel.setBorder(BorderFactory.createTitledBorder("Add/Edit Product"));
        topPanel.setBackground(Color.LIGHT_GRAY);
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        
        // Product Name
        gbc.gridx = 0; gbc.gridy = 0;
        topPanel.add(new JLabel("Product Name:"), gbc);
        gbc.gridx = 1;
        nameField = new JTextField(15);
        topPanel.add(nameField, gbc);
        
        // Barcode
        gbc.gridx = 2; gbc.gridy = 0;
        topPanel.add(new JLabel("Barcode:"), gbc);
        gbc.gridx = 3;
        barcodeField = new JTextField(15);
        topPanel.add(barcodeField, gbc);
        
        // Category
        gbc.gridx = 0; gbc.gridy = 1;
        topPanel.add(new JLabel("Category:"), gbc);
        gbc.gridx = 1;
        categoryField = new JTextField(15);
        topPanel.add(categoryField, gbc);
        
        // Price
        gbc.gridx = 2; gbc.gridy = 1;
        topPanel.add(new JLabel("Price ($):"), gbc);
        gbc.gridx = 3;
        priceField = new JTextField(15);
        topPanel.add(priceField, gbc);
        
        // Quantity
        gbc.gridx = 0; gbc.gridy = 2;
        topPanel.add(new JLabel("Quantity:"), gbc);
        gbc.gridx = 1;
        quantityField = new JTextField(15);
        topPanel.add(quantityField, gbc);
        
        // Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout());
        
        JButton addButton = new JButton("➕ Add Product");
        addButton.setBackground(new Color(46, 204, 113));
        addButton.setForeground(Color.black);
        addButton.addActionListener(e -> addProduct());
        
        JButton updateButton = new JButton("✏️ Update Selected");
        updateButton.setBackground(new Color(52, 152, 219));
        updateButton.setForeground(Color.black);
        updateButton.addActionListener(e -> updateProduct());
        
        JButton deleteButton = new JButton("🗑️ Delete Selected");
        deleteButton.setBackground(new Color(231, 76, 60));
        deleteButton.setForeground(Color.black);
        deleteButton.addActionListener(e -> deleteProduct());
        
        JButton clearButton = new JButton("🧹 Clear Form");
        clearButton.addActionListener(e -> clearForm());
        
        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(clearButton);
        
        gbc.gridx = 0; gbc.gridy = 3;
        gbc.gridwidth = 4;
        topPanel.add(buttonPanel, gbc);
        
        return topPanel;
    }
    
    private JPanel createCenterPanel() {
        JPanel centerPanel = new JPanel(new BorderLayout());
        centerPanel.setBorder(BorderFactory.createTitledBorder("Product Inventory"));
        
        // Create table
        String[] columnNames = {"Name", "Barcode", "Category", "Price ($)", "Quantity", "Total Value ($)"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Make table read-only
            }
        };
        
        productTable = new JTable(tableModel);
        productTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        productTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                loadSelectedProduct();
            }
        });
        
        // Style the table
        productTable.setRowHeight(25);
        productTable.getTableHeader().setBackground(new Color(52, 73, 94));
        productTable.getTableHeader().setForeground(Color.black);
        productTable.setGridColor(Color.GRAY);
        productTable.setSelectionBackground(new Color(174, 214, 241));
        
        JScrollPane scrollPane = new JScrollPane(productTable);
        scrollPane.setPreferredSize(new Dimension(800, 300));
        centerPanel.add(scrollPane, BorderLayout.CENTER);
        
        return centerPanel;
    }
    
    private JPanel createBottomPanel() {
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        bottomPanel.setBorder(BorderFactory.createEtchedBorder());
        
        totalValueLabel = new JLabel("Total Stock Value: $0.00");
        totalValueLabel.setFont(new Font("Arial", Font.BOLD, 16));
        totalValueLabel.setForeground(new Color(46, 125, 50));
        
        bottomPanel.add(totalValueLabel);
        return bottomPanel;
    }
    
    private void addSampleData() {
        productList.add(new Product("iPhone 14", "123456789012", "Electronics", 999.99, 25));
        productList.add(new Product("Nike Shoes", "234567890123", "Sports", 129.99, 45));
        productList.add(new Product("Java Book", "345678901234", "Books", 49.99, 20));
        productList.add(new Product("Coffee", "456789012345", "Food", 24.99, 100));
        productList.add(new Product("Laptop", "567890123456", "Electronics", 1299.99, 15));
    }
    
    private void addProduct() {
        if (validateForm()) {
            try {
                Product newProduct = new Product(
                    nameField.getText().trim(),
                    barcodeField.getText().trim(),
                    categoryField.getText().trim(),
                    Double.parseDouble(priceField.getText().trim()),
                    Integer.parseInt(quantityField.getText().trim())
                );
                
                productList.add(newProduct);
                updateTable();
                clearForm();
                JOptionPane.showMessageDialog(this, "Product added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Please enter valid numbers for price and quantity.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private void updateProduct() {
        int selectedRow = productTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a product to update.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        if (validateForm()) {
            try {
                Product product = productList.get(selectedRow);
                product.setName(nameField.getText().trim());
                product.setBarcode(barcodeField.getText().trim());
                product.setCategory(categoryField.getText().trim());
                product.setPrice(Double.parseDouble(priceField.getText().trim()));
                product.setQuantity(Integer.parseInt(quantityField.getText().trim()));
                
                updateTable();
                clearForm();
                JOptionPane.showMessageDialog(this, "Product updated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Please enter valid numbers for price and quantity.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private void deleteProduct() {
        int selectedRow = productTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a product to delete.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        Product product = productList.get(selectedRow);
        int result = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to delete '" + product.getName() + "'?",
            "Confirm Deletion",
            JOptionPane.YES_NO_OPTION
        );
        
        if (result == JOptionPane.YES_OPTION) {
            productList.remove(selectedRow);
            updateTable();
            clearForm();
            JOptionPane.showMessageDialog(this, "Product deleted successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
        }
    }
    
    private void loadSelectedProduct() {
        int selectedRow = productTable.getSelectedRow();
        if (selectedRow != -1) {
            Product product = productList.get(selectedRow);
            nameField.setText(product.getName());
            barcodeField.setText(product.getBarcode());
            categoryField.setText(product.getCategory());
            priceField.setText(String.valueOf(product.getPrice()));
            quantityField.setText(String.valueOf(product.getQuantity()));
        }
    }
    
    private void updateTable() {
        tableModel.setRowCount(0); // Clear existing data
        
        double totalValue = 0;
        for (Product product : productList) {
            Object[] row = {
                product.getName(),
                product.getBarcode(),
                product.getCategory(),
                String.format("$%.2f", product.getPrice()),
                product.getQuantity(),
                String.format("$%.2f", product.getTotalValue())
            };
            tableModel.addRow(row);
            totalValue += product.getTotalValue();
        }
        
        totalValueLabel.setText(String.format("📊 Total Stock Value: $%.2f | Products: %d", totalValue, productList.size()));
    }
    
    private boolean validateForm() {
        if (nameField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Product name is required.", "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        if (barcodeField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Barcode is required.", "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        if (categoryField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Category is required.", "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        try {
            double price = Double.parseDouble(priceField.getText().trim());
            if (price < 0) {
                JOptionPane.showMessageDialog(this, "Price must be non-negative.", "Error", JOptionPane.ERROR_MESSAGE);
                return false;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please enter a valid price.", "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        try {
            int quantity = Integer.parseInt(quantityField.getText().trim());
            if (quantity < 0) {
                JOptionPane.showMessageDialog(this, "Quantity must be non-negative.", "Error", JOptionPane.ERROR_MESSAGE);
                return false;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please enter a valid quantity.", "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        return true;
    }
    
    private void clearForm() {
        nameField.setText("");
        barcodeField.setText("");
        categoryField.setText("");
        priceField.setText("");
        quantityField.setText("");
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                e.printStackTrace();
            }
            new SimpleInventorySystem();
        });
    }
}