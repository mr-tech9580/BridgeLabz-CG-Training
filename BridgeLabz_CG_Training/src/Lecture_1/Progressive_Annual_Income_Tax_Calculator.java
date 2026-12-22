package Lecture_1;

import java.util.*;

public class Progressive_Annual_Income_Tax_Calculator {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		double income = 1400000.00;
        double tax = 0;

        if (income > 1200000) {
            tax += (income - 1200000) * 0.15;
        }

        if (income > 700000) {
        	tax += Math.min(income - 700000, 500000) * 0.10;
        }
        
        if (income > 300000) {
        	tax += Math.min(income - 300000, 400000) * 0.05;
        }
        
        double cess = tax * 0.04;
        double totalTax = tax + cess;
        double takeHome = income - totalTax;

        System.out.printf("Base Tax : Rs %.2f%n", tax);
        System.out.printf("Cess (4%%): Rs %.2f%n", cess);
        System.out.printf("Total Tax : Rs %.2f%n", totalTax);
        System.out.printf("Net Take-Home : Rs %.2f%n", takeHome);

	}
	

}
