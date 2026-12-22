package Lecture_3;
import java.util.*;

public class Spiral_Clockwise {

	public static void main(String[] args) {
		
		 int[][] matrix = {
		            {1, 2, 3},
		            {4, 5, 6},
		            {7, 8, 9}
		        };
		 
		 int top = 0;
		 int bottom = 2;
	     int left = 0;
	     int right = 2;
	       
	     ArrayList<Integer> spiral = new ArrayList<>();

	     while (top <= bottom && left <= right) {
	    	 
	    	 //left-----right
            for (int i = left; i <= right; i++) {
                spiral.add(matrix[top][i]);
            }
            top++;

            // top ----- bottom
            for (int i = top; i <= bottom; i++) {
                spiral.add(matrix[i][right]);
            }
            right--;

            // right ----- left
            if (top <= bottom) {
                for (int i = right; i >= left; i--) {
                    spiral.add(matrix[bottom][i]);
                }
                bottom--;
            }

            //  bottom ----- top
            if (left <= right) {
                for (int i = bottom; i >= top; i--) {
                    spiral.add(matrix[i][left]);
                }
                left++;
            }
	     }

	     System.out.println(spiral);


	}

}
