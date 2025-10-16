package com.nesibesimsek;


import java.math.BigDecimal;
import java.math.RoundingMode;

public class MainTask5 {
        public static void main(String[] args) {


            double netPrice = 9.99;
            double vat = 0.23;
            double grossPrice = netPrice * (1 + vat);
            double totalGross = grossPrice * 10000;
            double extractedNet = totalGross / (1 + vat);

            System.out.println("=== Using double ===");
            System.out.println("Net price: " + netPrice);
            System.out.println("Gross price (1 pc): " + grossPrice);
            System.out.println("Total gross (10 000 pcs): " + totalGross);
            System.out.println("Extracted net from total: " + extractedNet);


            BigDecimal netBD = new BigDecimal("9.99");
            BigDecimal vatBD = new BigDecimal("0.23");
            BigDecimal one = BigDecimal.ONE;

            BigDecimal grossBD = netBD.multiply(one.add(vatBD));
            BigDecimal totalGrossBD = grossBD.multiply(new BigDecimal("10000"));
            BigDecimal extractedNetBD = totalGrossBD.divide(one.add(vatBD), 10, RoundingMode.HALF_UP);

            System.out.println("\n=== Using BigDecimal ===");
            System.out.println("Net price: " + netBD);
            System.out.println("Gross price (1 pc): " + grossBD.setScale(4, RoundingMode.HALF_UP));
            System.out.println("Total gross (10 000 pcs): " + totalGrossBD.setScale(2, RoundingMode.HALF_UP));
            System.out.println("Extracted net from total: " + extractedNetBD.setScale(2, RoundingMode.HALF_UP));


            System.out.println("\n=== Comparison ===");
            System.out.printf("double totalGross = %.10f%n", totalGross);
            System.out.println("BigDecimal totalGross = " + totalGrossBD.toPlainString());
        }
    }


