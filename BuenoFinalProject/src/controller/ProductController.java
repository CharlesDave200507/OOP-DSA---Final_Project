package controller;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import model.Product;
import model.ProductManager;
import ui.MainForm;

public class ProductController {
    private final ProductManager model;
    private MainForm view;
    
    public ProductController(ProductManager model) {
        this.model = model;
    }
    
    public void setView(MainForm view){
        this.view = view;
    }
    
    public void handleAddProduct(String productName, String soldQuantity) { 
        if (productName.trim().isEmpty() || soldQuantity.trim().isEmpty()) {
            return;
        }
        Product newProduct = new Product();
        newProduct.setName(productName);
        newProduct.setSold(soldQuantity);
        this.model.addProduct(newProduct);
        this.model.saveProducts();
        if (this.view != null) {
            this.view.refreshProductList();
        }
    }
    
    public boolean handleDeleteProduct(String id) {
        Product product = this.model.deleteProduct(id);
        if (product != null) {
            this.model.saveProducts();
            System.out.println("Deleted Product: " + product.getName());
            if (this.view != null) {
                this.view.refreshProductList();
            }
            return true;
        } else {
            System.out.println("Product not found");
            return false;
        }
    }

    public boolean handleUpdateProduct(String id, String productName, String soldQuantity, String status) {
             if (productName.trim().isEmpty() || soldQuantity.trim().isEmpty()
                || status.trim().isEmpty()) {
            return false;
        }
        Product existingProduct = this.model.findProduct(id);
        if (existingProduct == null) {
            return false;
        }
        existingProduct.setName(productName);
        existingProduct.setSold(soldQuantity);
        existingProduct.setStatus(status);
        this.model.saveProducts();
        if (this.view != null) {
            this.view.refreshProductList();
        }
        return true;
    }
    
    public List<Product> getAllProduct() {
       
        Collection<Product> productsFromMap = this.model.findAll().values();
        ArrayList<Product> productList = new ArrayList<>(productsFromMap);
        return productList;
    }

    public Product getProductDetails(String id) {
        return this.model.findProduct(id);
    }
}