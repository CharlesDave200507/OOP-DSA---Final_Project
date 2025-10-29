package model;

import java.io.Serializable;
import java.time.LocalDate;

public class Product implements Serializable{
    private String productId;
    private String name;
    private String added; 
    private String sold;  
    private String status;     
    private static final long serialVersionUID = 1L; 

    public Product(){
        this.status = "Low on Stock";
        setAdded();
    }

    public String getProductId() {
        return productId;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAdded() {
        return added;
    }

    public void setAdded() {
        LocalDate now = LocalDate.now();
        this.added = now.toString();
    }

    public String getSold() {
        return sold;
    }

    public void setSold(String sold) {
        this.sold = sold;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Product{" + "productId=" + productId + ", name=" + name + ", added=" + added + ", sold=" + sold + ", status=" + status + '}';
    }   
}