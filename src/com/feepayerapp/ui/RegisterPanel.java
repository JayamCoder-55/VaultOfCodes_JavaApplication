package com.feepayerapp.ui;

import com.feepayerapp.dao.StudentDAO;
import com.feepayerapp.model.Student;

import javax.swing.*;
import java.awt.*;

public class RegisterPanel extends JPanel{
    private JTextField txtRoll, txtName, txtCourse, txtFee;
    private StudentDAO dao;

    public RegisterPanel(StudentDAO dao) {
        this.dao = dao;
        setLayout(new GridBagLayout());
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        txtRoll = new JTextField(15);
        txtName = new JTextField(15);
        txtCourse = new JTextField(15);
        txtFee = new JTextField(15);

        JButton btnRegister = new JButton("Register Student");
        btnRegister.setBackground(new Color(40, 167, 69));
        btnRegister.setForeground(Color.WHITE);

        gbc.gridx = 0; gbc.gridy = 0; add(new JLabel("Roll Number:"), gbc);
        gbc.gridx = 1; add(txtRoll, gbc);

        gbc.gridx = 0; gbc.gridy = 1; add(new JLabel("Full Name:"), gbc);
        gbc.gridx = 1; add(txtName, gbc);

        gbc.gridx = 0; gbc.gridy = 2; add(new JLabel("Course / Dept:"), gbc);
        gbc.gridx = 1; add(txtCourse, gbc);

        gbc.gridx = 0; gbc.gridy = 3; add(new JLabel("Total Annual Fee ($):"), gbc);
        gbc.gridx = 1; add(txtFee, gbc);

        gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 2;
        add(btnRegister, gbc);

        btnRegister.addActionListener(e -> register());
    }

    private void register() {
        try {
            String roll = txtRoll.getText().trim();
            String name = txtName.getText().trim();
            String course = txtCourse.getText().trim();
            double fee = Double.parseDouble(txtFee.getText().trim());

            if (roll.isEmpty() || name.isEmpty() || course.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all fields.");
                return;
            }

            dao.addStudent(new Student(roll, name, course, fee, 0.0));
            JOptionPane.showMessageDialog(this, "Student Registered Successfully!");

            txtRoll.setText(""); txtName.setText(""); txtCourse.setText(""); txtFee.setText("");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid Fee Amount.");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }
}
