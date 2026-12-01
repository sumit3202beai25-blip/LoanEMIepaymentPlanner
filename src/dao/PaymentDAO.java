
package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import database.DBConnection;
import model.Payment;

public class PaymentDAO {

    public void createTable() {

        String sql = "CREATE TABLE IF NOT EXISTS payments (" +
                "payment_id INT AUTO_INCREMENT PRIMARY KEY, " +
                "installment_id INT, " +
                "amount_paid DECIMAL(15,2), " +
                "payment_date DATE, " +
                "FOREIGN KEY (installment_id) " +
                "REFERENCES installments(installment_id))";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.executeUpdate();
            System.out.println("Payments table created successfully.");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public void savePayment(Payment payment) {

        String sql = "INSERT INTO payments " +
                "(installment_id, amount_paid, payment_date) " +
                "VALUES (?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, payment.getInstallmentId());
            ps.setBigDecimal(2, payment.getAmountPaid());
            ps.setDate(3, java.sql.Date.valueOf(payment.getPaymentDate()));

            ps.executeUpdate();

            System.out.println("Payment saved successfully.");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
