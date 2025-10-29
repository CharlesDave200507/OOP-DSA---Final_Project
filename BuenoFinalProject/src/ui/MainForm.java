package ui;

import controller.ProductController;
import java.util.List;
import javax.swing.JOptionPane;
import model.Product;

public class MainForm extends javax.swing.JFrame {

    public MainForm(ProductController controller) {
        this.controller = controller;
        this.tableModel = new ProductTableModel();

        initComponents();
        setUpDefaultDisplay();

        setupListTable();
        setUpRowSelectionListener();

        refreshProductList();
    }

    private void setUpDefaultDisplay(){
        this.jLabelstatus.setVisible(false);
        this.jLabeladded.setVisible(false);
        this.jTextAreastatus.setVisible(false);
        this.jTextAreaadded.setVisible(false);
        
        this.jTextAreaadded.setEditable(false);

        this.jTextAreastatus.setText("");
        this.jTextAreaadded.setText("");
        this.jTextAreaproduct.setText("");
        this.jTextAreasolded.setText("");

        this.buttondelete1.setEnabled(false);
        this.saveMode = "ADD";
    }

    private void setupListTable() {
        jTable1.setModel(tableModel);
        jTable1.getTableHeader().setReorderingAllowed(false);
        jTable1.setAutoCreateColumnsFromModel(true);
        jTable1.createDefaultColumnsFromModel();
        setupTableColumnWidths();
    }

    public void refreshProductList(){
        String savedSelectedId = this.selectedProductId; 
        System.out.println("Selected product id:" + savedSelectedId);

        List<Product> products = controller.getAllProduct();
        
        this.tableModel.setProducts(products);

        if (savedSelectedId != null) {
            int newModelRow = -1;
            for (int i = 0; i < tableModel.getRowCount(); i++) {
                if (savedSelectedId.equals(tableModel.getProductId(i))) {
                    newModelRow = i;
                    break;
                }
            }
            if (newModelRow != -1) {
                int newTableRow = jTable1.convertRowIndexToView(newModelRow);
                jTable1.setRowSelectionInterval(newTableRow, newTableRow);
            } else {
                this.selectedProductId = null; 
                setUpDefaultDisplay();
            }
        }
    }
    
    private void setupTableColumnWidths(){
        javax.swing.table.TableColumnModel columnModel = jTable1.getColumnModel();

        columnModel.getColumn(0).setPreferredWidth(70);
        columnModel.getColumn(0).setMaxWidth(70);
        columnModel.getColumn(0).setMinWidth(70);

        columnModel.getColumn(1).setPreferredWidth(200);

        columnModel.getColumn(2).setPreferredWidth(70);
        columnModel.getColumn(2).setMaxWidth(70);
        columnModel.getColumn(2).setMinWidth(70);

        columnModel.getColumn(3).setPreferredWidth(70);
        columnModel.getColumn(3).setMaxWidth(70);
        columnModel.getColumn(3).setMinWidth(70);

        columnModel.getColumn(4).setPreferredWidth(50);
        columnModel.getColumn(4).setMaxWidth(70);
        columnModel.getColumn(4).setMinWidth(50);

        jTable1.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_LAST_COLUMN);
    }

    private void setUpRowSelectionListener(){
        jTable1.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int selectedRow = jTable1.getSelectedRow();
                if (selectedRow != -1) {
                    int modelRow = jTable1.convertRowIndexToModel(selectedRow);
                    String productId = this.tableModel.getProductId(modelRow);
                    Product selectedProduct = controller.getProductDetails(productId);
                    displaySelectedProduct(selectedProduct);
                } else {
                    setUpDefaultDisplay();
                }
            }
        });
    }

    private void displaySelectedProduct(Product product){
        this.jTextAreaproduct.setText(product.getName());
        this.jTextAreasolded.setText(product.getSold());
        this.selectedProductId = product.getProductId();
        this.jTextAreastatus.setText(product.getStatus());
        this.jTextAreaadded.setText(product.getAdded());

        this.jLabelstatus.setVisible(true);
        this.jLabeladded.setVisible(true);
        this.jTextAreaadded.setVisible(true);
        this.jTextAreastatus.setVisible(true);

        this.buttondelete1.setEnabled(true);
        this.saveMode = "UPDATE";
        System.out.println("SaveMode:" + saveMode);
    }

    private void addProduct(){
        String desc = this.jTextAreaproduct.getText();
        String deadline = this.jTextAreasolded.getText();
        String status = this.jTextAreastatus.getText();
        boolean success = false;
        
        if (this.saveMode.equalsIgnoreCase("ADD")) {
            if (desc.trim().isEmpty() || deadline.trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "All Fields are required", "Add Product", JOptionPane.WARNING_MESSAGE);
                return;
            }
            controller.handleAddProduct(desc, deadline);
            success = true;
            JOptionPane.showMessageDialog(this, "Product Successfully added", "Add Product", JOptionPane.INFORMATION_MESSAGE);
        } else if(this.saveMode.equalsIgnoreCase("UPDATE")){
            if (desc.trim().isEmpty() || deadline.trim().isEmpty() || status.trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "All Fields are required for update", "Update Product", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            boolean res = controller.handleUpdateProduct(this.selectedProductId, desc, deadline, status); // Corrected field name
            if (res) {
                JOptionPane.showMessageDialog(this, "Product Successfully Updated", "Update Product", JOptionPane.INFORMATION_MESSAGE);
                success = true;
            } else {
                JOptionPane.showMessageDialog(this, "An error occured while updating Product", "Update Product", JOptionPane.ERROR_MESSAGE);
            }
        }

        if (success) {
            this.jTable1.clearSelection();
            setUpDefaultDisplay();
            this.selectedProductId = null;
            refreshProductList();
        }
    }

    private void deleteProduct(){
        if (this.selectedProductId != null) { 
            int confirmDeletion = JOptionPane.showConfirmDialog(
                        this,
                        "Are you sure you want to delete this Product? This cannot be undone.",
                        "Confirm Product Deletion",
                        JOptionPane.YES_NO_OPTION,
                        JOptionPane.WARNING_MESSAGE);
            if (confirmDeletion == JOptionPane.YES_OPTION) {
                boolean success = controller.handleDeleteProduct(this.selectedProductId); 
                if (success) {
                    JOptionPane.showMessageDialog(this, "Product Successfully Deleted", "Product Deletion", JOptionPane.INFORMATION_MESSAGE);
                    this.jTable1.clearSelection();
                    setUpDefaultDisplay();
                    this.selectedProductId = null; 
                    refreshProductList();
                } else {
                    JOptionPane.showMessageDialog(this, "An error occured while deleting the Product", "Product Deletion", JOptionPane.ERROR_MESSAGE);
                }
            }
        }
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jPanel3 = new javax.swing.JPanel();
        jLabelproduct = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTextAreaproduct = new javax.swing.JTextArea();
        jLabeladded = new javax.swing.JLabel();
        jScrollPane3 = new javax.swing.JScrollPane();
        jTextAreaadded = new javax.swing.JTextArea();
        jLabelsolded = new javax.swing.JLabel();
        jScrollPanesolded = new javax.swing.JScrollPane();
        jTextAreasolded = new javax.swing.JTextArea();
        jLabelstatus = new javax.swing.JLabel();
        jScrollPane5 = new javax.swing.JScrollPane();
        jTextAreastatus = new javax.swing.JTextArea();
        buttonsave = new java.awt.Button();
        buttondelete1 = new java.awt.Button();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setPreferredSize(new java.awt.Dimension(800, 500));

        jPanel1.setBackground(new java.awt.Color(204, 51, 0));
        jPanel1.setPreferredSize(new java.awt.Dimension(820, 550));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 2, 36)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 0));
        jLabel1.setText("Product Inventory System");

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
                {null, null, null, null, null}
            },
            new String [] {
                "Product ID", "Product Name", "Date Added", "Date Solded", "Status"
            }
        ));
        jScrollPane1.setViewportView(jTable1);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 406, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        jLabelproduct.setText("Product Name");

        jTextAreaproduct.setColumns(20);
        jTextAreaproduct.setRows(5);
        jScrollPane2.setViewportView(jTextAreaproduct);

        jLabeladded.setText("Date Added");

        jTextAreaadded.setColumns(20);
        jTextAreaadded.setRows(5);
        jScrollPane3.setViewportView(jTextAreaadded);

        jLabelsolded.setText("Date Solded");

        jTextAreasolded.setColumns(20);
        jTextAreasolded.setRows(5);
        jScrollPanesolded.setViewportView(jTextAreasolded);

        jLabelstatus.setText("Status");

        jTextAreastatus.setColumns(20);
        jTextAreastatus.setRows(5);
        jScrollPane5.setViewportView(jTextAreastatus);

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(jLabelproduct)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 256, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabeladded)
                            .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 247, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabelsolded)
                            .addComponent(jScrollPanesolded, javax.swing.GroupLayout.PREFERRED_SIZE, 247, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabelstatus)
                            .addComponent(jScrollPane5, javax.swing.GroupLayout.PREFERRED_SIZE, 247, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(0, 38, Short.MAX_VALUE))))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabelproduct)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabeladded)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabelsolded)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPanesolded, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabelstatus)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane5, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(25, Short.MAX_VALUE))
        );

        buttonsave.setLabel("Added");
        buttonsave.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                buttonsaveActionPerformed(evt);
            }
        });

        buttondelete1.setLabel("Sold");
        buttondelete1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                buttondelete1ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(54, 54, 54)
                                .addComponent(buttonsave, javax.swing.GroupLayout.PREFERRED_SIZE, 81, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(25, 25, 25)
                                .addComponent(buttondelete1, javax.swing.GroupLayout.PREFERRED_SIZE, 81, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(0, 0, Short.MAX_VALUE))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addComponent(jLabel1)))
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, 378, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(buttonsave, javax.swing.GroupLayout.DEFAULT_SIZE, 49, Short.MAX_VALUE)
                            .addComponent(buttondelete1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                .addContainerGap(85, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 788, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(0, 6, Short.MAX_VALUE)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 535, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void buttondelete1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_buttondelete1ActionPerformed
        System.out.println("Delete is clicked!");
        deleteProduct();

    }//GEN-LAST:event_buttondelete1ActionPerformed

    private void buttonsaveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_buttonsaveActionPerformed
        System.out.println("Save is clicked!");
        addProduct();
        
        
    }//GEN-LAST:event_buttonsaveActionPerformed
   private ProductController controller;
    private ProductTableModel tableModel;
    private String selectedProductId; 
    private String saveMode;

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private java.awt.Button buttondelete1;
    private java.awt.Button buttonsave;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabeladded;
    private javax.swing.JLabel jLabelproduct;
    private javax.swing.JLabel jLabelsolded;
    private javax.swing.JLabel jLabelstatus;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane5;
    private javax.swing.JScrollPane jScrollPanesolded;
    private javax.swing.JTable jTable1;
    private javax.swing.JTextArea jTextAreaadded;
    private javax.swing.JTextArea jTextAreaproduct;
    private javax.swing.JTextArea jTextAreasolded;
    private javax.swing.JTextArea jTextAreastatus;
    // End of variables declaration//GEN-END:variables
}
