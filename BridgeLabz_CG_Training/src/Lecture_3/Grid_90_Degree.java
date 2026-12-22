package Lecture_3;

public class Grid_90_Degree {

	public static void main(String[] args) {
		
		int[][] matrix = {
	            {1, 2, 3},  
	            {4, 5, 6},   
	            {7, 8, 9}    
	        };

	        int n = 3;

	        
	        for (int i = 0; i < n; i++) {
	            for (int j = i + 1; j < n; j++) {
	                int temp = matrix[i][j];
	                matrix[i][j] = matrix[j][i];
	                matrix[j][i] = temp;
	            }
	        }

	        
	        
	        for (int i = 0; i < n; i++) {
	            int left = 0;
	            int right = n - 1;

	            while (left < right) {
	                int temp = matrix[i][left];
	                matrix[i][left] = matrix[i][right];
	                matrix[i][right] = temp;

	                left++;
	                right--;
	            }
	        }

	        System.out.println("Rotated");

	        for (int i = 0; i < n; i++) {
	            for (int j = 0; j < n; j++) {
	                System.out.print(matrix[i][j] + " ");
	            }
	            System.out.println();
	        }

	}

}
