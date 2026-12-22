package Lecture_2;

import java.util.*;

public class Combined_Access_Rights_Checker {

	public static void main(String[] args) {
		
		 int code = 5;
		 

	        int view = 1;
	        int edit = 2;
	        int delete = 4;

	        String viewAccess = (code & view) != 0 ? "Yes" : "No";
	        String editAccess = (code & edit) != 0 ? "Yes" : "No";
	        String deleteAccess = (code & delete) != 0 ? "Yes" : "No";

	        System.out.println("Code " + code + " -> View: " + viewAccess +" | Edit: " + editAccess + " | Delete: " + deleteAccess);
	}

}
