package model;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.HashMap;
import java.util.logging.Level;
import java.util.logging.Logger;
import util.IdGenerator;

public class ProductManager {
    private HashMap<String, Product> products;
    private final String FILE_PATH = "productslist.ser"; 

    public ProductManager() {
        products = new HashMap<>(); 
    }
    
    public void addProduct(Product product) {
        if (products == null) { 
            products = new HashMap<>();
        }
        
       
        String s = "0000"; 
        try {
          
            s = product.getSold().substring(0, 4);
        } catch (Exception e) {
            System.err.println("Warning: Cannot parse date for ID generation, using '0000'.");
        }
        
        String id = IdGenerator.generateId(Integer.parseInt(s));
        
        while (products.containsKey(id)) {
            id = IdGenerator.generateId(Integer.parseInt(s));
        }
        
        product.setProductId(id);
        products.put(id, product);
    }
     
    public Product deleteProduct(String id) {
        if (products == null) return null;
        return products.remove(id);
    }
    
    public Product findProduct(String id) {
        if (products == null) return null;
        return products.get(id);
    }
    
    public HashMap<String, Product> findAll() {
        if (products == null) {
            products = new HashMap<>(); 
        }
        return products;
    }
    
    public void setProduct(Product product){
        if (products != null) {
            products.replace(product.getProductId(), product);
        }
    }
    
    public void loadProduct() {
        
        try (FileInputStream fis = new FileInputStream(FILE_PATH);
             ObjectInputStream ois = new ObjectInputStream(fis)) {
            
            Object readObj = ois.readObject();
            this.products = (HashMap<String, Product>) readObj;
            
        } catch (IOException e) {
        
            this.products = new HashMap<>();
        } catch (ClassNotFoundException e) {
            Logger.getLogger(ProductManager.class.getName()).log(Level.SEVERE, "Class not found during deserialization.", e);
            this.products = new HashMap<>(); 
        } 
    }
    
    public int saveProducts() {
        if (products == null) return 0;
        
        int errorCode = 0; 
   
        try (FileOutputStream fos = new FileOutputStream(this.FILE_PATH);
             ObjectOutputStream oos = new ObjectOutputStream(fos)) {
            
            oos.writeObject(products);
            
        } catch (IOException e) {
            errorCode = 1;
            Logger.getLogger(ProductManager.class.getName()).log(Level.SEVERE, null, e);
        }
        return errorCode;
    }
}