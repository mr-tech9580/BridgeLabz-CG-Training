package Lecture_2;

public class Smart_Thermostat {

	public static void main(String[] args) {
		
		 char season = 'S';
	        double temp = 26;
	        String mode;

	        if (season == 'S') {
	            if (temp > 28) {
	                mode = "High Cool";
	            }
	            else if (temp >= 23) {
	                mode = "Eco Cool";
	            }
	            else {
	                mode = "Fan Only";
	            }
	        }
	        else if (season == 'W') {
	            if (temp < 16) {
	                mode = "High Heat";
	            }
	            else if (temp <= 22) {
	                mode = "Eco Heat";
	            }
	            else {
	                mode = "Fan Only";
	            }
	        }
	        else {
	            mode = "Invalid Season";
	        }

	        String seasonName = (season == 'S') ? "Summer" : "Winter";

	        System.out.println("Season: " + seasonName + " | Temp: " + temp + " C -> Mode: " + mode);
	}

}
