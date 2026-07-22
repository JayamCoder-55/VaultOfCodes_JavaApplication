package com.feepayerapp.ui;

import com.feepayerapp.dao.StudentDAO;
import com.feepayerapp.model.Student;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class LedgerPanel extends JPanel {
    private DefaultTableModel tableModel;
    private StudentDAO dao;

    public LedgerPanel(StudentDAO dao) {
        this.dao = dao;
        setLayout(new BorderLayout());

        tableModel = new DefaultTableModel(new String[]{"Roll No", "Name", "Course", "Total Fee", "Paid Fee", "Pending Dues"}, 0);
        JTable table = new JTable(tableModel);

        JButton btnRefresh = new JButton("Refresh Records");
        btnRefresh.addActionListener(e -> loadData());

        add(new JScrollPane(table), BorderLayout.CENTER);
        add(btnRefresh, BorderLayout.SOUTH);
    }

    public void loadData() {
        tableModel.setRowCount(0);
        try {
            List<Student> students = dao.getAllStudents();
            for (Student s : students) {
                tableModel.addRow(new Object[]{
                        s.getRollNo(), s.getName(), s.getCourse(),
                        s.getTotalFee(), s.getPaidFee(), s.getPendingDues()
                });
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Failed to load ledger: " + ex.getMessage());
        }
    }
}