
package main;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

import model.Loan;
import model.Installment;

import service.LoanService;
import service.ReportService;

import dao.LoanDAO;
import dao.InstallmentDAO;

import util.InputValidator;
import util.FileManager;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("======================================");
        System.out.println("       LOAN EMI REPAYMENT PLANNER");
        System.out.println("======================================");

        try {

            // Database setup
            LoanDAO loanDAO = new LoanDAO();
            InstallmentDAO installmentDAO = new InstallmentDAO();

            loanDAO.createTable();
            installmentDAO.createTable();

            // Accept borrower details
            System.out.print("Enter Borrower Name: ");
            String name = sc.nextLine();

            if (!InputValidator.isValidName(name)) {
                System.out.println("Invalid borrower name.");
                return;
            }

            System.out.print("Enter Loan Amount: ");
            BigDecimal principal = new BigDecimal(sc.nextLine());

            if (!InputValidator.isValidPrincipal(principal)) {
                System.out.println("Invalid loan amount.");
                return;
            }

            System.out.print("Enter Annual Interest Rate (%): ");
            BigDecimal rate = new BigDecimal(sc.nextLine());

            if (!InputValidator.isValidInterestRate(rate)) {
                System.out.println("Invalid interest rate.");
                return;
            }

            System.out.print("Enter Loan Tenure (months): ");
            int months = Integer.parseInt(sc.nextLine());

            if (!InputValidator.isValidTenure(months)) {
                System.out.println("Invalid loan tenure.");
                return;
            }

            System.out.print("Enter Loan Start Date (yyyy-mm-dd): ");
            LocalDate startDate = LocalDate.parse(sc.nextLine());

            // Create Loan object
            Loan loan = new Loan(
                    name,
                    principal,
                    rate,
                    months,
                    startDate
            );

            // Generate repayment schedule
            LoanService loanService = new LoanService();

            ArrayList<Installment> installments =
                    loanService.generateSchedule(loan);

            // Save loan in database
            int loanId = loanDAO.saveLoan(loan);

            if (loanId == -1) {
                System.out.println("Loan could not be saved.");
                return;
            }

            // Save installments in database
            installmentDAO.saveInstallments(installments);

            // Display repayment schedule
            System.out.println("\n===== REPAYMENT SCHEDULE =====");

            for (Installment installment : installments) {

                System.out.println("\nInstallment Number: "
                        + installment.getInstallmentNumber());

                System.out.println("Due Date: "
                        + installment.getDueDate());

                System.out.println("EMI: Rs. "
                        + installment.getEmiAmount());

                System.out.println("Principal: Rs. "
                        + installment.getPrincipalComponent());

                System.out.println("Interest: Rs. "
                        + installment.getInterestComponent());

                System.out.println("Closing Balance: Rs. "
                        + installment.getClosingBalance());
            }

            // Generate repayment report
            ReportService reportService = new ReportService();

            reportService.generateReport(loan, installments);

            // Export CSV report
            FileManager fileManager = new FileManager();

            fileManager.exportSchedule(installments);

            System.out.println("\nLoan repayment plan generated successfully!");

        } catch (NumberFormatException e) {

            System.out.println("Please enter valid numeric values.");

        } catch (java.time.format.DateTimeParseException e) {

            System.out.println("Invalid date. Use yyyy-mm-dd format.");

        } catch (Exception e) {

            System.out.println("Error: " + e.getMessage());

        } finally {

            sc.close();
        }
    }
}
