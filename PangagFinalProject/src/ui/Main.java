package ui;

import controller.SchoolController; 
import model.SchoolManager;
import java.awt.event.WindowEvent;
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;
import java.util.logging.Logger;
import java.util.logging.Level;

public class Main {
    public static void main(String[] args) {
        
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (ClassNotFoundException | InstantiationException | IllegalAccessException | UnsupportedLookAndFeelException ex) {
        
            Logger.getLogger(Main.class.getName()).log(Level.SEVERE, "Error setting system Look and Feel", ex);
        }

        
        SchoolManager attendanceManager = new SchoolManager(); 

        
        SchoolController controller = new SchoolController(attendanceManager); 

        
        java.awt.EventQueue.invokeLater(() -> {
            
            MainForm view = new MainForm(controller);
            
            controller.setView(view); 

            
            view.addWindowListener(new java.awt.event.WindowAdapter() {
                @Override
                public void windowClosing(WindowEvent e) {
                    attendanceManager.saveRecords();
                    System.exit(0);
                }
            });

            
            view.setVisible(true);
        });
    }
}