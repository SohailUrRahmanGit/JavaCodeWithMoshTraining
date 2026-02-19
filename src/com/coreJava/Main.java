package com.coreJava;

import java.text.NumberFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.Scanner;


public class Main {

    public static void main(String[] args) {

        int principal = (int) (ScannerClass.readNumber("Principal: ", 1000, 1_000_000));
        float annualInterest = (float) (ScannerClass.readNumber("Annual Interest Rate: ", 1, 30));
        byte years = (byte) (ScannerClass.readNumber("Period (Years): ", 1, 30));

        MortgageClass m1 = new MortgageClass(principal,annualInterest,years);
        m1.showCalculation();
    }

}


//public class Main {
//    public static void main(String[] args) {
//
//        Employee employee = new Employee(50_0000, 50);
//
//        int wage = employee.calculateWage(10);
//        System.out.println(wage);
//        System.out.println("Total No of employees : " +Employee.totalEmployees);
//
//
//        String [] subjects = {"English", "Maths", "Science", "Social"};
//
//        TextBox textBox1 = new TextBox();
//        textBox1.setText("What is OOP programming");
//
//
//
//        TextBox textBox2 = new TextBox();
//        textBox2.setText("what is Java");
//
//        Student student1 = new Student();
//        student1.setId("01");
//        student1.setName("Suraiya Laraib");
//        student1.setClassStudyingIn("Grade 2");
//        student1.setAge(7);
//        student1.setSubjects(subjects);
//
//        System.out.println(student1);
//
//        Student student2 = new Student();
//        student2.setId("02");
//        student2.setName("Nayera Ruaan");
//        student2.setClassStudyingIn("Pre KG");
//        student2.setAge(3);
//        student2.setSubjects(subjects);
//
//        final byte totalMonths = 12;
//        double principal = 0;
//        double years = 0;
//        double annualRate = 0;
//
//        Scanner scan = new Scanner(System.in);
//        System.out.println("Motorgage Calculater");
//
//        do {
//            System.out.println("Enter your Principle");
//            principal = scan.nextDouble();
//        } while (!(principal > 1) || !(principal <= 500000));
//
//        do {
//            System.out.println("Enter you period");
//            years = scan.nextDouble();
//        } while (!(years > 1) || !(years <= 12));
//
//        do {
//            System.out.println("Enter your rate of interest");
//            annualRate = scan.nextDouble();
//        } while (!(annualRate >1 || !(annualRate < 100 )));
//
//        double monthlyRate = annualRate / totalMonths / 100;
//        int numberOfMonths = (int)years * totalMonths;
//
//        calculateEMI(principal, monthlyRate, numberOfMonths);
//        }
//
//    public static void calculateEMI(double principal, double monthlyRate, double numberOfMonths) {
//            double emi = (principal * monthlyRate *
//                    Math.pow(1 + monthlyRate, numberOfMonths)) /
//                    (Math.pow(1 + monthlyRate, numberOfMonths) - 1);
//
//            NumberFormat currency = NumberFormat.getCurrencyInstance();
//            String emiValue = currency.format(emi);
//            System.out.println(emiValue);
//        }
//    }