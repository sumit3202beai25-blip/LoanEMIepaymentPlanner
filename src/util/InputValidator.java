
package util;

import java.math.BigDecimal;

public class InputValidator {

    public static boolean isValidName(String name) {
        return name != null && name.trim().matches("[a-zA-Z ]+");
    }

    public static boolean isValidPrincipal(BigDecimal principal) {
        return principal != null &&
                principal.compareTo(BigDecimal.ZERO) > 0;
    }

    public static boolean isValidInterestRate(BigDecimal rate) {
        return rate != null &&
                rate.compareTo(BigDecimal.ZERO) >= 0 &&
                rate.compareTo(new BigDecimal("100")) <= 0;
    }

    public static boolean isValidTenure(int months) {
        return months > 0 && months <= 360;
    }

    public static boolean isValidPayment(BigDecimal amount) {
        return amount != null &&
                amount.compareTo(BigDecimal.ZERO) > 0;
    }
}
