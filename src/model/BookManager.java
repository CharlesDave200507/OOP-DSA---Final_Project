package model;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.logging.Level;
import java.util.logging.Logger;
import util.IdGenerator;


public class BookManager {
    private static final String FILE_NAME = "library_checkout.ser";
    private HashMap<String, Book> books;

    public BookManager() {
        books = new HashMap<>(); 
        loadBooks(); 
    }

    public void addBook(Book book) {
        if (book == null) {
            return;
        }

       
        String dateString = book.getDateBorrowed();
        int year = LocalDate.now().getYear(); 

        try {
            String[] parts = dateString.split("/");
            if (parts.length == 3) {
                year = Integer.parseInt(parts[2]);
            }
        } catch (Exception e) {
            Logger.getLogger(BookManager.class.getName()).log(Level.WARNING, "Could not parse year from dateBorrowed, using current year.", e);
        }

        String barcode = IdGenerator.generateNewBarcode(year);
        while (books.containsKey(barcode)) {
            barcode = IdGenerator.generateNewBarcode(year);
        }
        
        book.setBarcode(barcode);
        books.put(barcode, book);
    }
    
    public Book deleteTask(String barcode){
        return books.remove(barcode); 
    }

    public Book findBook(String barcode) {
        return books.get(barcode);
    }
    
    public HashMap<String, Book> findAll(){
        return books;
    }
    
 
    public boolean updateBook(Book updatedBook) {
        if (books.containsKey(updatedBook.getBarcode())) {
            books.put(updatedBook.getBarcode(), updatedBook);
            return true;
        }
        return false;
    }

    public void setBook(Book book){
        books.replace(book.getBarcode(), book);
    }
    
    public void loadBooks(){
        try(FileInputStream fis = new FileInputStream(this.FILE_NAME);
            ObjectInputStream ois = new ObjectInputStream(fis)){
            
            Object readObj = ois.readObject();
            this.books = (HashMap<String, Book>) readObj;
            
        } catch (IOException | ClassNotFoundException e) {
            if (!e.getMessage().contains("No such file")) {
                Logger.getLogger(BookManager.class.getName()).log(Level.SEVERE, "Error loading books.", e);
            }
        }
    }
    
    public int saveBooks(){
        int errorCode = 0;
        try(FileOutputStream fos = new FileOutputStream(this.FILE_NAME);
            ObjectOutputStream oos = new ObjectOutputStream(fos)){
            
            oos.writeObject(books);  
            
        }catch(IOException e){
            errorCode = 1;
            Logger.getLogger(BookManager.class.getName()).log(Level.SEVERE, "Error saving books.", e);
        }
        return errorCode;
    }
}