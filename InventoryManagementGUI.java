package ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

import model.Product;
import service.InventoryService;

public class InventoryManagementGUI extends JFrame {

    private JTextField txtId;
    private JTextField txtName;
    private JTextField txtCategory;
    private JTextField txtQuantity;
    private JTextField txtPrice;

    private JButton btnAdd;
    private JButton btnUpdate;
    private JButton btnDelete;
    private JButton btnSearch;
    private JButton btnClear;

    private JTable productTable;
    private DefaultTableModel tableModel;

    private InventoryService inventoryService;

    public InventoryManagementGUI() {

        inventoryService = new InventoryService();

        setTitle("Inventory Management System");
        setSize(1100, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(
            new BorderLayout(10, 10)
        );

        JLabel heading = new JLabel(
            "INVENTORY MANAGEMENT SYSTEM",
            SwingConstants.CENTER
        );

        heading.setFont(
            new Font("Arial", Font.BOLD, 25)
        );

        mainPanel.add(heading, BorderLayout.NORTH);

      
        JPanel formPanel = new JPanel(
            new GridLayout(5, 2, 10, 15)
        );

        formPanel.setBorder(
            BorderFactory.createTitledBorder(
                "Product Information"
            )
        );

        formPanel.add(new JLabel("Product ID:"));
        txtId = new JTextField();
        formPanel.add(txtId);

        formPanel.add(new JLabel("Product Name:"));
        txtName = new JTextField();
        formPanel.add(txtName);

        formPanel.add(new JLabel("Category:"));
        txtCategory = new JTextField();
        formPanel.add(txtCategory);

        formPanel.add(new JLabel("Quantity:"));
        txtQuantity = new JTextField();
        formPanel.add(txtQuantity);

        formPanel.add(new JLabel("Unit Price:"));
        txtPrice = new JTextField();
        formPanel.add(txtPrice);

      
        String[] columns = {
            "Product ID",
            "Product Name",
            "Category",
            "Quantity",
            "Unit Price"
        };

        tableModel = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        productTable = new JTable(tableModel);

        JScrollPane scrollPane = new JScrollPane(productTable);

        scrollPane.setBorder(
            BorderFactory.createTitledBorder(
                "Product Records"
            )
        );

      
        JPanel centerPanel = new JPanel(
            new GridLayout(1, 2, 15, 15)
        );

        centerPanel.add(formPanel);
        centerPanel.add(scrollPane);

        mainPanel.add(centerPanel, BorderLayout.CENTER);

        // Button Panel

        JPanel buttonPanel = new JPanel(
            new GridLayout(1, 5, 10, 10)
        );

        btnAdd = new JButton("Add Product");
        btnUpdate = new JButton("Update");
        btnDelete = new JButton("Delete");
        btnSearch = new JButton("Search");
        btnClear = new JButton("Clear");

        buttonPanel.add(btnAdd);
        buttonPanel.add(btnUpdate);
        buttonPanel.add(btnDelete);
        buttonPanel.add(btnSearch);
        buttonPanel.add(btnClear);

        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);

    
        btnAdd.addActionListener(e -> addProduct());

        btnSearch.addActionListener(e -> searchProduct());

        btnUpdate.addActionListener(e -> updateProduct());

        btnDelete.addActionListener(e -> deleteProduct());

        btnClear.addActionListener(e -> clearFields());

        productTable.getSelectionModel()
            .addListSelectionListener(e -> {

                if (!e.getValueIsAdjusting()) {
                    loadSelectedProduct();
                }
            });

        setVisible(true);
    }

 
    private void addProduct() {

        if (!validateFields()) {
            return;
        }

        String id = txtId.getText().trim();
        String name = txtName.getText().trim();
        String category = txtCategory.getText().trim();

        int quantity = Integer.parseInt(
            txtQuantity.getText().trim()
        );

        double price = Double.parseDouble(
            txtPrice.getText().trim()
        );

        Product product = new Product(
            id, name, category, quantity, price
        );

        boolean added = inventoryService.addProduct(product);

        if (added) {

            refreshTable();

            JOptionPane.showMessageDialog(
                this,
                "Product added successfully!"
            );

            clearFields();

        } else {

            JOptionPane.showMessageDialog(
                this,
                "Product ID already exists!"
            );
        }
    }

 

    private void searchProduct() {

        String id = txtId.getText().trim();

        if (id.isEmpty()) {

            JOptionPane.showMessageDialog(
                this,
                "Please enter Product ID."
            );

            return;
        }

        Product product = inventoryService.searchProduct(id);

        if (product != null) {

            txtName.setText(product.getProductName());

            txtCategory.setText(product.getCategory());

            txtQuantity.setText(
                String.valueOf(product.getQuantity())
            );

            txtPrice.setText(
                String.valueOf(product.getUnitPrice())
            );

            JOptionPane.showMessageDialog(
                this,
                "Product found successfully!"
            );

        } else {

            JOptionPane.showMessageDialog(
                this,
                "Product not found!"
            );
        }
    }

    private void updateProduct() {

        if (!validateFields()) {
            return;
        }

        String id = txtId.getText().trim();
        String name = txtName.getText().trim();
        String category = txtCategory.getText().trim();

        int quantity = Integer.parseInt(
            txtQuantity.getText().trim()
        );

        double price = Double.parseDouble(
            txtPrice.getText().trim()
        );

        boolean updated = inventoryService.updateProduct(
            id, name, category, quantity, price
        );

        if (updated) {

            refreshTable();

            JOptionPane.showMessageDialog(
                this,
                "Product updated successfully!"
            );

            clearFields();

        } else {

            JOptionPane.showMessageDialog(
                this,
                "Product not found!"
            );
        }
    }

 

    private void deleteProduct() {

        String id = txtId.getText().trim();

        if (id.isEmpty()) {

            JOptionPane.showMessageDialog(
                this,
                "Please enter Product ID."
            );

            return;
        }

        Product product = inventoryService.searchProduct(id);

        if (product == null) {

            JOptionPane.showMessageDialog(
                this,
                "Product not found!"
            );

            return;
        }

        int choice = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to delete this product?",
            "Delete Confirmation",
            JOptionPane.YES_NO_OPTION
        );

        if (choice == JOptionPane.YES_OPTION) {

            inventoryService.deleteProduct(id);

            refreshTable();

            JOptionPane.showMessageDialog(
                this,
                "Product deleted successfully!"
            );

            clearFields();
        }
    }

  

    private void clearFields() {

        txtId.setText("");
        txtName.setText("");
        txtCategory.setText("");
        txtQuantity.setText("");
        txtPrice.setText("");

        productTable.clearSelection();
    }


    private boolean validateFields() {

        String id = txtId.getText().trim();
        String name = txtName.getText().trim();
        String category = txtCategory.getText().trim();
        String quantityText = txtQuantity.getText().trim();
        String priceText = txtPrice.getText().trim();

        if (id.isEmpty() || name.isEmpty() ||
            category.isEmpty() || quantityText.isEmpty() ||
            priceText.isEmpty()) {

            JOptionPane.showMessageDialog(
                this,
                "Please fill in all fields."
            );

            return false;
        }

        try {

            int quantity = Integer.parseInt(quantityText);

            double price = Double.parseDouble(priceText);

            if (quantity < 0) {

                JOptionPane.showMessageDialog(
                    this,
                    "Quantity cannot be negative."
                );

                return false;
            }

            if (!Double.isFinite(price) || price < 0) {

                JOptionPane.showMessageDialog(
                    this,
                    "Please enter a valid Unit Price."
                );

                return false;
            }

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                this,
                "Please enter valid Quantity and Unit Price."
            );

            return false;
        }

        return true;
    }

  

    private void refreshTable() {

        tableModel.setRowCount(0);

        for (Product p : inventoryService.getAllProducts()) {

            Object[] row = {
                p.getProductId(),
                p.getProductName(),
                p.getCategory(),
                p.getQuantity(),
                p.getUnitPrice()
            };

            tableModel.addRow(row);
        }
    }

    

    private void loadSelectedProduct() {

        int selectedRow = productTable.getSelectedRow();

        if (selectedRow >= 0) {

            txtId.setText(
                tableModel.getValueAt(selectedRow, 0).toString()
            );

            txtName.setText(
                tableModel.getValueAt(selectedRow, 1).toString()
            );

            txtCategory.setText(
                tableModel.getValueAt(selectedRow, 2).toString()
            );

            txtQuantity.setText(
                tableModel.getValueAt(selectedRow, 3).toString()
            );

            txtPrice.setText(
                tableModel.getValueAt(selectedRow, 4).toString()
            );
        }
    }
}
