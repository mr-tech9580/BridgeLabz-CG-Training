package Lecture_2;

import java.util.*;

public class Three_Factor_Loan_Approval {

	public static void main(String[] args) {
		
		 int score = 780;
	     double income = 900000;
	     double debt = 32;

	     String result;

	     if (score < 600) {
	    	 result = "Rejected";
	     }
	     else if (score >= 750 && debt <= 40) {
             result = "Approved (Prime 9.0%)";
	     }
        else if (score >= 600 && score <= 749 && debt <= 35 && income >= 400000) {
        	result = "Approved (Standard 11.5%)";
	    }
        else {
            result = "Manual Review";
        }

        System.out.println("Loan Decision: " + result);

	}

}
