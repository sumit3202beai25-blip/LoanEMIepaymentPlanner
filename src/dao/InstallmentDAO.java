
package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.ArrayList;

import database.DBConnection;
import model.Installment;

public class InstallmentDAO {

    public void createTable() {

        String sql = "CREATE TABLE IF NOT EXISTS installments (" +
                "installment_id INT AUTO_INCREMENT PRIMARY KEY, " +
                "loan_id INT, " +
                "installment_number INT, " +
                "emi_amount DECIMAL(15,2), " +
                "opening_balance DECIMAL(15,2), " +
                "principal_component DECIMAL(15,2), " +
                "interest_component DECIMAL(15,2), " +
                "closing_balance DECIMAL(15,2), " +
                "due_date DATE, " +
                "status VARCHAR(20), " +
                "FOREIGN KEY (loan_id) REFERENCES loans(loan_id))";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.executeUpdate();
            System.out.println("Installments table created successfully.");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public void saveInstallments(ArrayList<Installment> installments) {

        String sql = "INSERT INTO installments " +
                "(loan_id, installment_number, emi_amount, " +
                "opening_balance, principal_component, " +
                "interest_component, closing_balance, due_date, status) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            for (Installment installment : installments) {

                ps.setInt(1, installment.getLoanId());
                ps.setInt(2, installment.getInstallmentNumber());
                ps.setBigDecimal(3, installment.getEmiAmount());
                ps.setBigDecimal(4, installment.getOpeningBalance());
                ps.setBigDecimal(5, installment.getPrincipalComponent());
                ps.setBigDecimal(6, installment.getInterestComponent());
                ps.setBigDecimal(7, installment.getClosingBalance());
                ps.setDate(8, java.sql.Date.valueOf(installment.getDueDate()));
                ps.setString(9, installment.getStatus());

                ps.addBatch();
            }

            ps.executeBatch();

            System.out.println("Installment schedule saved successfully.");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
