package gr.aueb.cf.ch13.util;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class PaymentsUtil {

    private PaymentsUtil() {

    }

    /**
     * Rounds a BigDecimal value to the specified number of decimal places using HALF_UP rounding mode.
     *
     * @param value             the BigDecimal value to be rounded.
     * @param decimalPlaces     the number of decimal places to round to.
     * @return                  the rounded BigDecimal value if value is not null, BigDecimal.ZERO otherwise.
     */
    public static BigDecimal round(BigDecimal value, int decimalPlaces) {
        if (value == null) return BigDecimal.ZERO;
        return value.setScale(decimalPlaces, RoundingMode.HALF_UP);
    }

    /**
     * Calculates the difference between two BigDecimal values and rounds
     * the result to the specified number of decimal places using HALF_UP rounding mode.
     *
     * @param a                 the first BigDecimal value.
     * @param b                 the second BigDecimal value.
     * @param decimalPlaces     the number of decimal places to round to.
     * @return                  the rounded difference between b and a if both are not null, BigDecimal.ZERO otherwise.
     */
    public static BigDecimal diff(BigDecimal a, BigDecimal b, int decimalPlaces) {
        if (a == null || b == null) return BigDecimal.ZERO;
        return b.subtract(a).setScale(decimalPlaces, RoundingMode.HALF_UP);

    }
}
