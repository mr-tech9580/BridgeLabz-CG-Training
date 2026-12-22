package Lecture_1;

import java.util.*;

public class Analog_Clock_Hand_Angle_Calculator {

	public static void main(String[] args) {
		 Scanner sc = new Scanner(System.in);

	        int hour = 3;
	        int minute = 30;

	        double hourAngle = (hour % 12) * 30 + minute * 0.5;
	        double minuteAngle = minute * 6;

	        double angle = Math.abs(hourAngle - minuteAngle);

	        if (angle > 180) {
	            angle = 360 - angle;
	        }

	        System.out.printf("Smaller Angle:%.2f degrees%n", angle);

	}

}
