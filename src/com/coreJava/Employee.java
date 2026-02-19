package com.coreJava;

public class Employee {
    private int baseSalary;
    public int hourlyRate;

    public static int totalEmployees = 0;

    public Employee(int baseSalary, int hourlyRate) {
        setBaseSalary(baseSalary);
        setHourlyRate(hourlyRate);
        totalEmployees++;
    }

    public static void totalEmployees(){
        System.out.println(totalEmployees);
    }

    private void setBaseSalary(int baseSalary) {
        if (baseSalary <= 0)
           throw new IllegalArgumentException("Salary cannot be 0 or less");
        this.baseSalary = baseSalary;
    }

    public int getBaseSalary () {
        return baseSalary;
    }

    private  int getHourlyRate() {
        return hourlyRate;
    }

    private void setHourlyRate(int hourlyRate) {
        if (hourlyRate <= 0)
            throw new IllegalArgumentException("Hourly rate cannot be 0 or less");
        this.hourlyRate = hourlyRate;
    }

    public int calculateWage() {
        return baseSalary + hourlyRate ;
    }

    public int calculateWage(int extraHours) {
        return baseSalary + (hourlyRate * extraHours);
    }



}
