/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package ui;

import controller.SchoolController;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.TableColumnModel;
import model.School;

/**
 *
 * @author jheso
 */
public class MainForm extends javax.swing.JFrame {

    private final SchoolController controller; 
    private final SchoolTableModel tableModel;
    private String selectedSchoolId; 
    private String saveMode;

    
    public MainForm(SchoolController controller) {
        this.controller = controller;
        this.tableModel = new SchoolTableModel();   
                
        initComponents();
        setUpDefaultDisplay();
        
        setupListTable();
        setUpRowSelectionListener();        
        
        refreshSchoolList(); 
    }

    private void setUpDefaultDisplay(){
        this.jLabelout.setVisible(false); 
        this.jLabelstatus.setVisible(false); 
        
        this.jTextAreaout.setVisible(false);
        this.jTextAreastatus.setVisible(false);
        
        // Clear all fields
        this.jTextAreaname.setText("");
        this.jTextAreain.setText("");
        this.jTextAreaout.setText("");
        this.jTextAreastatus.setText("");
        
        this.buttondelete.setEnabled(false);
        this.saveMode = "ADD";
        this.buttonsave.setLabel("Save"); 
    }
    
    private void setupListTable() {
        jTable1.setModel(tableModel);
        jTable1.getTableHeader().setReorderingAllowed(false);
        jTable1.setAutoCreateColumnsFromModel(true);
        jTable1.createDefaultColumnsFromModel();
        setupTableColumnWidths();
    }
    
    public void refreshSchoolList(){
        String savedSelectedId = this.selectedSchoolId; 
        System.out.println("Selected Record ID:" + savedSelectedId);
                
        List<School> schools = controller.getAllSchool();
        for (School school : schools) {
            System.out.println(school);
        }
        
        this.tableModel.setSchool(schools);
        
        if (savedSelectedId != null) {
            int newModelRow = -1;
            for (int i = 0; i < tableModel.getRowCount(); i++) {
                if (savedSelectedId.equals(tableModel.getSchoolAt(i).getId())) { 
                    newModelRow = i;
                    break;
                }
            }
            if (newModelRow != -1) {
                int newTableRow = jTable1.convertRowIndexToView(newModelRow);
                jTable1.setRowSelectionInterval(newTableRow, newTableRow);                
            } else {
                this.selectedSchoolId = null;
                setUpDefaultDisplay();
            }
        }
    }
    
    private void setupTableColumnWidths(){
        TableColumnModel columnModel = jTable1.getColumnModel();

        columnModel.getColumn(0).setPreferredWidth(70); columnModel.getColumn(0).setWidth(90); columnModel.getColumn(0).setMinWidth(70);
        columnModel.getColumn(1).setPreferredWidth(200);
        columnModel.getColumn(2).setPreferredWidth(70); columnModel.getColumn(2).setWidth(120); columnModel.getColumn(2).setMinWidth(70);
        columnModel.getColumn(3).setPreferredWidth(70); columnModel.getColumn(3).setMaxWidth(70); columnModel.getColumn(3).setMinWidth(70);
        columnModel.getColumn(4).setPreferredWidth(50); columnModel.getColumn(4).setMaxWidth(70); columnModel.getColumn(4).setMinWidth(50);
    
        jTable1.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_LAST_COLUMN);
    }
    
    private void setUpRowSelectionListener(){
        jTable1.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int selectedRow = jTable1.getSelectedRow();
                if (selectedRow != -1) {
                    int modelRow = jTable1.convertRowIndexToModel(selectedRow);
                    
                    String schoolId = this.tableModel.getSchoolId(modelRow); 
                    School selectedSchool = controller.getSchoolDetails(schoolId); 
                    displaySelectedRecord(selectedSchool);
                } else {
                    if (this.selectedSchoolId != null) {
                        setUpDefaultDisplay();
                        this.selectedSchoolId = null;
                    }
                }
            }
        });         
    }
    
    private void displaySelectedRecord(School school){
        this.jTextAreaname.setText(school.getName()); 
        this.jTextAreain.setText(school.getIn());  
        this.jTextAreaout.setText(school.getOut());        
        this.jTextAreastatus.setText(school.getRole());
        
        this.selectedSchoolId = school.getId(); 
        
        this.jLabelout.setVisible(true);
        this.jTextAreaout.setVisible(true);
        this.jLabelin.setVisible(true);
        this.jTextAreain.setVisible(true);
        this.jLabelstatus.setVisible(true);
        this.jTextAreastatus.setVisible(true);
        
        this.buttondelete.setEnabled(true);
        this.saveMode = "UPDATE";
        this.buttonsave.setLabel("UPDATE"); 
        System.out.println("SaveMode:" + saveMode);
    }
    
    private void saveSchool(){ 
        String name = this.jTextAreaname.getText().trim();
        String in = this.jTextAreain.getText().trim(); 
        String out = this.jTextAreaout.getText().trim();
        String status = this.jTextAreastatus.getText().trim();
        
        boolean success = false;

        if (this.saveMode.equalsIgnoreCase("ADD")) {
            if (name.isEmpty() || in.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Name and IN time/date are required to record attendance (Clock In).", "Add Record", JOptionPane.WARNING_MESSAGE);
                return;
            }
            controller.handleSchool(name, in, out); 
            success = true;
            JOptionPane.showMessageDialog(this, "Clock In Successfully Recorded", "Add Record", JOptionPane.INFORMATION_MESSAGE);
            
        } else if(this.saveMode.equalsIgnoreCase("UPDATE")){
            if (name.isEmpty() || in.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Name and IN time/date are required for Update", "Update Record", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            boolean res = controller.handleUpdateSchool(this.selectedSchoolId, name, in, out, status);
            
            if (res) {
                JOptionPane.showMessageDialog(this, "Attendance Successfully Updated", "Update Record", JOptionPane.INFORMATION_MESSAGE);
                success = true;
            } else {
                JOptionPane.showMessageDialog(this, "An error occurred while updating the record. Check if ID exists.", "Update Record", JOptionPane.ERROR_MESSAGE);
            }
        }       
        
        if (success) {
            this.jTable1.clearSelection();
            this.selectedSchoolId = null;
            setUpDefaultDisplay(); 
            refreshSchoolList(); 
        }       
    }
    
    private void deleteSchool(){
        if (this.selectedSchoolId != null) {
            int confirmDeletion = JOptionPane.showConfirmDialog(
                        this, 
                        "Are you sure you want to delete this attendance record? This cannot be undone.",
                        "Confirm Record Deletion", 
                        JOptionPane.YES_NO_OPTION,
                        JOptionPane.WARNING_MESSAGE);
            if (confirmDeletion == JOptionPane.YES_OPTION) {
                boolean success = controller.handleDeleteSchool(this.selectedSchoolId);
                if (success) {
                    JOptionPane.showMessageDialog(this, "Attendance Record Successfully Deleted", "Record Deletion", JOptionPane.INFORMATION_MESSAGE);
                    this.jTable1.clearSelection();
                    this.selectedSchoolId = null;
                    setUpDefaultDisplay();
                    refreshSchoolList(); 
                } else { 
                    JOptionPane.showMessageDialog(this, "An error occurred while deleting the record", "Record Deletion", JOptionPane.ERROR_MESSAGE);
                }
            }
        }
    }    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jLabelname = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTextAreaname = new javax.swing.JTextArea();
        jLabelin = new javax.swing.JLabel();
        jScrollPanein = new javax.swing.JScrollPane();
        jTextAreain = new javax.swing.JTextArea();
        jScrollPaneout = new javax.swing.JScrollPane();
        jTextAreaout = new javax.swing.JTextArea();
        jLabelout = new javax.swing.JLabel();
        jLabelstatus = new javax.swing.JLabel();
        jScrollPane5 = new javax.swing.JScrollPane();
        jTextAreastatus = new javax.swing.JTextArea();
        jPanel3 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        buttonsave = new java.awt.Button();
        buttondelete = new java.awt.Button();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(204, 204, 204));

        jLabel1.setFont(new java.awt.Font("Arial Rounded MT Bold", 1, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(51, 204, 0));
        jLabel1.setText("School Management System");

        jPanel2.setBackground(new java.awt.Color(255, 255, 204));
        jPanel2.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Information", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 12))); // NOI18N
        jPanel2.setForeground(new java.awt.Color(255, 255, 255));

        jLabelname.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabelname.setText("Name");

        jTextAreaname.setColumns(20);
        jTextAreaname.setRows(5);
        jScrollPane2.setViewportView(jTextAreaname);

        jLabelin.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabelin.setText("IN");

        jTextAreain.setColumns(20);
        jTextAreain.setRows(5);
        jScrollPanein.setViewportView(jTextAreain);

        jTextAreaout.setColumns(20);
        jTextAreaout.setRows(5);
        jScrollPaneout.setViewportView(jTextAreaout);

        jLabelout.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabelout.setText("OUT");

        jLabelstatus.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabelstatus.setText("Role");

        jTextAreastatus.setColumns(20);
        jTextAreastatus.setRows(5);
        jScrollPane5.setViewportView(jTextAreastatus);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabelname)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabelin)
                    .addComponent(jScrollPanein, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(51, 51, 51)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPaneout, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabelout)
                    .addComponent(jScrollPane5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabelstatus))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabelname)
                    .addComponent(jLabelstatus))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jScrollPane5, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabelin)
                    .addComponent(jLabelout))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jScrollPanein, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jScrollPaneout, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(14, Short.MAX_VALUE))
        );

        jTable1.setBackground(new java.awt.Color(102, 102, 102));
        jTable1.setForeground(new java.awt.Color(255, 255, 255));
        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "ID", "NAME", "IN", "OUT", "ROLE"
            }
        ));
        jScrollPane1.setViewportView(jTable1);

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1)
                .addContainerGap())
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 307, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 6, Short.MAX_VALUE))
        );

        buttonsave.setLabel("SAVE");
        buttonsave.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                buttonsaveActionPerformed(evt);
            }
        });

        buttondelete.setLabel("DELETE");
        buttondelete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                buttondeleteActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(173, 173, 173)
                .addComponent(jLabel1)
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(46, 46, 46)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(buttonsave, javax.swing.GroupLayout.PREFERRED_SIZE, 87, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(buttondelete, javax.swing.GroupLayout.PREFERRED_SIZE, 87, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(69, Short.MAX_VALUE))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(52, 52, 52)
                        .addComponent(buttonsave, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(45, 45, 45)
                        .addComponent(buttondelete, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void buttonsaveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_buttonsaveActionPerformed
        System.out.println("Button Clicked");
        saveSchool();
    }//GEN-LAST:event_buttonsaveActionPerformed

    private void buttondeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_buttondeleteActionPerformed
 System.out.println("Delete is clicked!");
        deleteSchool();        // TODO add your handling code here:
    }//GEN-LAST:event_buttondeleteActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private java.awt.Button buttondelete;
    private java.awt.Button buttonsave;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabelin;
    private javax.swing.JLabel jLabelname;
    private javax.swing.JLabel jLabelout;
    private javax.swing.JLabel jLabelstatus;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane5;
    private javax.swing.JScrollPane jScrollPanein;
    private javax.swing.JScrollPane jScrollPaneout;
    private javax.swing.JTable jTable1;
    private javax.swing.JTextArea jTextAreain;
    private javax.swing.JTextArea jTextAreaname;
    private javax.swing.JTextArea jTextAreaout;
    private javax.swing.JTextArea jTextAreastatus;
    // End of variables declaration//GEN-END:variables
}
