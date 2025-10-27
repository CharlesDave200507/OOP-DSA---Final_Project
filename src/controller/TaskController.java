package controller;


import java.util.ArrayList;
import java.util.Collection;
import java.time.LocalDate;
import java.util.List;
import model.Book;
import model.BookManager;
import ui.MainForm;


 
public class TaskController {
    private final BookManager model;
    private MainForm view; 

    public TaskController(BookManager model) {
        this.model = model;
    }


    public void setView(MainForm view) {
        this.view = view;
    }
        
    public void handleAddTask(String description, String dueDate){ 
    if (description.trim().isEmpty() || dueDate.trim().isEmpty()){
    return;
        }
    Book book = new Book();
    book.setDescription(description);
    book.setDueDate(dueDate);
  
    this.model.addBook(book);
    this.model.saveBooks();
    
    if (this.view != null){
    this.view.refreshBookList();
    }
    }  
    public boolean handleDeleteTask(String barcode){
       
        Book book = this.model.deleteTask(barcode); 
        if (book != null){
        this.model.saveBooks();
            System.out.println("Deleted Book: " + book);
            if (view != null) {
                this.view.refreshBookList();
            }
            return true;
        }else{
            System.out.println("Book not found");
            return  false;
        }
    }
    public boolean handleUpdateTask(String barcode, String description, String duedate,String status){
        if (description.trim().isEmpty()|| duedate.trim().isEmpty()|| status.trim().isEmpty()) {
            return false;
        }
        Book book = this.model.findBook(barcode);
        if (book == null) {
            return false;
        }
        book.setDescription(description);
        book.setDueDate(duedate);
        book.setStatus(status);
  
        boolean updated = this.model.updateBook(book);
        
        if (updated) {
            this.model.saveBooks();
        
            if (this.view != null) {
                this.view.refreshBookList();
            }
            return true;
        }
        return false;
    }
    public List<Book> getAllBook(){
    Collection<Book> booksFromMap = this.model.findAll().values();
    ArrayList<Book> bookList = new ArrayList<>(booksFromMap);
    return bookList;
    }
    
   public Book getBookDetails(String barcode){
   return this.model.findBook(barcode);
   } 
}