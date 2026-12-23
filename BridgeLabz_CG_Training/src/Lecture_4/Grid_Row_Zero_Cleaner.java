package Lecture_4;

public class Grid_Row_Zero_Cleaner {

	public static void main(String[] args) {
		
		 int[][] arr = {
		            {1, 1, 1},
		            {1, 0, 1},
		            {1, 1, 1}
		        };

		        int m = arr.length;
		        int n = arr[0].length;

		        boolean[] rz = new boolean[m];
		        boolean[] cz = new boolean[n];

		        
		        
		        for (int i = 0; i < m; i++) {
		            for (int j = 0; j < n; j++) {

		                if (arr[i][j] == 0) {
		                    rz[i] = true;
		                    cz[j] = true;
		                }
		            }
		        }

		        
		        
		        for (int i = 0; i < m; i++) {
		            for (int j = 0; j < n; j++) {

		                if (rz[i] || cz[j]) {
		                    arr[i][j] = 0;
		                }
		            }
		        }
		        
		        
		        for (int i = 0; i < m; i++) {
		            for (int j = 0; j < n; j++) {
		                System.out.print(arr[i][j] + " ");
		            }
		            System.out.println();
		        }

	}

}
