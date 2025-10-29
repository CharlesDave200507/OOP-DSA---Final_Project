package ui;

import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;
import model.Product;

public class ProductTableModel extends AbstractTableModel {
    private List<Product> products;
    private final String[] COLUMN_NAMES = {"Product ID","Product Name", 
        "Date Added", "Date Sold", "Status"}; 

    public ProductTableModel(){
        this.products = new ArrayList<>();
    }
    
    @Override
    public int getRowCount() {
        return this.products.size();
    }

    @Override
    public int getColumnCount() {
        return this.COLUMN_NAMES.length;
    }

    @Override
    public String getColumnName(int index) {
      return COLUMN_NAMES[index]; 
    }
    
    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Product product = products.get(rowIndex);
        return switch (columnIndex) {
            case 0 -> product.getProductId();
            case 1 -> product.getName();
            case 2 -> product.getAdded();
            case 3 -> product.getSold();
            case 4 -> product.getStatus();
            default -> null;
        };
    }
    
        public void setProducts(List<Product> products){
        this.products = products;
        fireTableDataChanged();
    }
    
    public String getProductId(int rowIndex){
        return products.get(rowIndex).getProductId();
    }
}