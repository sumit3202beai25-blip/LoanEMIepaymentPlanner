
package service;

import java.math.BigDecimal;
import java.util.ArrayList;

import model.Loan;
import model.Installment;

public class ReportService {

    public void generateReport(Loan loan,
            ArrayList<Installment> installments) {

        BigDecimal totalInterest = BigDecimal.ZERO;
        BigDecimal totalPayable = BigDecimal.ZERO;
        BigDecimal totalPaid = BigDecimal.ZERO;

        int paidCount = 0;
        int pendingCount = 0;

        // Calculate report details
        for (Installment installment : installments) {

            totalInterest = totalInterest.add(
                    installment.getInterestComponent());

            totalPayable = totalPayable.add(
                    installment.getEmiAmount());

            if (installment.getStatus().equals("PAID")) {

                paidCount++;

                totalPaid = totalPaid.add(
                        installment.getEmiAmount());

            } else {

                pendingCount++;
            }
        }

        // Display repayment report
        System.out.println("\n================================");
        System.out.println("       REPAYMENT REPORT");
        System.out.println("================================");

        System.out.println("Borrower Name: "
                + loan.getBorrowerName());

        System.out.println("Loan Amount: "
                + loan.getPrincipal());

        System.out.println("Annual Interest Rate: "
                + loan.getAnnualInterestRate() + "%");

        System.out.println("Loan Tenure: "
                + loan.getTenureMonths() + " months");

        System.out.println("--------------------------------");

        System.out.println("Total Interest: "
                + totalInterest);

        System.out.println("Total Amount Payable: "
                + totalPayable);

        System.out.println("Total Amount Paid: "
                + totalPaid);

        System.out.println("Paid Installments: "
                + paidCount);

        System.out.println("Pending Installments: "
                + pendingCount);

        System.out.println("================================");
    }
}
