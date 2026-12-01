
package service;

import java.math.BigDecimal;
import java.time.LocalDate;

import model.Payment;
import model.Installment;

public class PaymentService {

    public Payment makePayment(Installment installment,
                               BigDecimal amountPaid) {

        if (amountPaid == null ||
                amountPaid.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException(
                    "Payment amount must be greater than zero."
            );
        }

        if (installment.getStatus().equals("PAID")) {
            throw new IllegalArgumentException(
                    "This installment is already paid."
            );
        }

        if (amountPaid.compareTo(installment.getEmiAmount()) < 0) {
            throw new IllegalArgumentException(
                    "Insufficient payment. Please pay the full EMI."
            );
        }

        Payment payment = new Payment(
                installment.getInstallmentId(),
                amountPaid,
                LocalDate.now()
        );

        installment.setStatus("PAID");

        return payment;
    }
}
