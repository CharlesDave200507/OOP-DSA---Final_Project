package ui;

import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;
import model.Book;
/**
 * Custom TableModel to display Book objects in a JTable.
 */
public class BookTableModel extends AbstractTableModel {
    private List<Book> books;
    private final String[] COLUMN_NAMES = {"Book Barcode", "Description", "Date Borrowed", "Due Date", "Status"};
    
    public BookTableModel() {
        this.books = new ArrayList<>();
    }

    public Book getBookAt(int row) {
        return books.get(row);
    }

    @Override
    public int getRowCount() {
        return this.books.size();
    }

    @Override
    public int getColumnCount() {
        return this.COLUMN_NAMES.length;
    }

    @Override
    public String getColumnName(int column) {
        return COLUMN_NAMES[column];
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Book book = books.get(rowIndex);
        // Using switch expression is modern Java and clear
        return switch (columnIndex) {
            case 0 ->  book.getBarcode();
            case 1 ->  book.getDescription();
            case 2 -> book.getDateBorrowed();
            case 3 -> book.getDueDate();
            case 4 ->  book.getStatus();
            default ->  null;
        };
    }
    
    /**
     * Replaces the list of books in the model and fires an update event.
     * @param books The new list of Book objects.
     */
    public void setBooks(List<Book> books){
        this.books = books;
        fireTableDataChanged();
    }
    
    public String getBarcode(int rowIndex){
        return books.get(rowIndex).getBarcode();
    }
}