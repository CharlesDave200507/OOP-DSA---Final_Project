package ui;

import controller.ProductController;
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;
import model.ProductManager;
import java.util.logging.Logger;
import java.util.logging.Level;


public class Main {
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (ClassNotFoundException | InstantiationException | IllegalAccessException | UnsupportedLookAndFeelException ex) {
            Logger.getLogger(Main.class.getName()).log(Level.SEVERE, "Error setting System Look and Feel", ex);
        }

        ProductManager productManager = new ProductManager();
        productManager.loadProduct();

        ProductController controller = new ProductController(productManager);
        
        java.awt.EventQueue.invokeLater(() -> {
            MainForm view = new MainForm(controller);
            
            controller.setView(view);
            view.addWindowListener(new java.awt.event.WindowAdapter() {
                @Override
                public void windowClosing(java.awt.event.WindowEvent windowEvent) {
                    productManager.saveProducts();
                    System.exit(0);
                }
            });
            view.setVisible(true);
        });
    }
}