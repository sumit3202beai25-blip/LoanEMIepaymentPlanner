
package service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.time.LocalDate;

import model.Loan;
import model.Installment;

public class LoanService {

    public ArrayList<Installment> generateSchedule(Loan loan) {

        ArrayList<Installment> installments = new ArrayList<>();

        EMICalculator emiCalculator = new EMICalculator();

        BigDecimal emi = emiCalculator.calculateEMI(
                loan.getPrincipal(),
                loan.getAnnualInterestRate(),
                loan.getTenureMonths()
        );

        loan.setEmiAmount(emi);

        BigDecimal openingBalance = loan.getPrincipal();

        BigDecimal monthlyRate = loan.getAnnualInterestRate().divide(
                BigDecimal.valueOf(1200),
                10,
                java.math.RoundingMode.HALF_UP
        );

        LocalDate startDate = loan.getStartDate();

        for (int i = 1; i <= loan.getTenureMonths(); i++) {

            BigDecimal interestComponent = openingBalance.multiply(monthlyRate)
                    .setScale(2, java.math.RoundingMode.HALF_UP);

            BigDecimal installmentEMI = emi;

            BigDecimal principalComponent = emi.subtract(interestComponent)
                    .setScale(2, java.math.RoundingMode.HALF_UP);

            // Adjust the final installment to clear the remaining balance
            if (i == loan.getTenureMonths()) {

                principalComponent = openingBalance;

                installmentEMI = principalComponent.add(interestComponent)
                        .setScale(2, java.math.RoundingMode.HALF_UP);
            }

            BigDecimal closingBalance = openingBalance.subtract(principalComponent)
                    .setScale(2, java.math.RoundingMode.HALF_UP);

            LocalDate dueDate = startDate.plusMonths(i);

            Installment installment = new Installment(
                    loan.getLoanId(),
                    i,
                    installmentEMI,
                    openingBalance,
                    principalComponent,
                    interestComponent,
                    closingBalance,
                    dueDate
            );

            installments.add(installment);

            openingBalance = closingBalance;
        }

        return installments;
    }
}
