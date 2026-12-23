package gr.aueb.cf.ch13;


import gr.aueb.cf.ch13.util.PaymentsUtil;
import java.math.BigDecimal;

public class PaymentsMain {

    public static void main(String[] args) {
        BigDecimal firstPayment = new BigDecimal("1000.2345678");
        BigDecimal secondPayment = new BigDecimal("500.1247893");

        BigDecimal roundedFirstPayment = PaymentsUtil.round(firstPayment, 2);
        BigDecimal roundedSecondPayment = PaymentsUtil.round(secondPayment, 2);
        System.out.println("Rounded First Payment: " + roundedFirstPayment);
        System.out.println("Rounded Second Payment: " + roundedSecondPayment);

        BigDecimal diff = PaymentsUtil.diff(firstPayment, secondPayment, 3);
        System.out.println("Diff: " + diff);
    }
}
