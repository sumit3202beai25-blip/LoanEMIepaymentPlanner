
package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import database.DBConnection;
import model.Loan;

public class LoanDAO {

    public void createTable() {

        String sql = "CREATE TABLE IF NOT EXISTS loans (" +
                "loan_id INT AUTO_INCREMENT PRIMARY KEY, " +
                "borrower_name VARCHAR(100), " +
                "principal DECIMAL(15,2), " +
                "annual_interest_rate DECIMAL(5,2), " +
                "tenure_months INT, " +
                "start_date DATE, " +
                "emi_amount DECIMAL(15,2))";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.executeUpdate();
            System.out.println("Loans table created successfully.");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public int saveLoan(Loan loan) {

        String sql = "INSERT INTO loans " +
                "(borrower_name, principal, annual_interest_rate, " +
                "tenure_months, start_date, emi_amount) " +
                "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(
                     sql, PreparedStatement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, loan.getBorrowerName());
            ps.setBigDecimal(2, loan.getPrincipal());
            ps.setBigDecimal(3, loan.getAnnualInterestRate());
            ps.setInt(4, loan.getTenureMonths());
            ps.setDate(5, java.sql.Date.valueOf(loan.getStartDate()));
            ps.setBigDecimal(6, loan.getEmiAmount());

            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    int id = rs.getInt(1);
                    loan.setLoanId(id);
                    return id;
                }
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return -1;
    }
}
