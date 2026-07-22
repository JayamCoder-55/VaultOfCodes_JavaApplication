package com.feepayerapp.ui;

import com.feepayerapp.dao.StudentDAO;
import com.feepayerapp.model.Student;

import javax.swing.*;
import java.awt.*;

public class PaymentPanel extends JPanel {
    private JTextField txtRoll, txtAmount;
    private JLabel lblStudentDetails, lblDues;
    private JComboBox<String> cbPayMode;
    private StudentDAO dao;
    private Student currentStudent = null;

    public PaymentPanel(StudentDAO dao) {
        this.dao = dao;
        setLayout(new GridBagLayout());
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        txtRoll = new JTextField(12);
        JButton btnFetch = new JButton("Fetch Dues");

        lblStudentDetails = new JLabel("Student: -");
        lblDues = new JLabel("Remaining Dues: $0.0");
        lblDues.setFont(new Font("SansSerif", Font.BOLD, 14));
        lblDues.setForeground(Color.RED);

        txtAmount = new JTextField(12);
        cbPayMode = new JComboBox<>(new String[]{"UPI / NetBanking", "Credit/Debit Card", "Cash", "Cheque"});

        JButton btnPay = new JButton("Process Payment");
        btnPay.setBackground(new Color(0, 123, 255));
        btnPay.setForeground(Color.WHITE);

        gbc.gridx = 0; gbc.gridy = 0; add(new JLabel("Roll Number:"), gbc);
        gbc.gridx = 1; add(txtRoll, gbc);
        gbc.gridx = 2; add(btnFetch, gbc);

        gbc.gridx = 0; gbc.gridy = 1; gbc.gridwidth = 3; add(lblStudentDetails, gbc);
        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 3; add(lblDues, gbc);

        gbc.gridwidth = 1;
        gbc.gridx = 0; gbc.gridy = 3; add(new JLabel("Pay Amount ($):"), gbc);
        gbc.gridx = 1; add(txtAmount, gbc);

        gbc.gridx = 0; gbc.gridy = 4; add(new JLabel("Payment Mode:"), gbc);
        gbc.gridx = 1; add(cbPayMode, gbc);

        gbc.gridx = 0; gbc.gridy = 5; gbc.gridwidth = 2; add(btnPay, gbc);

        btnFetch.addActionListener(e -> fetch());
        btnPay.addActionListener(e -> pay());
    }

    private void fetch() {
        try {
            String roll = txtRoll.getText().trim();
            currentStudent = dao.getStudentByRoll(roll);
            if (currentStudent != null) {
                lblStudentDetails.setText("Student: " + currentStudent.getName() + " (" + currentStudent.getCourse() + ")");
                lblDues.setText("Remaining Dues: $" + String.format("%.2f", currentStudent.getPendingDues()));
            } else {
                JOptionPane.showMessageDialog(this, "Student Not Found.");
                lblStudentDetails.setText("Student: -");
                lblDues.setText("Remaining Dues: $0.0");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }

    private void pay() {
        if (currentStudent == null) {
            JOptionPane.showMessageDialog(this, "Please fetch student details first.");
            return;
        }

        try {
            double amount = Double.parseDouble(txtAmount.getText().trim());
            if (amount <= 0 || amount > currentStudent.getPendingDues()) {
                JOptionPane.showMessageDialog(this, "Invalid payment amount.");
                return;
            }

            dao.processPayment(currentStudent.getRollNo(), amount, (String) cbPayMode.getSelectedItem());
            JOptionPane.showMessageDialog(this, "Payment Successful!");
            txtAmount.setText("");
            fetch(); // Refresh view
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error processing payment: " + ex.getMessage());
        }
    }
}