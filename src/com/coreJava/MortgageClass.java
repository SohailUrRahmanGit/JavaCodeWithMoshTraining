package com.coreJava;

import java.text.NumberFormat;

public class MortgageClass {
    private double principle;
    private double annualRate;
    private double years;

    private double mortageValue =  0;

    final static byte MONTHS_IN_YEAR = 12;
    final static byte PERCENT = 100;

   public MortgageClass(double principle, double annualRate, double years) {
       setPrinciple(principle);
       setAnnualRate(annualRate);
       setYears(years);
   }

   private void setPrinciple(double principle){
       if (principle <= 0)
           throw new IllegalArgumentException("Principal must be positive");
       this.principle = principle;
   }

   private void setAnnualRate(double annualRate){
       this.annualRate = annualRate;
   }

   private void setYears(double years) {
       this.years = years;
   }

   public void showCalculation() {
       printMortgage();
       printPaymentSchedule();
   }
    private void printMortgage() {
        calculateMortgage();
        String mortgageFormatted = NumberFormat.getCurrencyInstance().format(mortageValue);
        System.out.println();
        System.out.println("MORTGAGE");
        System.out.println("--------");
        System.out.println("Monthly Payments: " + mortgageFormatted);
    }

    private void printPaymentSchedule() {
        System.out.println();
        System.out.println("PAYMENT SCHEDULE");
        System.out.println("----------------");
        for (short month = 1; month <= years * MONTHS_IN_YEAR; month++) {
            double balance = calculateBalance((int) principle,(float) annualRate,(byte) years, month);
            System.out.println(NumberFormat.getCurrencyInstance().format(balance));
        }
    }

    private double calculateBalance(
            int principle,
            float annualRate,
            byte years,
            short numberOfPaymentsMade
    ) {
            float monthlyInterest = annualRate / PERCENT / MONTHS_IN_YEAR;
            float numberOfPayments = years * MONTHS_IN_YEAR;

            double balance = principle
                    * (Math.pow(1 + monthlyInterest, numberOfPayments) - Math.pow(1 + monthlyInterest, numberOfPaymentsMade))
                    / (Math.pow(1 + monthlyInterest, numberOfPayments) - 1);

            return balance;
        }

        private void calculateMortgage() {
            float monthlyInterest = (float) (annualRate / PERCENT / MONTHS_IN_YEAR);
            float numberOfPayments = (float) (years * MONTHS_IN_YEAR);

            mortageValue = principle
                    * (monthlyInterest * Math.pow(1 + monthlyInterest, numberOfPayments))
                    / (Math.pow(1 + monthlyInterest, numberOfPayments) - 1);

        }
}
