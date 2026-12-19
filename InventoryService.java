package service;

import java.util.ArrayList;
import model.Product;

public class InventoryService {

    private ArrayList<Product> products = new ArrayList<>();

    public boolean addProduct(Product product) {

        if (searchProduct(product.getProductId()) != null) {
            return false;
        }

        products.add(product);
        return true;
    }

    public ArrayList<Product> getAllProducts() {
        return products;
    }

    public Product searchProduct(String id) {

        for (Product p : products) {

            if (p.getProductId().equalsIgnoreCase(id)) {
                return p;
            }
        }

        return null;
    }

    public boolean updateProduct(String id, String name,
                                 String category, int quantity,
                                 double unitPrice) {

        Product p = searchProduct(id);

        if (p != null) {

            p.setProductName(name);
            p.setCategory(category);
            p.setQuantity(quantity);
            p.setUnitPrice(unitPrice);

            return true;
        }

        return false;
    }

    public boolean deleteProduct(String id) {

        Product p = searchProduct(id);

        if (p != null) {
            products.remove(p);
            return true;
        }

        return false;
    }
}
