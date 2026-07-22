package com.feepayerapp;

import com.feepayerapp.dao.StudentDAO;
import com.feepayerapp.ui.MainFrame;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            
            StudentDAO dao = new StudentDAO();
            dao.initDatabase(); // Initialize MySQL tables

            SwingUtilities.invokeLater(() -> new MainFrame(dao).setVisible(true));
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Startup Error: " + e.getMessage());
        }
    }
}