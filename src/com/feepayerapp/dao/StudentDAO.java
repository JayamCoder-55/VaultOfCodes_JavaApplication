package com.feepayerapp.dao;

import com.feepayerapp.config.databaseConnection;
import com.feepayerapp.model.Student;

import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class StudentDAO {
    public void initDatabase() throws SQLException {
        try (Connection conn = databaseConnection.getConnection();
             Statement stmt = conn.createStatement()) {

            stmt.execute("CREATE TABLE IF NOT EXISTS students (" +
                    "student_id INT AUTO_INCREMENT PRIMARY KEY, " +
                    "roll_no VARCHAR(50) UNIQUE NOT NULL, " +
                    "name VARCHAR(100) NOT NULL, " +
                    "course VARCHAR(50) NOT NULL, " +
                    "total_fee DOUBLE NOT NULL, " +
                    "paid_fee DOUBLE DEFAULT 0.0)");

            stmt.execute("CREATE TABLE IF NOT EXISTS transactions (" +
                    "txn_id INT AUTO_INCREMENT PRIMARY KEY, " +
                    "roll_no VARCHAR(50) NOT NULL, " +
                    "amount DOUBLE NOT NULL, " +
                    "payment_mode VARCHAR(50) NOT NULL, " +
                    "txn_date VARCHAR(50) NOT NULL)");
        }
    }

    public void addStudent(Student student) throws SQLException {
        String sql = "INSERT INTO students (roll_no, name, course, total_fee) VALUES (?, ?, ?, ?)";
        try (Connection conn = databaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, student.getRollNo());
            pstmt.setString(2, student.getName());
            pstmt.setString(3, student.getCourse());
            pstmt.setDouble(4, student.getTotalFee());
            pstmt.executeUpdate();
        }
    }

    public Student getStudentByRoll(String rollNo) throws SQLException {
        String sql = "SELECT name, course, total_fee, paid_fee FROM students WHERE roll_no = ?";
        try (Connection conn = databaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, rollNo);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return new Student(
                        rollNo,
                        rs.getString("name"),
                        rs.getString("course"),
                        rs.getDouble("total_fee"),
                        rs.getDouble("paid_fee")
                );
            }
        }
        return null;
    }

    public void processPayment(String rollNo, double amount, String mode) throws SQLException {
        String updateStudentSql = "UPDATE students SET paid_fee = paid_fee + ? WHERE roll_no = ?";
        String insertTxnSql = "INSERT INTO transactions (roll_no, amount, payment_mode, txn_date) VALUES (?, ?, ?, ?)";

        try (Connection conn = databaseConnection.getConnection()) {
            conn.setAutoCommit(false);
            try (PreparedStatement pstmtUpdate = conn.prepareStatement(updateStudentSql);
                 PreparedStatement pstmtTxn = conn.prepareStatement(insertTxnSql)) {

                pstmtUpdate.setDouble(1, amount);
                pstmtUpdate.setString(2, rollNo);
                pstmtUpdate.executeUpdate();

                String dateStr = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());
                pstmtTxn.setString(1, rollNo);
                pstmtTxn.setDouble(2, amount);
                pstmtTxn.setString(3, mode);
                pstmtTxn.setString(4, dateStr);
                pstmtTxn.executeUpdate();

                conn.commit();
            } catch (SQLException e) {
                conn.rollback();
                throw e;
            }
        }
    }

    public List<Student> getAllStudents() throws SQLException {
        List<Student> list = new ArrayList<>();
        String sql = "SELECT roll_no, name, course, total_fee, paid_fee FROM students";
        try (Connection conn = databaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Student(
                        rs.getString("roll_no"),
                        rs.getString("name"),
                        rs.getString("course"),
                        rs.getDouble("total_fee"),
                        rs.getDouble("paid_fee")
                ));
            }
        }
        return list;
    }
}
