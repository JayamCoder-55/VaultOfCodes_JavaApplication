package com.feepayerapp.ui;

import com.feepayerapp.dao.StudentDAO;

import javax.swing.*;

public class MainFrame extends JFrame {

    public MainFrame(StudentDAO dao) {
        setTitle("Student Fee Payer System (Modular)");
        setSize(750, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.addTab("Register Student", new RegisterPanel(dao));
        tabbedPane.addTab("Pay Dues", new PaymentPanel(dao));

        LedgerPanel ledgerPanel = new LedgerPanel(dao);
        tabbedPane.addTab("Student Ledger & Records", ledgerPanel);

        // Refresh ledger when switching tabs
        tabbedPane.addChangeListener(e -> {
            if (tabbedPane.getSelectedIndex() == 2) {
                ledgerPanel.loadData();
            }
        });

        add(tabbedPane);
    }
}