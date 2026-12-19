package model;

public class Product extends Item {
    private String productId;
    private int quantity;
    private double unitPrice;

    public Product(String productId, String productName,
                   String category, int quantity,
                   double unitPrice) {

        super(productName, category);

        this.productId = productId;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
    }

    public String getProductId() {
        return productId;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public void setUnitPrice(double unitPrice) {
        this.unitPrice = unitPrice;
    }

    @Override
    public void displayDetails() {
        System.out.println("Product ID: " + productId);
        System.out.println("Product Name: " + getProductName());
        System.out.println("Category: " + getCategory());
        System.out.println("Quantity: " + quantity);
        System.out.println("Unit Price: " + unitPrice);
    }
}
