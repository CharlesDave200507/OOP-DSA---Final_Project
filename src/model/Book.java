package model;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;


public class Book implements Serializable {
    
    private String barcode;
    private String description;
    private String dateBorrowed;
    private String dueDate;
    private String status;
    private static final long serialVersionUID = 1L;
    
    public Book() {
        this.status = "Barrowed"; 
        this.dateBorrowed = LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")); 
    }

    public String getBarcode() {
        return barcode;
    }
    public void setBarcode(String barcode){ 
       this.barcode = barcode;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getDateBorrowed() {
        return dateBorrowed;
    }

  
    public void setDateBorrowed(String dateBorrowed) {
        this.dateBorrowed = dateBorrowed;
    }

    public String getDueDate() {
        return dueDate;
    }

    public void setDueDate(String dueDate) {
        this.dueDate = dueDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Book{" +
                "barcode='" + barcode + '\'' +
                ", description='" + description + '\'' +
                ", dateBorrowed=" + dateBorrowed +
                ", dueDate=" + dueDate +
                ", status='" + status + '\'' +
                '}';
    }
}