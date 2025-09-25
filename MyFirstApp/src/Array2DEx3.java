//For a given matrix of N x M, print its transpose.
import java.util.*;
public class Array2DEx3 {

	public static void main(String[] args) {
		Scanner sc = new Scanner (System.in);
		System.out.print("Enter the Size of row : ");
		int n = sc.nextInt();
		System.out.print("Enter the size of column : " );
		int m = sc.nextInt();
		int a[][] = new int[n][m];
		for(int i=0;i<n;i++) {
			for(int j=0;j<m;j++) {
				a[i][j]=sc.nextInt();	
			}
			System.out.println();
			
		}
	   
		System.out.println("The transpose matrix is : ");
				
		for(int j=0;j<m;j++) {
			for(int i=0;i<n;i++) {
				System.out.print(a[i][j] + " ");
				
			}
			System.out.println();
		}
			
	
		
	}

}
