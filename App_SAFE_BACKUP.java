// SAFE BACKUP VERSION - Use this if the main App.java causes crashes
// This version has simple loading without complex animations

package Micow_Cashier.ui;

import Micow_Cashier.manager.InventoryManager;
import Micow_Cashier.manager.RecipeManager;
import Micow_Cashier.manager.POSManager;
import Micow_Cashier.Controller.IngredientUsageController;
import Micow_Cashier.utils.IconManager;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Timer;
import java.util.TimerTask;
import java.util.ArrayList;
import java.lang.management.ManagementFactory;
import java.lang.management.MemoryMXBean;
import java.lang.management.MemoryUsage;
import javax.swing.plaf.basic.BasicScrollBarUI;

public class App_SAFE_BACKUP extends JFrame {
    // Simple loading indicator - no animations
    private JDialog loadingDialog;
    
    // Your existing fields here...
    private InventoryManager inventoryManager;
    private RecipeManager recipeManager;
    private POSManager posManager;
    private IngredientUsageController healthController;
    
    // UI References
    private OurProduct ourProductWindow;
    private IngredientUsageFrame costAnalysisWindow;
    private POSFrame posFrame;
    private BusinessInsights businessInsightsWindow;
    private SettingsPanel settingsWindow;
    private Inventory inventoryWindow;
    
    // Simple loading methods - no animations
    private void showLoadingIndicator(String message) {
        SwingUtilities.invokeLater(() -> {
            try {
                loadingDialog = new JDialog(this, "Loading...", false);
                loadingDialog.setSize(300, 100);
                loadingDialog.setLocationRelativeTo(this);
                loadingDialog.setDefaultCloseOperation(JDialog.DO_NOTHING_ON_CLOSE);
                
                JPanel panel = new JPanel(new BorderLayout());
                panel.setBorder(new EmptyBorder(20, 20, 20, 20));
                
                JLabel messageLabel = new JLabel(message, JLabel.CENTER);
                messageLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
                
                JProgressBar progressBar = new JProgressBar();
                progressBar.setIndeterminate(true);
                progressBar.setStringPainted(false);
                
                panel.add(messageLabel, BorderLayout.CENTER);
                panel.add(progressBar, BorderLayout.SOUTH);
                
                loadingDialog.add(panel);
                loadingDialog.setVisible(true);
            } catch (Exception e) {
                System.err.println("Error showing loading: " + e.getMessage());
            }
        });
    }
    
    private void hideLoadingIndicator() {
        SwingUtilities.invokeLater(() -> {
            try {
                if (loadingDialog != null) {
                    loadingDialog.dispose();
                    loadingDialog = null;
                }
            } catch (Exception e) {
                System.err.println("Error hiding loading: " + e.getMessage());
            }
        });
    }
    
    // Simple panel opening without SwingWorker
    private void openPOS() {
        try {
            showLoadingIndicator("Opening POS...");
            
            // Simple initialization
            if (inventoryManager == null) {
                inventoryManager = new InventoryManager();
            }
            if (recipeManager == null) {
                recipeManager = new RecipeManager();
            }
            if (posManager == null) {
                posManager = new POSManager(inventoryManager, recipeManager);
            }
            
            if (posFrame != null && !posFrame.isVisible()) {
                posFrame.setVisible(true);
                posFrame.toFront();
            } else {
                posFrame = new POSFrame(posManager);
                posFrame.setVisible(true);
            }
            
            hideLoadingIndicator();
        } catch (Exception e) {
            hideLoadingIndicator();
            JOptionPane.showMessageDialog(this, "Error opening POS: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    // Add other simple panel methods here...
}
