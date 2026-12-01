package service;

import java.math.BigDecimal;

public class EMICalculator {

    public BigDecimal calculateEMI(BigDecimal principal,
                                   BigDecimal annualRate,
                                   int months) {

        BigDecimal monthlyRate = annualRate.divide(
                BigDecimal.valueOf(1200),
                10,
                java.math.RoundingMode.HALF_UP
        );

        if (annualRate.compareTo(BigDecimal.ZERO) == 0) {
            return principal.divide(
                    BigDecimal.valueOf(months),
                    2,
                    java.math.RoundingMode.HALF_UP
            );
        }
        BigDecimal onePlusRate = BigDecimal.ONE.add(monthlyRate);

        BigDecimal power = onePlusRate.pow(months);
        
        BigDecimal numerator = principal.multiply(monthlyRate).multiply(power);
        
        BigDecimal denominator = power.subtract(BigDecimal.ONE);
        
        return numerator.divide(
                denominator,
                2,
                java.math.RoundingMode.HALF_UP
        );
    }
}