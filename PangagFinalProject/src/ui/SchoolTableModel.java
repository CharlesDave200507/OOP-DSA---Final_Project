package ui;

import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;
import model.School;


public class SchoolTableModel extends AbstractTableModel {
    private List<School> schools;
    private final String[] COLUMN_NAMES = {"ID", "Name", "In", "Out", "Role"};
    
    public SchoolTableModel() {
        this.schools = new ArrayList<>();
    }

    public School getSchoolAt(int row) {
        return schools.get(row);
    }

    @Override
    public int getRowCount() {
        return this.schools.size();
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
        School school = schools.get(rowIndex);
        
        return switch (columnIndex) {
            case 0 ->  school.getId();
            case 1 ->  school.getName();
            case 2 -> school.getIn();
            case 3 -> school.getOut();
            case 4 ->  school.getRole();
            default ->  null;
        };
    }
    
    public void setSchool(List<School> schools){
        this.schools = schools;
        fireTableDataChanged();
    }

    public String getSchoolId(int rowIndex){
        return schools.get(rowIndex).getId(); 
    }
}
