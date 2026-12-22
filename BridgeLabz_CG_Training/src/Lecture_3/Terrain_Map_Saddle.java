package Lecture_3;

public class Terrain_Map_Saddle {

	public static void main(String[] args) {
		
		int[][] matrix = {
	            {3, 7, 8},
	            {9, 11, 13},
	            {15, 16, 17}
	        };

	        int n = 3;
	        boolean found = false;

	        for (int i = 0; i < n; i++) {

	            int min = matrix[i][0];
	            int col = 0;

	            for (int j = 1; j < n; j++) {
	                if (matrix[i][j] < min) {
	                    min = matrix[i][j];
	                    col = j;
	                }
	            }

	            boolean isSaddle = true;

	            for (int k = 0; k < n; k++) {
	                if (matrix[k][col] > min) {
	                    isSaddle = false;
	                    break;
	                }
	            }

	            if (isSaddle) {
	                System.out.println(
	                    "Saddle Point is " + min +
	                    " at (Row " + (i + 1) +
	                    ", Col " + (col + 1) + ")"
	                );

	                found = true;
	            }
	        }

	        if (!found) {
	            System.out.println("No Saddle Point Found");
	        }

	}

}
